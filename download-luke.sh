#!/bin/bash
# Luke 下载脚本

echo "=== Luke 下载工具 ==="
echo ""

LUKE_VERSION="8.4.0"
LUKE_FILE="luke-with-deps-${LUKE_VERSION}.jar"
TARGET_FILE="luke.jar"

echo "尝试下载 Luke ${LUKE_VERSION}..."
echo ""

# 方法1: 从 GitHub 直接下载
echo "方法1: 从 GitHub 下载..."
curl -L -f "https://github.com/DmitryKey/luke/releases/download/luke-${LUKE_VERSION}/${LUKE_FILE}" -o "${TARGET_FILE}" 2>&1 | tail -3

if [ -f "${TARGET_FILE}" ] && [ -s "${TARGET_FILE}" ] && [ $(stat -f%z "${TARGET_FILE}" 2>/dev/null || stat -c%s "${TARGET_FILE}" 2>/dev/null) -gt 1000 ]; then
    echo ""
    echo "✓ 下载成功！"
    echo "文件: ${TARGET_FILE}"
    ls -lh "${TARGET_FILE}"
    echo ""
    echo "验证文件..."
    if unzip -l "${TARGET_FILE}" >/dev/null 2>&1; then
        echo "✓ 文件验证通过，是有效的 jar 文件"
        exit 0
    else
        echo "✗ 文件验证失败，可能已损坏"
        rm -f "${TARGET_FILE}"
    fi
else
    echo "✗ 下载失败或文件无效"
    rm -f "${TARGET_FILE}"
fi

echo ""
echo "自动下载失败，请手动下载："
echo "1. 访问: https://github.com/DmitryKey/luke/releases"
echo "2. 下载: ${LUKE_FILE}"
echo "3. 重命名为: ${TARGET_FILE}"
echo "4. 放在当前目录: $(pwd)"
