# Luke 使用指南

Luke 是一个用于查看和分析 Lucene 索引的图形化工具，可以帮助你：
- 查看索引中的文档和字段
- 浏览词项（Terms）和倒排索引
- 执行搜索测试
- 检查索引完整性
- 分析索引统计信息

## 下载 Luke

### 方式一：从 GitHub 下载（推荐）

1. **访问 Luke 的 GitHub 发布页面**：
   - 主仓库：https://github.com/DmitryKey/luke/releases
   - 备用仓库：https://github.com/romseygeek/luke/releases

2. **下载对应版本**：
   - 对于 Lucene 8.11.2，下载 **Luke 8.4.0** 或更高版本
   - 下载 `luke-with-deps-8.x.x.jar` 或 `luke-8.x.x.jar` 文件
   - 推荐下载 `luke-with-deps` 版本（包含所有依赖）

3. **使用命令行下载（Mac/Linux）**：
   ```bash
   # 下载 Luke 8.4.0（示例）
   cd /Users/shanghangxing/work/shanghx/es
   wget https://github.com/DmitryKey/luke/releases/download/luke-8.4.0/luke-with-deps-8.4.0.jar -O luke.jar
   
   # 或者使用 curl
   curl -L https://github.com/DmitryKey/luke/releases/download/luke-8.4.0/luke-with-deps-8.4.0.jar -o luke.jar
   ```

4. **重命名文件**（可选）：
   ```bash
   # 将下载的文件重命名为 luke.jar（方便使用）
   mv luke-with-deps-8.4.0.jar luke.jar
   ```

## 运行 Luke

### 方式一：使用启动脚本（推荐）

项目已包含启动脚本 `run-luke.sh`：

```bash
# 确保脚本有执行权限
chmod +x run-luke.sh

# 运行脚本
./run-luke.sh
```

脚本会自动：
- 检查索引目录是否存在
- 检查 Luke jar 文件是否存在
- 启动 Luke 并打开索引

### 方式二：直接运行

#### Mac/Linux 系统

```bash
# 进入项目目录
cd /Users/shanghangxing/work/shanghx/es

# 直接运行（会自动打开索引选择对话框）
java -jar luke.jar

# 或者直接指定索引路径
java -jar luke.jar index/
```

#### Windows 系统

```bash
# 双击运行 luke.jar 或使用命令行
java -jar luke.jar

# 指定索引路径
java -jar luke.jar index\
```

## 使用步骤

### 1. 打开索引

**如果使用启动脚本**：
- 索引会自动打开，跳过此步骤

**如果直接运行 jar 文件**：
1. 启动 Luke 后，会弹出 "Open Index" 对话框
2. 在 "Index Path" 中输入你的索引目录路径：
   ```
   /Users/shanghangxing/work/shanghx/es/index
   ```
   或者点击 "Browse" 按钮选择目录
3. 点击 "OK" 打开索引

### 2. 界面功能说明

Luke 主界面包含多个标签页：

#### **Overview（概览）**
- 显示索引的基本信息：
  - 文档总数
  - 字段列表
  - 索引版本
  - 段信息
  - 索引大小

#### **Documents（文档）**
- 浏览索引中的所有文档
- 查看每个文档的字段和内容
- 可以按文档 ID 跳转
- 显示字段的存储值和索引值

#### **Search（搜索）**
- 执行搜索查询
- 支持 Lucene 查询语法
- 显示搜索结果和评分
- 可以测试不同的查询类型

#### **Terms（词项）**
- 查看索引中的所有词项（Terms）
- 显示词频（Document Frequency）
- 显示包含该词项的文档列表
- 可以按字段过滤词项

#### **Commits（提交）**
- 查看索引的提交历史
- 显示段的合并信息

#### **Plugins（插件）**
- 扩展功能
- 可以安装额外的分析工具

## 实际操作示例

### 查看索引概览

1. 打开索引后，点击 "Overview" 标签
2. 查看：
   - **Num. of docs**: 文档数量（应该是 5）
   - **Fields**: 字段列表（id, title, content）
   - **Index version**: Lucene 版本

### 浏览文档

1. 点击 "Documents" 标签
2. 在左侧选择文档 ID（0-4）
3. 右侧显示：
   - **Stored**: 存储的原始值
   - **Indexed**: 索引后的词项
   - **Term Vector**: 词向量（如果启用）

### 搜索测试

1. 点击 "Search" 标签
2. 在查询框中输入：
   ```
   content:Java
   ```
3. 点击 "Search" 按钮
4. 查看搜索结果和评分

### 查看词项

1. 点击 "Terms" 标签
2. 选择字段（如 "content"）
3. 查看该字段中的所有词项
4. 点击某个词项，查看包含该词项的文档列表

## 常用查询语法

在 Search 标签中可以使用：

```
# 简单词项查询
Java

# 字段查询
content:Java
title:programming

# 短语查询
"Java programming"

# 布尔查询
Java AND programming
Java OR database
NOT machine

# 通配符
prog*
?ava

# 范围查询
[1 TO 5]
```

## 检查索引完整性

1. 在菜单栏选择 "Tools" → "Check Index"
2. 查看索引是否有错误或警告
3. 如果有问题，Luke 会显示详细信息

## 常见问题

### 问题 1：无法打开索引

**原因**：Luke 版本与 Lucene 索引版本不兼容

**解决**：
- 确保 Luke 版本与创建索引的 Lucene 版本匹配
- 对于 Lucene 8.11.2，使用 Luke 8.x 版本

### 问题 2：找不到 Luke jar 文件

**解决**：
```bash
# 使用 Maven 下载
mvn dependency:copy -Dartifact=org.apache.lucene:luke:8.11.2:jar -DoutputDirectory=.
```

### 问题 3：Java 版本不兼容

**解决**：
- Luke 8.x 需要 Java 8 或更高版本
- 检查 Java 版本：`java -version`

## 快速启动脚本

创建一个启动脚本 `run-luke.sh`：

```bash
#!/bin/bash
# 运行 Luke 工具

LUKE_JAR="luke-8.11.2.jar"
INDEX_DIR="/Users/shanghangxing/work/shanghx/es/index"

# 检查 jar 文件是否存在
if [ ! -f "$LUKE_JAR" ]; then
    echo "Luke jar 文件不存在，正在下载..."
    mvn dependency:copy -Dartifact=org.apache.lucene:luke:8.11.2:jar -DoutputDirectory=. -Dmdep.stripVersion=false
    LUKE_JAR=$(ls luke-*.jar | head -1)
fi

# 运行 Luke
java -jar "$LUKE_JAR" "$INDEX_DIR"
```

使用方法：
```bash
chmod +x run-luke.sh
./run-luke.sh
```

## 参考资源

- Luke GitHub: https://github.com/DmitryKey/luke
- Lucene 官方文档: https://lucene.apache.org/
- Luke 使用教程: https://github.com/DmitryKey/luke/wiki

