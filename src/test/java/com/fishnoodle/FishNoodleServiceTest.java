package com.fishnoodle;

import com.fishnoodle.domain.entity.Fish;
import com.fishnoodle.domain.enums.FishType;
import com.fishnoodle.domain.enums.SpicinessLevel;
import com.fishnoodle.service.FishNoodleService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 鱼粉服务测试类
 * 确保我们的"代码"（食谱）质量可靠
 * 通过自动化测试保证每一碗粉的品质稳定
 */
@SpringBootTest
class FishNoodleServiceTest {

    @Autowired
    private FishNoodleService fishNoodleService;

    @Test
    void testMakeFishNoodle_Success() {
        // 准备新鲜食材
        Fish freshFish = new Fish(FishType.CARP, 500.0);

        // 执行制作流程
        assertDoesNotThrow(() -> {
            var result = fishNoodleService.makeFishNoodle(freshFish, SpicinessLevel.MEDIUM, "多加香菜");

            // 验证结果
            assertNotNull(result, "鱼粉制作结果不应为null");
            assertNotNull(result.getFish(), "应包含鱼类食材");
            assertNotNull(result.getNoodle(), "应包含米粉");
            assertNotNull(result.getSoupBase(), "应包含汤底");
            assertTrue(result.getSoupBase().getColor().contains("奶白色"), "汤底应为奶白色");
            assertEquals(SpicinessLevel.MEDIUM, result.getSpiciness(), "辣度应符合要求");
            assertTrue(result.getToppings().contains("额外香菜"), "应包含定制配料");
        });
    }

    @Test
    void testValidateIngredients_WithFreshFish() {
        Fish freshFish = new Fish(FishType.CARP, 500.0);
        assertTrue(fishNoodleService.validateIngredients(freshFish),
                "新鲜鱼类应通过验证");
    }

    @Test
    void testGetRecipeVersion() {
        String version = fishNoodleService.getRecipeVersion();
        assertNotNull(version, "配方版本不应为null");
        assertTrue(version.startsWith("v"), "版本号应以v开头");
    }

    @Test
    void testEstimateCookingTime() {
        Fish fish = new Fish(FishType.CARP, 500.0);
        int time = fishNoodleService.estimateCookingTime(fish);
        assertTrue(time > 0, "预计制作时间应大于0");
        assertTrue(time <= 30, "制作时间应在合理范围内");
    }

    @Test
    void testMakeFishNoodle_WithCustomization() {
        Fish fish = new Fish(FishType.GRASS_CARP, 400.0);

        var result = fishNoodleService.makeFishNoodle(fish, SpicinessLevel.HOT, "不要葱花，加辣");

        assertNotNull(result);
        assertFalse(result.getToppings().contains("葱花"), "应去除葱花");
        assertEquals(SpicinessLevel.HOT, result.getSpiciness(), "辣度应为HOT级别");
    }
}