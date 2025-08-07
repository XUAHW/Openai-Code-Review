package com.xua.sdk.types.utils;

import java.util.Random;

// 随机生成字符串，因为要将所有依赖打包使用，所以尽量少使用外部的包
public class RandomStringUtils {

    // 从一段包含字母、数字和特殊字符的字符串中随机生成指定长度的字符串
    public static String randomNumeric(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        // 循环指定长度，每次循环随机生成一个索引，将该索引对应的字符添加到StringBuilder中
        for (int i = 0; i < length; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }
        return sb.toString();
    }

}
