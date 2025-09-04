package com.gxj.leetcode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class TokenBucketDemo {
    
    public static void main(String[] args) throws InterruptedException {
        ConfigurableApplicationContext context = SpringApplication.run(TokenBucketDemo.class, args);
        TokenBucket tokenBucket = context.getBean(TokenBucket.class);
        
        // 测试参数
        String key = "test_bucket";
        int capacity = 10;  // 令牌桶容量
        double rate = 2.0;  // 每秒生成2个令牌
        
        System.out.println("开始测试令牌桶算法");
        System.out.println("令牌桶标识: " + key);
        System.out.println("令牌桶容量: " + capacity);
        System.out.println("令牌生成速率: " + rate + " 个/秒");
        
        // 清空可能存在的旧数据
        tokenBucket.tryAcquire(key, capacity, rate, 0); // 通过请求0个令牌来初始化桶
        
        // 测试获取令牌
        System.out.println("\n测试获取令牌:");
        for (int i = 1; i <= 5; i++) {
            boolean result = tokenBucket.tryAcquire(key, capacity, rate);
            System.out.println("第" + i + "次请求令牌: " + (result ? "成功" : "失败"));
            Thread.sleep(100); // 间隔100毫秒
        }
        
        // 等待一段时间让令牌恢复
        System.out.println("\n等待2秒让令牌恢复...");
        Thread.sleep(2000);
        
        // 再次测试获取令牌
        System.out.println("\n再次测试获取令牌:");
        for (int i = 1; i <= 5; i++) {
            boolean result = tokenBucket.tryAcquire(key, capacity, rate);
            System.out.println("第" + i + "次请求令牌: " + (result ? "成功" : "失败"));
            Thread.sleep(100); // 间隔100毫秒
        }
        
        // 测试批量获取令牌
        System.out.println("\n测试批量获取令牌:");
        boolean result = tokenBucket.tryAcquire(key, capacity, rate, 5);
        System.out.println("请求5个令牌: " + (result ? "成功" : "失败"));
        
        context.close();
    }
}