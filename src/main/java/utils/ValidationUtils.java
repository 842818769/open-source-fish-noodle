package com.fishnoodle.utils;

import com.fishnoodle.domain.entity.Fish;
import com.fishnoodle.domain.entity.Noodle;
import com.fishnoodle.domain.entity.SoupBase;
import lombok.experimental.UtilityClass;

/**
 * 参数校验工具类
 * 确保所有输入参数符合制作标准
 */
@UtilityClass
public class ValidationUtils {

    /**
     * 验证鱼类重量是否合理
     */
    public boolean validateFishWeight(double weight) {
        if (weight < 300) {
            System.err.println("❌ 鱼类重量不足: " + weight + "g (最少300g)");
            return false;
        }
        if (weight > 1000) {
            System.err.println("❌ 鱼类重量过大: " + weight + "g (最多1000g)");
            return false;
        }
        return true;
    }

    /**
     * 验证米粉重量是否合理
     */
    public boolean validateNoodleWeight(double weight) {
        if (weight < 200) {
            System.err.println("❌ 米粉重量不足: " + weight + "g (最少200g)");
            return false;
        }
        if (weight > 500) {
            System.err.println("❌ 米粉重量过大: " + weight + "g (最多500g)");
            return false;
        }
        return true;
    }

    /**
     * 验证辣度等级是否有效
     */
    public boolean validateSpicinessLevel(int level) {
        if (level < 0 || level > 7) {
            System.err.println("❌ 无效的辣度等级: " + level + " (有效范围: 0-7)");
            return false;
        }
        return true;
    }

    /**
     * 综合验证所有食材
     */
    public boolean validateAllIngredients(Fish fish, Noodle noodle, SoupBase soupBase) {
        boolean fishValid = fish != null && fish.validateFreshness();
        boolean noodleValid = noodle != null && noodle.isPerfectlyCooked();
        boolean soupValid = soupBase != null && soupBase.validateQuality();

        if (!fishValid) {
            System.err.println("❌ 鱼类食材验证失败");
        }
        if (!noodleValid) {
            System.err.println("❌ 米粉食材验证失败");
        }
        if (!soupValid) {
            System.err.println("❌ 汤底食材验证失败");
        }

        return fishValid && noodleValid && soupValid;
    }
}