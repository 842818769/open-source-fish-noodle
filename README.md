# Open Source Fish Noodle 开源鱼粉项目

![Java](https://img.shields.io/badge/Java-8+-blue?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.0-brightgreen?logo=springboot)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)
![Version](https://img.shields.io/badge/Version-1.0.0--RELEASE-orange)

> 我们相信，最好的味道值得被分享和迭代。
> We believe the best flavors are worth sharing and iterating upon.

你好，世界！(Hello, World!)
**全球首个开源衡阳鱼粉项目 | The world's first open-source Hengyang-style fish noodle recipe**

这是一个由一名前金融行业程序员发起的开源美食项目。我决定将我家传承的**衡阳鱼粉**配方与制作流程开源，旨在：

*   **For Food Lovers**: 让每一位美食爱好者都能在家中复刻这碗地道的烟火气。
*   **For Developers & Tinkerers**: 欢迎各位“生活黑客”和厨师们提交你们的 `Pull Request`，共同优化这个“算法”。
*   **For Fun**: 打破餐饮行业的传统壁垒，用极客的方式探索美食的无限可能。

> 🍜 代码会过期，但好味道不会  
> 🎯 前程序员倾情打造，用工程化思维重新定义美食

## 🎉 项目特色

### 💻 技术驱动美食
- **标准化配方**: 像管理代码一样管理食谱，版本控制，持续集成
- **质量保证**: 单元测试+集成测试，确保每一碗粉的品质稳定
- **极致透明**: 完全开源的配方和制作流程，建立信任

### 🎨 极客文化体验
- **程序员主题**: 从装修风格到菜单设计，满满的极客元素
- **互动体验**: H5小游戏，API风格点单，代码梗无处不在
- **社区共建**: GitHub Issues收集反馈，Pull Request改进配方

### 🏪 线下体验店
- **位置**: 广州天河上社 (筹备中)
- **理念**: 线上开源社区 + 线下实体体验
- **特色**: 程序员主题装修，数字化运营，极致透明厨房

## 🚀 快速开始

### 环境要求
- Java 8+
- Maven 3.6+
- Spring Boot 2.7.0

### 克隆项目
```bash
git clone https://github.com/your-username/open-source-fish-noodle.git
cd open-source-fish-noodle

## 📁 项目结构 (Project Structure)
open-source-fish-noodle/
├── pom.xml                          # Maven项目配置
├── README.md                        # 项目总览
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── fishnoodle/
│   │   │           ├── FishNoodleApplication.java       # 主启动类
│   │   │           ├── domain/
│   │   │           │   ├── entity/
│   │   │           │   │   ├── Fish.java                # 鱼类实体
│   │   │   │   │   ├── Noodle.java                     # 米粉实体
│   │   │   │   │   └── SoupBase.java                   # 汤底实体
│   │   │   │   ├── vo/
│   │   │   │   │   └── FishNoodleVO.java               # 鱼粉值对象
│   │   │   │   └── enums/
│   │   │   │       ├── SpicinessLevel.java             # 辣度枚举
│   │   │   │       └── FishType.java                   # 鱼类枚举
│   │   │   ├── service/
│   │   │   │   ├── FishNoodleService.java              # 鱼粉制作服务
│   │   │   │   └── impl/
│   │   │   │       └── HengyangFishNoodleServiceImpl.java  # 衡阳鱼粉实现
│   │   │   ├── config/
│   │   │   │   ├── RecipeConfig.java                   # 配方配置类
│   │   │   │   └── CookingTimeConfig.java              # 烹饪时间配置
│   │   │   └── utils/
│   │   │       ├── ValidationUtils.java                # 参数校验工具
│   │   │       └── UnitConverter.java                  # 单位转换工具
│   │   └── resources/
│   │       ├── application.yml                        # 应用配置
│   │       ├── recipe/
│   │       │   ├── core-recipe.yml                    # 核心配方(YAML版)
│   │       │   └── cooking-steps.md                   # 详细烹饪步骤
│   │       └── static/
│   │           └── images/                            # 成品图与步骤图
│   └── test/
│       └── java/
│           └── com/
│               └── fishnoodle/
│                   ├── FishNoodleServiceTest.java      # 服务层测试
│                   └── integration/
│                       └── RecipeIntegrationTest.java  # 集成测试
├── docs/
│   ├── API.md                         # API文档
│   ├── PHILOSOPHY.md                  # 美食哲学
│   ├── FAQ.md                         # 常见问题
│   └── CONTRIBUTING.md                # 贡献指南
└── scripts/
├── deploy.sh                      # 部署脚本(模拟开店)
└── quality-check.sh               # 质量检查(模拟品控)