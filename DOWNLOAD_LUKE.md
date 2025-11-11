# Luke 下载指南

## 问题说明

如果遇到 "Invalid or corrupt jarfile" 错误，说明 `luke.jar` 文件不存在、损坏或下载不完整。

## 解决方案

### 方法一：手动下载（推荐）

1. **访问 GitHub 发布页面**：
   - 主仓库：https://github.com/DmitryKey/luke/releases
   - 备用仓库：https://github.com/romseygeek/luke/releases

2. **选择版本**：
   - 对于 Lucene 8.11.2，选择 **Luke 8.4.0** 或更高版本
   - 查找 `luke-with-deps-8.x.x.jar` 文件（推荐，包含所有依赖）

3. **下载文件**：
   - 点击下载 `luke-with-deps-8.4.0.jar`（或最新版本）
   - 文件大小应该在 20-50 MB 左右

4. **放置文件**：
   ```bash
   # 进入项目目录
   cd /Users/shanghangxing/work/shanghx/es
   
   # 将下载的文件重命名为 luke.jar
   mv ~/Downloads/luke-with-deps-8.4.0.jar luke.jar
   
   # 或者直接复制到项目目录
   cp ~/Downloads/luke-with-deps-8.4.0.jar ./luke.jar
   ```

5. **验证文件**：
   ```bash
   # 检查文件大小（应该大于 1MB）
   ls -lh luke.jar
   
   # 验证是否是有效的 jar 文件
   unzip -l luke.jar | head -5
   ```

### 方法二：使用 wget 下载（如果链接可用）

```bash
cd /Users/shanghangxing/work/shanghx/es

# 尝试下载 Luke 8.4.0
wget https://github.com/DmitryKey/luke/releases/download/luke-8.4.0/luke-with-deps-8.4.0.jar -O luke.jar

# 如果上面的链接不可用，尝试其他版本
# 访问 https://github.com/DmitryKey/luke/releases 查看可用的版本
```

### 方法三：从 Maven 中央仓库下载（如果可用）

```bash
cd /Users/shanghangxing/work/shanghx/es

# 尝试从 Maven 下载（可能不可用）
mvn dependency:copy \
  -Dartifact=org.apache.lucene:luke:8.4.0:jar \
  -DoutputDirectory=. \
  -Dmdep.stripVersion=false

# 如果成功，重命名文件
mv luke-8.4.0.jar luke.jar
```

## 验证下载

下载完成后，验证文件：

```bash
# 1. 检查文件大小（应该 > 1MB）
ls -lh luke.jar

# 2. 验证 jar 文件格式
file luke.jar
# 应该显示：luke.jar: Java archive data (JAR)

# 3. 尝试列出 jar 内容
unzip -l luke.jar | head -10
# 应该显示 jar 文件的内容列表
```

## 运行 Luke

下载并验证后，运行：

```bash
./run-luke.sh
```

或者直接运行：

```bash
java -jar luke.jar index/
```

## 常见问题

### Q: 下载的文件只有几 KB？
**A**: 下载可能失败或被重定向。请手动从 GitHub 下载。

### Q: 找不到兼容的版本？
**A**: 
- Luke 8.x 版本兼容 Lucene 8.x
- 如果找不到 8.4.0，可以尝试其他 8.x 版本
- 确保下载的是 `luke-with-deps` 版本（包含所有依赖）

### Q: 下载速度很慢？
**A**: 
- 可以尝试使用代理或 VPN
- 或者从备用仓库下载：https://github.com/romseygeek/luke/releases

## 替代方案

如果无法下载 Luke，你可以：

1. **使用命令行工具查看索引**：
   ```bash
   # 查看索引文件
   ls -lh index/
   
   # 查看段信息（需要了解 Lucene 文件格式）
   ```

2. **编写简单的索引查看程序**：
   - 使用 Lucene API 读取索引
   - 打印文档和字段信息

3. **使用其他工具**：
   - Elasticsearch Head（如果使用 Elasticsearch）
   - 其他 Lucene 索引查看工具

