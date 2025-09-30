
## 11. 脚本文件

### `scripts/deploy.sh`
```bash
#!/bin/bash

# 开源鱼粉项目 - 部署脚本
# 模拟线下店的开业部署流程

set -e

echo "🚀 开始部署开源鱼粉项目..."
echo "=========================================="

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# 日志函数
log_info() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

log_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

log_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

log_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# 检查依赖
check_dependencies() {
    log_info "检查系统依赖..."

    local missing_deps=()

    # 检查Java
    if ! command -v java &> /dev/null; then
        missing_deps+=("Java")
    else
        JAVA_VERSION=$(java -version 2>&1 | head -n1 | cut -d'"' -f2)
        log_info "Java 版本: $JAVA_VERSION"
    fi

    # 检查Maven
    if ! command -v mvn &> /dev/null; then
        missing_deps+=("Maven")
    else
        MAVEN_VERSION=$(mvn -version | head -n1 | cut -d' ' -f3)
        log_info "Maven 版本: $MAVEN_VERSION"
    fi

    if [ ${#missing_deps[@]} -ne 0 ]; then
        log_error "缺少必要依赖: ${missing_deps[*]}"
        exit 1
    fi
}

# 清理构建产物
clean_project() {
    log_info "清理项目..."
    mvn clean
}

# 运行测试
run_tests() {
    log_info "运行测试套件..."
    if mvn test; then
        log_success "所有测试通过!"
    else
        log_error "测试失败，部署中止"
        exit 1
    fi
}

# 编译项目
compile_project() {
    log_info "编译项目..."
    if mvn compile; then
        log_success "编译成功!"
    else
        log_error "编译失败"
        exit 1
    fi
}

# 打包项目
package_project() {
    log_info "打包项目..."
    if mvn package -DskipTests; then
        log_success "打包完成!"
    else
        log_error "打包失败"
        exit 1
    fi
}

# 质量检查
quality_check() {
    log_info "运行质量检查..."

    # 检查代码规范
    if mvn checkstyle:check; then
        log_success "代码规范检查通过"
    else
        log_warning "代码规范检查发现一些问题"
    fi

    # 运行测试覆盖率检查
    log_info "生成测试覆盖率报告..."
    mvn jacoco:report
}

# 部署准备
prepare_deployment() {
    log_info "准备部署..."

    # 创建部署目录
    DEPLOY_DIR="target/deploy"
    mkdir -p $DEPLOY_DIR

    # 复制必要文件
    cp target/*.jar $DEPLOY_DIR/
    cp -r src/main/resources/recipe $DEPLOY_DIR/
    cp -r docs $DEPLOY_DIR/

    # 创建启动脚本
    cat > $DEPLOY_DIR/start.sh << 'EOF'
#!/bin/bash
# 开源鱼粉项目启动脚本

JAR_FILE=$(ls *.jar | head -n1)

echo "启动开源鱼粉项目: $JAR_FILE"
java -jar $JAR_FILE

EOF

    chmod +x $DEPLOY_DIR/start.sh

    log_success "部署包准备完成"
}

# 模拟开店流程
simulate_store_opening() {
    log_info "模拟开店流程..."

    echo "🏪 线下店部署检查清单:"
    echo "=========================================="

    checks=(
        "✅ 食材供应链建立"
        "✅ 厨房设备调试完成"
        "✅ 员工培训完成"
        "✅ 质量控制系统就绪"
        "✅ 线上订单系统测试"
        "✅ 卫生许可证办理"
        "✅ 消防检查通过"
        "✅ 菜单设计定稿"
    )

    for check in "${checks[@]}"; do
        echo "$check"
        sleep 0.5
    done

    echo "=========================================="
    log_success "开店准备全部完成!"
}

# 主部署流程
main() {
    echo -e "${GREEN}"
    cat << "EOF"
   ____           __   __          _
  / __/__ ___ ___/ /__/ /  ___ ___(_)__ ___ __
 / _// -_|_-</ _  / _  /  / -_|_-< / _ / -_|_-<
/___/\__/___/\_,_/\_,_/   \__/___/_\_  \__/___/
                                    |___/
EOF
    echo -e "${NC}"

    log_info "开始部署开源鱼粉项目 v1.0.0"
    echo "部署目标: 广州天河上社体验店"
    echo "=========================================="

    # 执行部署步骤
    check_dependencies
    clean_project
    run_tests
    compile_project
    quality_check
    package_project
    prepare_deployment
    simulate_store_opening

    echo ""
    log_success "🎉 开源鱼粉项目部署完成!"
    echo ""
    echo "下一步:"
    echo "1. 前往 target/deploy 目录查看部署文件"
    echo "2. 运行 ./start.sh 启动项目"
    echo "3. 访问线下体验店享受美味鱼粉"
    echo ""
    echo "感谢使用开源鱼粉项目! 🍜"
}

# 执行主函数
main "$@"