package com.fishnoodle.integration;

import com.fishnoodle.domain.entity.Fish;
import com.fishnoodle.domain.enums.FishType;
import com.fishnoodle.domain.enums.SpicinessLevel;
import com.fishnoodle.service.FishNoodleService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 配方集成测试
 * 测试整个鱼粉制作流程的端到端功能
 */
@SpringBootTest
class RecipeIntegrationTest {

    @Autowired
    private FishNoodleService fishNoodleService;

    @Test
    void testCompleteFishNoodleProduction() {
        System.out.println("开始端到端集成测试...");

        // 测试不同鱼类
        Fish[] testFishes = {
                new Fish(FishType.CARP, 500.0),
                new Fish(FishType.GRASS_CARP, 450.0),
                new Fish(FishType.SNAKEHEAD, 600.0)
        };

        // 测试不同辣度
        SpicinessLevel[] testSpiciness = {
                SpicinessLevel.MILD,
                SpicinessLevel.MEDIUM,
                SpicinessLevel.HOT
        };

        for (Fish fish : testFishes) {
            for (SpicinessLevel spiciness : testSpiciness) {
                System.out.printf("\n测试组合: %s + %s%n",
                        fish.getType().getDisplayName(), spiciness.getDisplayName());

                try {
                    var result = fishNoodleService.makeFishNoodle(fish, spiciness, "测试订单");
                    assert result != null : "制作结果不应为null";
                    assert result.getQualityRating() != null : "应有质量评级";

                    System.out.println("✅ 测试通过: " + result.getQualityRating());

                } catch (Exception e) {
                    System.err.println("❌ 测试失败: " + e.getMessage());
                    throw e;
                }
            }
        }

        System.out.println("\n🎉 所有集成测试通过！配方稳定可靠。");
    }

    @Test
    void testProductionWithVariousCustomizations() {
        String[] customizations = {
                "多加香菜",
                "不要葱花，汤多",
                "粉少，加辣",
                "多加花生碎，不要香菜",
                null // 测试无定制情况
        };

        Fish baseFish = new Fish(FishType.CARP, 500.0);

        for (String customization : customizations) {
            System.out.printf("\n测试定制: %s%n",
                    customization != null ? customization : "无定制");

            var result = fishNoodleService.makeFishNoodle(baseFish, SpicinessLevel.MEDIUM, customization);

            assert result != null : "定制订单不应失败";
            System.out.println("✅ 定制处理成功");
        }
    }
}