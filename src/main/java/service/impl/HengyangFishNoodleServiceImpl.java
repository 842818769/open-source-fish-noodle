package com.fishnoodle.service.impl;

import com.fishnoodle.domain.entity.Fish;
import com.fishnoodle.domain.entity.Noodle;
import com.fishnoodle.domain.entity.SoupBase;
import com.fishnoodle.domain.enums.SpicinessLevel;
import com.fishnoodle.domain.vo.FishNoodleVO;
import com.fishnoodle.service.FishNoodleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 衡阳风味鱼粉实现类
 * 传承自父母的经验，结合现代标准化流程
 * 每一碗粉都是代码与美食的完美结合
 */
@Slf4j
@Service
public class HengyangFishNoodleServiceImpl implements FishNoodleService {

    private static final String RECIPE_VERSION = "v1.0.0-RELEASE";
    private static final int BASE_COOKING_TIME = 20; // 基准制作时间(分钟)

    @Override
    public FishNoodleVO makeFishNoodle(Fish fish, SpicinessLevel spiciness, String customRequest) {
        log.info("开始制作衡阳风味鱼粉...");

        // 1. 参数校验
        if (!validateIngredients(fish)) {
            throw new IllegalArgumentException("食材新鲜度验证失败，请检查鱼类食材");
        }

        // 2. 核心制作流程
        System.out.println("\n====== 🍜 开始制作鱼粉 ======");

        // 处理鱼类
        System.out.println("1. " + fish.process());

        // 准备汤底
        SoupBase soupBase = new SoupBase();
        soupBase.brew(240, fish); // 熬制4小时

        // 煮米粉
        Noodle noodle = new Noodle(300);
        noodle.cook();

        // 3. 组装成品
        FishNoodleVO result = new FishNoodleVO();
        result.setFish(fish);
        result.setSpiciness(spiciness);
        result.setSoupBase(soupBase);
        result.setNoodle(noodle);
        result.setCustomization(customRequest);

        // 4. 处理个性化需求
        processCustomization(result, customRequest);

        // 5. 最终质量检查
        result.performFinalCheck();

        log.info("鱼粉制作完成，订单号: {}", result.getOrderId());
        System.out.println(result);

        return result;
    }

    @Override
    public boolean validateIngredients(Fish fish) {
        if (fish == null) {
            log.error("食材验证失败: 鱼类食材为空");
            return false;
        }

        boolean isValid = fish.validateFreshness();
        if (isValid) {
            log.info("食材验证通过: {} 新鲜度达标", fish.getType().getDisplayName());
        } else {
            log.warn("食材验证失败: {} 新鲜度不足", fish.getType().getDisplayName());
        }

        return isValid;
    }

    @Override
    public String getRecipeVersion() {
        return RECIPE_VERSION;
    }

    @Override
    public int estimateCookingTime(Fish fish) {
        int additionalTime = (int) (fish.getWeight() / 100); // 每100g增加1分钟
        return BASE_COOKING_TIME + additionalTime;
    }

    /**
     * 处理个性化定制需求
     */
    private void processCustomization(FishNoodleVO fishNoodle, String customRequest) {
        if (customRequest == null || customRequest.trim().isEmpty()) {
            return;
        }

        System.out.println("处理个性化需求: " + customRequest);

        if (customRequest.contains("多加香菜")) {
            fishNoodle.addTopping("额外香菜");
        }
        if (customRequest.contains("不要葱花")) {
            fishNoodle.getToppings().remove("葱花");
        }
        if (customRequest.contains("加辣")) {
            fishNoodle.setSpiciness(SpicinessLevel.HOT);
        }
        if (customRequest.contains("汤多")) {
            System.out.println("    + 增加汤量");
        }
        if (customRequest.contains("粉少")) {
            fishNoodle.getNoodle().setWeight(200);
        }
    }
}