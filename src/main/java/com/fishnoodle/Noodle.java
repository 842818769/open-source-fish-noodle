package com.fishnoodle.domain.entity;

import lombok.Data;

/**
 * 米粉实体 - 定义米粉的特性和状态
 * Q弹程度是我们的核心技术指标
 */
@Data
public class Noodle {
    private String type = "衡阳宽粉";    // 米粉类型
    private double weight;              // 重量(克)
    private int cookLevel = 8;          // 煮熟程度 1-10 (8为最佳)
    private String texture = "Q弹";     // 口感描述

    public Noodle(double weight) {
        this.weight = weight;
        System.out.println("准备米粉: " + type + " (" + weight + "g)");
    }

    /**
     * 检查米粉是否煮得恰到好处
     */
    public boolean isPerfectlyCooked() {
        return cookLevel >= 7 && cookLevel <= 9;
    }

    /**
     * 煮米粉过程
     */
    public void cook() {
        System.out.println("煮制米粉中... 目标熟度: " + cookLevel + "/10");
        if (isPerfectlyCooked()) {
            this.texture = "Q弹适中，口感完美";
            System.out.println("米粉煮制完成: " + texture);
        }
    }

    @Override
    public String toString() {
        return String.format("%s - 重量: %.1fg, 熟度: %d/10, 口感: %s",
                type, weight, cookLevel, texture);
    }
}