package com.fishnoodle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 开源鱼粉项目启动类
 * 用代码诠释美食，用美食温暖代码
 *
 * @author FishNoodle Chef
 * @version 1.0.0
 * @since 2024
 */
@SpringBootApplication
public class FishNoodleApplication {

    public static void main(String[] args) {
        SpringApplication.run(FishNoodleApplication.class, args);
        printWelcomeMessage();
    }

    private static void printWelcomeMessage() {
        System.out.println("\n" +
                "==========================================\n" +
                "🚀 开源鱼粉项目 v1.0.0 启动成功!\n" +
                "📍 理念: 代码会过期，但好味道不会\n" +
                "👨‍💻 作者: 前金融程序员，现熬粉师\n" +
                "🏪 线下店: 广州天河上社 (筹备中)\n" +
                "⭐ 如果喜欢这个项目，请给我们一个Star!\n" +
                "==========================================\n");
    }
}