package com.fishnoodle.utils;

import lombok.experimental.UtilityClass;

/**
 * 单位转换工具类
 * 支持中式和公制单位之间的转换
 */
@UtilityClass
public class UnitConverter {

    /**
     * 斤转换为克
     */
    public double jinToGram(double jin) {
        return jin * 500;
    }

    /**
     * 克转换为斤
     */
    public double gramToJin(double gram) {
        return gram / 500;
    }

    /**
     * 两转换为克
     */
    public double liangToGram(double liang) {
        return liang * 50;
    }

    /**
     * 毫升转换为升
     */
    public double mlToLiter(double ml) {
        return ml / 1000;
    }

    /**
     * 升转换为毫升
     */
    public double literToMl(double liter) {
        return liter * 1000;
    }

    /**
     * 格式化重量显示
     */
    public String formatWeight(double grams) {
        if (grams >= 500) {
            return String.format("%.1f斤", gramToJin(grams));
        } else if (grams >= 50) {
            return String.format("%.0f两", grams / 50);
        } else {
            return String.format("%.0f克", grams);
        }
    }

    /**
     * 格式化体积显示
     */
    public String formatVolume(double ml) {
        if (ml >= 1000) {
            return String.format("%.1f升", mlToLiter(ml));
        } else {
            return String.format("%.0f毫升", ml);
        }
    }
}