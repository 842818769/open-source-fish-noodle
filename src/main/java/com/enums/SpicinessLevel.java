package com.fishnoodle.domain.enums;

import lombok.Getter;

/**
 * 辣度等级枚举
 * 用程序员熟悉的方式定义辣度，从温和到极限挑战
 */
@Getter
public enum SpicinessLevel {
    NO_SPICY(0, "免辣", "适合完全不吃辣的朋友", "🌱"),
    MILD(1, "广东辣", "温和的辣度，适合初学者", "🌶️"),
    MEDIUM(3, "标准辣", "平衡风味与刺激的经典选择", "🌶️🌶️"),
    HOT(5, "湖南辣", "地道的衡阳风味，劲道十足", "🌶️🌶️🌶️"),
    EXTREME(7, "燃烧的CPU", "挑战级辣度，后果自负", "🔥🔥🔥"),
    CUSTOM(0, "自定义", "根据需求特殊调整", "⚙️");

    private final int level;
    private final String displayName;
    private final String description;
    private final String emoji;

    SpicinessLevel(int level, String displayName, String description, String emoji) {
        this.level = level;
        this.displayName = displayName;
        this.description = description;
        this.emoji = emoji;
    }

    public static SpicinessLevel fromLevel(int level) {
        for (SpicinessLevel spiciness : values()) {
            if (spiciness.level == level) {
                return spiciness;
            }
        }
        return MEDIUM; // 默认标准辣
    }

    @Override
    public String toString() {
        return String.format("%s %s - %s", emoji, displayName, description);
    }
}