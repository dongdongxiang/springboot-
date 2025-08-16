# Spring Boot 项目生成器

基于若依（RuoYi）系统开发的 Spring Boot 项目一键生成工具，帮助开发者快速创建标准化的 Spring Boot 项目框架，提升开发效率。

![Spring Boot 项目生成器](./img/FireShot_Capture_001.png)

## 📋 功能特点

- **一键生成** - 快速创建基于 Spring Boot 的项目骨架
- **可视化配置** - 通过界面化操作完成项目参数设置
- **丰富组件** - 集成常用依赖和中间件的选择
- **代码预览** - 生成前预览项目结构和关键配置文件
- **灵活定制** - 根据实际需求选择技术组件

## 🚀 使用方法

### 1. 基本配置

在基本配置页面，您可以设置项目的基础信息：
- 项目名称和描述
- Maven 坐标（Group ID 和 Artifact ID）
- Java 版本选择
- Spring Boot 版本选择
- 服务端口配置
- 数据库连接配置（可选）

![基本配置](./img/1.png)

### 2. 依赖选择

选择您项目需要的各种依赖和组件：

![依赖选择](./img/2.png)

支持的组件包括但不限于：
- **Web 开发**：Spring Web, Spring WebFlux
- **数据访问**：MyBatis Plus, MySQL Driver, Spring Data Redis, Spring Data JPA
- **消息队列**：RabbitMQ, Kafka Client, Kafka Streams
- **安全框架**：Spring Security, JWT
- **开发工具**：Lombok, Swagger UI, Spring Boot Test
- **微服务**：Spring Cloud Gateway, Nacos Discovery, Eureka Client
- **缓存**：Spring Cache, Redis
- **监控**：Prometheus, Zipkin Reporter
- **其他工具**：Apache Druid, Elasticsearch Client, MongoDB

### 3. 预览生成

在生成项目前，可以预览项目的配置和文件结构，确认无误后下载生成的项目：

![预览生成](./img/3.png)

预览功能包括：
- 项目信息概览
- 文件结构预览
- 配置文件内容预览（pom.xml, application.yml 等）

## 🛠️ 项目结构

生成的项目遵循标准的 Spring Boot 项目结构，包含完整的配置文件和代码框架：

```
project-name/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           ├── config/
│   │   │           ├── controller/
│   │   │           ├── entity/
│   │   │           ├── mapper/
│   │   │           ├── service/
│   │   │           └── Application.java
│   │   └── resources/
│   │       ├── mapper/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.yml
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── ApplicationTests.java
├── pom.xml
└── README.md
```

## 💡 优势

- 基于若依管理系统，稳定可靠
- 极大减少项目初始化时间
- 标准化项目结构，便于团队协作
- 避免手动添加依赖可能出现的错误
- 支持最新的 Spring Boot 技术栈

## 📝 注意事项

- 项目生成后可能需要根据实际业务需求进行适当调整
- 建议在使用前确认所选组件的兼容性
- 生成的项目仅包含基础框架，具体业务逻辑需要自行实现

## 🔗 相关链接

- [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
- [若依官方文档](http://doc.ruoyi.vip/)
- [MyBatis Plus 文档](https://baomidou.com/)

## 📄 许可证

本项目遵循 MIT 许可证

---

*快速开发，从这里开始！*
