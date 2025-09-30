package com.fishnoodle.domain.entity;

import com.fishnoodle.domain.enums.FishType;
import lombok.Data;

/**
 * 鱼类实体 - 定义鱼的基本属性
 * 新鲜度是我们最重视的指标
 */
@Data
public class Fish {
    private FishType type;          // 鱼类枚举
    private double weight;          // 重量(克)
    private boolean isFresh;        // 是否鲜活
    private int freshnessLevel;     // 新鲜度等级 1-10

    public Fish(FishType type, double weight) {
        this.type = type;
        this.weight = weight;
        this.isFresh = true;
        this.freshnessLevel = 10;
        System.out.println("获取食材: " + type.getDisplayName() + " (" + weight + "g)");
    }

    /**
     * 验证鱼类新鲜度
     * 只有新鲜度≥8的鱼才能用于制作鱼粉
     */
    public boolean validateFreshness() {
        boolean isValid = isFresh && freshnessLevel >= 8;
        if (!isValid) {
            System.err.println("食材验证失败: " + type.getDisplayName() + " 新鲜度不足");
        }
        return isValid;
    }

    /**
     * 处理鱼类 - 去鳞、去内脏、清洗
     */
    public String process() {
        return String.format("处理%s: 去鳞→去内脏→清洗→切块", type.getDisplayName());
    }
}