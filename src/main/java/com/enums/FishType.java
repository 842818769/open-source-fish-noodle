package com.fishnoodle.domain.enums;

import lombok.Getter;

/**
 * 鱼类枚举 - 定义可用于制作鱼粉的鱼类
 * 不同鱼类带来不同的风味体验
 */
@Getter
public enum FishType {
    CARP("鲫鱼", "肉质鲜嫩，汤底醇厚", 1.0),
    GRASS_CARP("草鱼", "肉多刺少，性价比高", 0.9),
    SNAKEHEAD("黑鱼", "肉质紧实，营养丰富", 1.2),
    CATFISH("鲶鱼", "油脂丰富，口感滑嫩", 1.1),
    TILAPIA("罗非鱼", "无肌间刺，食用方便", 0.8);

    private final String displayName;
    private final String description;
    private final double priceFactor; // 价格系数

    FishType(String displayName, String description, double priceFactor) {
        this.displayName = displayName;
        this.description = description;
        this.priceFactor = priceFactor;
    }

    public static FishType fromName(String name) {
        for (FishType type : values()) {
            if (type.displayName.equals(name)) {
                return type;
            }
        }
        return CARP; // 默认鲫鱼
    }

    @Override
    public String toString() {
        return String.format("%s - %s (价格系数: %.1f)", displayName, description, priceFactor);
    }
}