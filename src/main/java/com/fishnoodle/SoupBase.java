package com.fishnoodle.domain.entity;

import lombok.Data;

/**
 * 汤底实体 - 鱼粉的灵魂所在
 * 奶白色汤底是我们的招牌特色
 */
@Data
public class SoupBase {
    private String color = "奶白色";    // 汤色
    private int cookingTime;           // 熬制时间(分钟)
    private double concentration;      // 浓郁度 1-10
    private String aroma;              // 香气描述
    private boolean isReady = false;   // 是否熬制完成

    public SoupBase() {
        System.out.println("开始准备汤底...");
    }

    /**
     * 熬制汤底的核心方法
     */
    public void brew(int time, Fish fish) {
        this.cookingTime = time;
        System.out.println("汤底熬制中，预计需要 " + time + " 分钟...");

        // 模拟熬制过程
        try {
            Thread.sleep(1000); // 象征性等待
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        this.concentration = Math.min(10, time / 30.0 * 8);
        this.aroma = "鱼香浓郁，骨汤醇厚";
        this.isReady = true;

        System.out.println("   汤底熬制完成!");
        System.out.println("   汤色: " + color);
        System.out.println("   熬制时间: " + time + "分钟");
        System.out.println("   浓郁度: " + concentration + "/10");
        System.out.println("   香气: " + aroma);
    }

    /**
     * 验证汤底质量
     */
    public boolean validateQuality() {
        return isReady && concentration >= 7 && "奶白色".equals(color);
    }
}