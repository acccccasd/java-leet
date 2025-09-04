package com.gxj.leetcode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

import java.util.Collections;

/**
 * 基于Redis实现的令牌桶算法
 */
@Component
public class TokenBucket {
    
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    
    /**
     * Lua脚本，用于原子性地实现令牌桶算法
     */
    private static final String LUA_SCRIPT = ""
            + "local key = KEYS[1] "
            + "local capacity = tonumber(ARGV[1]) "
            + "local rate = tonumber(ARGV[2]) "
            + "local now = tonumber(ARGV[3]) "
            + "local requested = tonumber(ARGV[4]) "
            + " "
            + "local lastRefillTime = redis.call('HGET', key, 'lastRefillTime') "
            + "local tokens = redis.call('HGET', key, 'tokens') "
            + " "
            + "if lastRefillTime == false then "
            + "    lastRefillTime = now "
            + "    tokens = capacity "
            + "else "
            + "    lastRefillTime = tonumber(lastRefillTime) "
            + "    tokens = tonumber(tokens) "
            + "end "
            + " "
            + "local timePassed = now - lastRefillTime "
            + "local newTokens = timePassed * rate "
            + " "
            + "if newTokens > 0 then "
            + "    tokens = math.min(capacity, tokens + newTokens) "
            + "    lastRefillTime = now "
            + "end "
            + " "
            + "if tokens >= requested then "
            + "    tokens = tokens - requested "
            + "    redis.call('HSET', key, 'lastRefillTime', lastRefillTime, 'tokens', tokens) "
            + "    return 1 "
            + "else "
            + "    redis.call('HSET', key, 'lastRefillTime', lastRefillTime, 'tokens', tokens) "
            + "    return 0 "
            + "end";
    
    private DefaultRedisScript<Long> redisScript;
    
    public TokenBucket() {
        redisScript = new DefaultRedisScript<>();
        redisScript.setScriptText(LUA_SCRIPT);
        redisScript.setResultType(Long.class);
    }
    
    /**
     * 尝试获取令牌
     * @param key 令牌桶的标识
     * @param capacity 令牌桶容量
     * @param rate 令牌生成速率（每秒生成的令牌数）
     * @param requested 请求的令牌数
     * @return 是否获取成功
     */
    public boolean tryAcquire(String key, int capacity, double rate, int requested) {
        long now = System.currentTimeMillis();
        Long result = redisTemplate.execute(redisScript, Collections.singletonList(key), 
                String.valueOf(capacity), String.valueOf(rate), String.valueOf(now), String.valueOf(requested));
        return result != null && result == 1;
    }
    
    /**
     * 尝试获取1个令牌
     * @param key 令牌桶的标识
     * @param capacity 令牌桶容量
     * @param rate 令牌生成速率（每秒生成的令牌数）
     * @return 是否获取成功
     */
    public boolean tryAcquire(String key, int capacity, double rate) {
        return tryAcquire(key, capacity, rate, 1);
    }
}