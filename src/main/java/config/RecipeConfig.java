package com.fishnoodle.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 配方配置类
 * 通过配置文件灵活调整配方参数，支持热更新
 */
@Data
@Component
@ConfigurationProperties(prefix = "recipe.fish-noodle")
public class RecipeConfig {
    // 基础配置
    private int defaultCookingTime = 240;           // 默认熬汤时间(分钟)
    private double defaultNoodleWeight = 300.0;     // 默认米粉重量(克)
    private double defaultFishWeight = 500.0;       // 默认鱼肉重量(克)

    // 质量配置
    private int minFreshnessLevel = 8;              // 最低新鲜度要求
    private double targetSoupConcentration = 7.5;   // 目标汤底浓郁度

    // 商业配置 (这些是真正的商业秘密)
    private String secretSpices = "**商业机密: 家传香料配比**";
    private String soupEnhancer = "**商业机密: 汤底增鲜秘方**";
    private String specialTechnique = "**商业机密: 去腥绝技**";

    // 功能开关
    private boolean strictQualityCheck = true;      // 严格质量检查
    private boolean enableCustomization = true;     // 启用个性化定制
    private boolean logProductionProcess = true;    // 记录制作过程

    /**
     * 验证配置有效性
     */
    public boolean validateConfig() {
        if (defaultCookingTime < 180) {
            System.err.println("⚠️  配置警告: 熬汤时间太短，影响汤底质量");
            return false;
        }
        if (minFreshnessLevel < 7) {
            System.err.println("⚠️  配置警告: 新鲜度要求过低，影响口感");
            return false;
        }
        return true;
    }
}