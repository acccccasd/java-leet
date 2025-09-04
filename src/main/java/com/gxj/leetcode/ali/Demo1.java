package com.gxj.leetcode.ali;

import java.math.BigDecimal;

/**
 * @author: gxj
 * @create: 2025-08-21 19:42
 **/
public class Demo1 {
    public static void main(String[] args) {
        System.out.println(parseToMoney(1234.56));
        System.out.println(parseToMoney(123456789));
        System.out.println(parseToMoney(123456789.123));
        System.out.println(parseToMoney(123456789.123456));

    }
    static String parseToMoney(double money){
        // 使用BigDecimal避免精度问题和科学计数法
        BigDecimal bd = new BigDecimal(String.valueOf(money));
        String moneyStr = bd.toPlainString();

        String integerPart = "";
        String decimalPart = "";

        // 分离整数部分和小数部分
        if (moneyStr.contains(".")) {
            integerPart = moneyStr.substring(0, moneyStr.indexOf("."));
            decimalPart = moneyStr.substring(moneyStr.indexOf(".") + 1);
        } else {
            integerPart = moneyStr;
        }

        // 处理整数部分，添加千位分隔符
        StringBuilder formattedInteger = new StringBuilder();
        int length = integerPart.length();

        for (int i = 0; i < length; i++) {
            // 在适当的位置添加逗号分隔符
            if (i > 0 && (length - i) % 3 == 0) {
                formattedInteger.append(",");
            }
            formattedInteger.append(integerPart.charAt(i));
        }

        // 组合结果
        if (decimalPart.isEmpty()) {
            return formattedInteger.toString();
        } else {
            return formattedInteger.toString() + "." + decimalPart;
        }
    }
}
