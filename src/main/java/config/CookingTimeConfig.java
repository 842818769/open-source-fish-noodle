package com.fishnoodle.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * 烹饪时间配置类
 * 根据不同鱼类和重量智能估算烹饪时间
 */
@Configuration
public class CookingTimeConfig {

    @Bean
    public Map<String, Integer> fishCookingTimeMap() {
        Map<String, Integer> timeMap = new HashMap<>();
        timeMap.put("鲫鱼", 15);    // 分钟
        timeMap.put("草鱼", 12);
        timeMap.put("黑鱼", 18);
        timeMap.put("鲶鱼", 20);
        timeMap.put("罗非鱼", 10);
        return timeMap;
    }

    @Bean
    public Map<String, Integer> noodleCookingTimeMap() {
        Map<String, Integer> timeMap = new HashMap<>();
        timeMap.put("衡阳宽粉", 8);
        timeMap.put("细米粉", 5);
        timeMap.put("河粉", 3);
        timeMap.put("乌冬面", 10);
        return timeMap;
    }
}