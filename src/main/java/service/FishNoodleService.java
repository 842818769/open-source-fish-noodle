package com.fishnoodle.service;

import com.fishnoodle.domain.vo.FishNoodleVO;
import com.fishnoodle.domain.entity.Fish;
import com.fishnoodle.domain.enums.SpicinessLevel;

/**
 * 鱼粉制作服务接口
 * 定义制作一碗完美鱼粉的标准流程
 */
public interface FishNoodleService {

    /**
     * 制作一碗鱼粉 - 核心业务方法
     *
     * @param fish 主要鱼类食材
     * @param spiciness 辣度等级
     * @param customRequest 个性化需求
     * @return 制作完成的鱼粉
     * @throws IllegalArgumentException 当食材验证失败时抛出
     */
    FishNoodleVO makeFishNoodle(Fish fish, SpicinessLevel spiciness, String customRequest);

    /**
     * 验证食材新鲜度 - 质量保证的第一步
     */
    boolean validateIngredients(Fish fish);

    /**
     * 获取当前配方版本 - 支持配方迭代
     */
    String getRecipeVersion();

    /**
     * 估算制作时间 - 帮助顾客管理预期
     */
    int estimateCookingTime(Fish fish);
}