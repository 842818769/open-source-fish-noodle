package com.fishnoodle.domain.vo;

import com.fishnoodle.domain.entity.Fish;
import com.fishnoodle.domain.entity.Noodle;
import com.fishnoodle.domain.entity.SoupBase;
import com.fishnoodle.domain.enums.SpicinessLevel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 鱼粉值对象 - 最终呈现给顾客的产品
 * 包含完整的鱼粉信息和个性化定制
 */
@Data
public class FishNoodleVO {
    private Fish fish;                          // 主要鱼类
    private Noodle noodle;                      // 米粉
    private SoupBase soupBase;                  // 汤底
    private SpicinessLevel spiciness;           // 辣度等级
    private List<String> toppings;              // 配料
    private String customization;               // 个性化需求
    private String qualityRating;               // 质量评级
    private final long orderId;                 // 订单ID

    public FishNoodleVO() {
        this.orderId = System.currentTimeMillis();
        this.toppings = new ArrayList<>();
        addDefaultToppings();
    }

    private void addDefaultToppings() {
        toppings.add("葱花");
        toppings.add("香菜");
        toppings.add("花生碎");
    }

    /**
     * 添加额外配料
     */
    public void addTopping(String topping) {
        toppings.add(topping);
        System.out.println("➕ 添加配料: " + topping);
    }

    /**
     * 进行最终质量检查
     */
    public void performFinalCheck() {
        boolean fishValid = fish != null && fish.validateFreshness();
        boolean noodleValid = noodle != null && noodle.isPerfectlyCooked();
        boolean soupValid = soupBase != null && soupBase.validateQuality();

        if (fishValid && noodleValid && soupValid) {
            this.qualityRating = "⭐⭐⭐⭐⭐ 完美";
        } else if (fishValid && noodleValid) {
            this.qualityRating = "⭐⭐⭐⭐ 优秀";
        } else {
            this.qualityRating = "⭐⭐⭐ 合格 (需要改进)";
        }
    }

    @Override
    public String toString() {
        return String.format(
                "\n" +
                        "================ 鱼粉制作完成 ================\n" +
                        "🍜 订单号: %d\n" +
                        "🐟 主料: %s (%.1fg)\n" +
                        "🍲 汤底: %s (熬制%d分钟)\n" +
                        "🌶️ 辣度: %s\n" +
                        "🥗 配料: %s\n" +
                        "💫 定制: %s\n" +
                        "⭐ 质量评级: %s\n" +
                        "============================================\n",
                orderId,
                fish.getType().getDisplayName(), fish.getWeight(),
                soupBase.getColor(), soupBase.getCookingTime(),
                spiciness.getDisplayName(),
                String.join(", ", toppings),
                customization != null ? customization : "无",
                qualityRating
        );
    }
}