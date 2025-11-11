#!/bin/bash
# Luke 启动脚本
# 用于查看和分析 Lucene 索引

INDEX_DIR="/Users/shanghangxing/work/shanghx/es/index"
LUKE_JAR="luke.jar"

echo "=== Luke Lucene Index Viewer ==="
echo ""

# 检查索引目录是否存在
if [ ! -d "$INDEX_DIR" ]; then
    echo "错误: 索引目录不存在: $INDEX_DIR"
    echo "请先运行 SimpleLuceneDemo 创建索引"
    exit 1
fi

# 检查 Luke jar 文件
if [ ! -f "$LUKE_JAR" ]; then
    echo "Luke jar 文件不存在: $LUKE_JAR"
    echo ""
    echo "请手动下载 Luke:"
    echo "1. 访问: https://github.com/DmitryKey/luke/releases"
    echo "2. 下载与 Lucene 8.x 兼容的版本（推荐 luke-8.4.0 或更高版本）"
    echo "3. 下载 'luke-with-deps-xxx.jar' 文件（包含所有依赖）"
    echo "4. 将下载的 jar 文件重命名为: luke.jar"
    echo "5. 放在当前目录: $(pwd)"
    exit 1
fi

# 验证 jar 文件是否有效
if ! java -jar "$LUKE_JAR" --version >/dev/null 2>&1 && ! unzip -l "$LUKE_JAR" >/dev/null 2>&1; then
    echo "错误: $LUKE_JAR 不是有效的 jar 文件"
    echo ""
    echo "文件可能下载不完整或已损坏。"
    echo "请删除当前文件并重新下载:"
    echo "  rm -f $LUKE_JAR"
    echo ""
    echo "然后访问以下链接手动下载:"
    echo "  https://github.com/DmitryKey/luke/releases"
    echo ""
    echo "或者尝试以下仓库:"
    echo "  https://github.com/romseygeek/luke/releases"
    exit 1
fi

echo "正在启动 Luke..."
echo "索引目录: $INDEX_DIR"
echo ""

# 运行 Luke
java -jar "$LUKE_JAR" "$INDEX_DIR"

