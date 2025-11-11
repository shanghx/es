# Apache Lucene Demo

这是一个简单的 Apache Lucene 演示项目，用于学习 Lucene 的基本使用。

## Apache Lucene 简介

Apache Lucene 是一个高性能的全文搜索引擎库，提供了强大的索引和搜索功能。

### 核心概念

1. **倒排索引（Inverted Index）**
   - 将文档中的词映射到包含该词的文档列表
   - 这是 Lucene 实现快速搜索的核心数据结构

2. **文档（Document）和字段（Field）**
   - Document：索引的基本单位，包含多个字段
   - Field：文档的属性，可以是 StringField（不分词）或 TextField（分词）

3. **分析器（Analyzer）**
   - 负责将文本转换为词项（Token）
   - StandardAnalyzer 是常用的分析器

4. **查询（Query）**
   - 支持多种查询类型：TermQuery、PhraseQuery、BooleanQuery 等
   - QueryParser 可以将查询字符串解析为 Query 对象

## 项目结构

```
.
├── pom.xml                          # Maven 配置文件
├── README.md                        # 项目说明
└── src/main/java/com/example/lucene/
    └── SimpleLuceneDemo.java       # 主程序
```

## 运行方式

### 前置要求
- Java 8 或更高版本
- Maven 3.6 或更高版本

### 方式一：使用 Maven 直接运行（推荐）

```bash
# 直接运行（会自动编译）
mvn exec:java -Dexec.mainClass="com.example.lucene.SimpleLuceneDemo"
```

### 方式二：先编译再运行

```bash
# 1. 编译项目
mvn clean compile

# 2. 运行程序
mvn exec:java -Dexec.mainClass="com.example.lucene.SimpleLuceneDemo"
```

### 方式三：打包后运行

```bash
# 1. 打包项目（包含所有依赖）
mvn clean package

# 2. 运行打包后的 jar
java -cp target/lucene-demo-1.0-SNAPSHOT.jar:target/dependency/* com.example.lucene.SimpleLuceneDemo
```

### 方式四：在 IDE 中运行

1. 在 IDE（如 IntelliJ IDEA、Eclipse）中打开项目
2. 找到 `src/main/java/com/example/lucene/SimpleLuceneDemo.java`
3. 右键点击文件，选择 "Run" 或 "Run 'SimpleLuceneDemo.main()'"

### 预期输出

程序运行后会：
1. 创建索引（在项目根目录下生成 `index` 文件夹）
2. 执行三次搜索并显示结果：
   - 搜索 "Java programming"
   - 搜索 "database"
   - 搜索 "machine learning"

每次搜索会显示找到的文档数量、评分、标题和内容摘要。

## 查看索引内容

项目包含一个简单的索引查看工具 `IndexViewer`，可以查看索引的详细内容：

```bash
# 使用 Maven 运行
mvn exec:java -Dexec.mainClass="com.example.lucene.IndexViewer"

# 或者编译后运行
mvn clean compile
java -cp target/classes:$(mvn dependency:build-classpath -q -DincludeScope=compile | tail -1) com.example.lucene.IndexViewer
```

IndexViewer 会显示：
- **索引概览**：文档总数、最大文档 ID、删除的文档数
- **所有文档**：每个文档的字段和内容
- **词项列表**：每个字段的前 20 个词项及其文档频率

**注意**：运行 IndexViewer 前，请确保已经运行过 `SimpleLuceneDemo` 创建了索引。

## 程序说明

### 功能
1. **创建索引**：将 5 个示例文档添加到索引中
2. **执行搜索**：使用不同的查询字符串搜索文档

### 关键步骤

1. **索引创建**
   - 使用 StandardAnalyzer 进行文本分析
   - 创建 IndexWriter 写入索引
   - 添加包含 title 和 content 字段的文档

2. **搜索执行**
   - 打开索引目录
   - 使用 QueryParser 解析查询字符串
   - 使用 IndexSearcher 执行搜索
   - 显示搜索结果和评分

## 学习路径

### 1. 基础概念
- 理解倒排索引的工作原理
- 了解文档、字段、词项的概念
- 学习分析器的作用

### 2. 实践操作
- 运行本 demo，观察搜索结果
- 修改查询字符串，体验不同的搜索效果
- 尝试添加更多文档

### 3. 深入学习
- 阅读 Lucene 官方文档
- 研究源码实现
- 学习不同的查询类型
- 了解评分机制（TF-IDF、BM25）

### 4. 进阶主题
- 自定义分析器
- 索引优化和合并策略
- 高亮搜索结果
- 分布式搜索（Elasticsearch 基于 Lucene）

## 参考资料

- [Apache Lucene 官网](https://lucene.apache.org/)
- [Lucene 官方文档](https://lucene.apache.org/core/documentation.html)
- [Lucene GitHub](https://github.com/apache/lucene)
- 《Lucene in Action》书籍
