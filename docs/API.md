# 开源鱼粉项目 API 文档

## 概述
本文档描述了开源鱼粉项目的核心API接口，用于程序化制作衡阳风味鱼粉。

## 核心服务接口

### FishNoodleService

主要服务接口，提供鱼粉制作的核心功能。

#### makeFishNoodle
```java
FishNoodleVO makeFishNoodle(Fish fish, SpicinessLevel spiciness, String customRequest)