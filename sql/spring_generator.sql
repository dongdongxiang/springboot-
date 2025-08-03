-- ----------------------------
-- Spring Boot项目生成器相关表
-- ----------------------------

-- ----------------------------
-- 1、Spring Boot版本表
-- ----------------------------
DROP TABLE IF EXISTS spring_boot_versions;
CREATE TABLE spring_boot_versions (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    version VARCHAR(20) NOT NULL COMMENT 'Spring Boot版本号',
    java_versions VARCHAR(50) NOT NULL COMMENT '支持的Java版本，逗号分隔',
    release_date DATE COMMENT '发布日期',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    UNIQUE KEY uk_version (version)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = 'Spring Boot版本表';

-- ----------------------------
-- 2、依赖库分类表
-- ----------------------------
DROP TABLE IF EXISTS dependency_categories;
CREATE TABLE dependency_categories (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    name VARCHAR(50) NOT NULL COMMENT '分类标识',
    display_name VARCHAR(100) NOT NULL COMMENT '分类显示名称',
    icon VARCHAR(50) COMMENT '图标',
    sort_order INT(4) DEFAULT 0 COMMENT '排序',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    UNIQUE KEY uk_name (name)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '依赖库分类表';

-- ----------------------------
-- 3、依赖库表
-- ----------------------------
DROP TABLE IF EXISTS dependencies;
CREATE TABLE dependencies (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    artifact_id VARCHAR(100) NOT NULL COMMENT 'Maven构件ID',
    group_id VARCHAR(100) NOT NULL COMMENT 'Maven组ID',
    name VARCHAR(100) NOT NULL COMMENT '依赖名称',
    description TEXT COMMENT '依赖描述',
    category_id BIGINT(20) COMMENT '分类ID',
    is_starter CHAR(1) DEFAULT '0' COMMENT '是否是spring-boot-starter（0否 1是）',
    is_official CHAR(1) DEFAULT '0' COMMENT '是否官方依赖（0否 1是）',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    UNIQUE KEY uk_group_artifact (group_id, artifact_id),
    FOREIGN KEY (category_id) REFERENCES dependency_categories(id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '依赖库表';

-- ----------------------------
-- 4、依赖版本表
-- ----------------------------
DROP TABLE IF EXISTS dependency_versions;
CREATE TABLE dependency_versions (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    dependency_id BIGINT(20) NOT NULL COMMENT '依赖库ID',
    version VARCHAR(50) NOT NULL COMMENT '依赖版本',
    spring_boot_version VARCHAR(20) NOT NULL COMMENT '适配的Spring Boot版本',
    is_recommended CHAR(1) DEFAULT '0' COMMENT '是否推荐版本（0否 1是）',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    UNIQUE KEY uk_dep_version_sb (dependency_id, version, spring_boot_version),
    FOREIGN KEY (dependency_id) REFERENCES dependencies(id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '依赖版本表';

-- ----------------------------
-- 5、依赖冲突规则表
-- ----------------------------
DROP TABLE IF EXISTS dependency_conflicts;
CREATE TABLE dependency_conflicts (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    dependency_id_1 BIGINT(20) NOT NULL COMMENT '依赖库ID1',
    dependency_id_2 BIGINT(20) NOT NULL COMMENT '依赖库ID2',
    conflict_type VARCHAR(20) NOT NULL COMMENT '冲突类型（EXCLUDE、VERSION_CONFLICT、MUTUAL_EXCLUSIVE）',
    description TEXT COMMENT '冲突描述',
    solution TEXT COMMENT '解决方案',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    FOREIGN KEY (dependency_id_1) REFERENCES dependencies(id),
    FOREIGN KEY (dependency_id_2) REFERENCES dependencies(id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '依赖冲突规则表';

-- ----------------------------
-- 6、配置模板表
-- ----------------------------
DROP TABLE IF EXISTS config_templates;
CREATE TABLE config_templates (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    dependency_id BIGINT(20) NOT NULL COMMENT '依赖库ID',
    template_name VARCHAR(100) NOT NULL COMMENT '模板名称',
    spring_boot_version VARCHAR(20) NOT NULL COMMENT '适配的Spring Boot版本',
    dependency_version_pattern VARCHAR(100) COMMENT '依赖版本模式',
    parent_template_id BIGINT(20) COMMENT '父模板ID',
    template_content TEXT NOT NULL COMMENT 'Freemarker模板内容',
    config_type VARCHAR(20) DEFAULT 'YAML' COMMENT '配置类型（YAML、PROPERTIES、JAVA_CONFIG）',
    config_section VARCHAR(100) COMMENT '配置段名称',
    priority INT(4) DEFAULT 0 COMMENT '优先级',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    template_version INT(4) DEFAULT 1 COMMENT '模板版本',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    UNIQUE KEY uk_dep_name_version (dependency_id, template_name, spring_boot_version),
    FOREIGN KEY (dependency_id) REFERENCES dependencies(id),
    FOREIGN KEY (parent_template_id) REFERENCES config_templates(id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '配置模板表';

-- ----------------------------
-- 7、模板变量表
-- ----------------------------
DROP TABLE IF EXISTS template_variables;
CREATE TABLE template_variables (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    template_id BIGINT(20) NOT NULL COMMENT '模板ID',
    variable_name VARCHAR(100) NOT NULL COMMENT '变量名',
    display_name VARCHAR(100) NOT NULL COMMENT '显示名称',
    variable_type VARCHAR(20) NOT NULL COMMENT '变量类型（STRING、NUMBER、BOOLEAN、SELECT、JSON）',
    default_value TEXT COMMENT '默认值',
    options TEXT COMMENT '选项配置(JSON格式)',
    validation_rule TEXT COMMENT '验证规则(JSON格式)',
    description TEXT COMMENT '变量描述',
    is_required CHAR(1) DEFAULT '0' COMMENT '是否必需（0否 1是）',
    group_name VARCHAR(50) COMMENT '分组名称',
    sort_order INT(4) DEFAULT 0 COMMENT '排序',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    UNIQUE KEY uk_template_variable (template_id, variable_name),
    FOREIGN KEY (template_id) REFERENCES config_templates(id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '模板变量表';

-- ----------------------------
-- 8、模板关系表
-- ----------------------------
DROP TABLE IF EXISTS template_relations;
CREATE TABLE template_relations (
    id BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    template_id BIGINT(20) NOT NULL COMMENT '模板ID',
    related_template_id BIGINT(20) NOT NULL COMMENT '关联模板ID',
    relation_type VARCHAR(20) NOT NULL COMMENT '关系类型（REQUIRES、CONFLICTS、ENHANCES）',
    condition_expression TEXT COMMENT '条件表达式',
    description TEXT COMMENT '关系描述',
    is_active CHAR(1) DEFAULT '1' COMMENT '是否启用（0否 1是）',
    create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
    create_time DATETIME COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
    update_time DATETIME COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    FOREIGN KEY (template_id) REFERENCES config_templates(id),
    FOREIGN KEY (related_template_id) REFERENCES config_templates(id)
) ENGINE=InnoDB AUTO_INCREMENT=1 COMMENT = '模板关系表';

-- ----------------------------
-- 初始化Spring Boot版本数据
-- ----------------------------
INSERT INTO spring_boot_versions VALUES(1, '2.7.18', '8,11,17', '2023-11-23', '1', 'admin', NOW(), '', NULL, 'LTS版本');
INSERT INTO spring_boot_versions VALUES(2, '3.0.13', '17,21', '2023-11-23', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO spring_boot_versions VALUES(3, '3.1.6', '17,21', '2023-11-23', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO spring_boot_versions VALUES(4, '3.2.0', '17,21', '2023-11-23', '1', 'admin', NOW(), '', NULL, '最新版本');

-- ----------------------------
-- 初始化依赖分类数据
-- ----------------------------
INSERT INTO dependency_categories VALUES(1, 'web', 'Web开发', 'el-icon-monitor', 1, '1', 'admin', NOW(), '', NULL, 'Web相关依赖');
INSERT INTO dependency_categories VALUES(2, 'database', '数据库', 'el-icon-coin', 2, '1', 'admin', NOW(), '', NULL, '数据库相关依赖');
INSERT INTO dependency_categories VALUES(3, 'cache', '缓存', 'el-icon-lightning', 3, '1', 'admin', NOW(), '', NULL, '缓存相关依赖');
INSERT INTO dependency_categories VALUES(4, 'security', '安全认证', 'el-icon-lock', 4, '1', 'admin', NOW(), '', NULL, '安全框架依赖');
INSERT INTO dependency_categories VALUES(5, 'messaging', '消息队列', 'el-icon-message', 5, '1', 'admin', NOW(), '', NULL, '消息中间件依赖');
INSERT INTO dependency_categories VALUES(6, 'cloud', '微服务/云', 'el-icon-cloudy', 6, '1', 'admin', NOW(), '', NULL, '微服务相关依赖');
INSERT INTO dependency_categories VALUES(7, 'monitoring', '监控运维', 'el-icon-view', 7, '1', 'admin', NOW(), '', NULL, '监控相关依赖');
INSERT INTO dependency_categories VALUES(8, 'tools', '开发工具', 'el-icon-tools', 8, '1', 'admin', NOW(), '', NULL, '开发工具依赖');
INSERT INTO dependency_categories VALUES(9, 'test', '测试框架', 'el-icon-cpu', 9, '1', 'admin', NOW(), '', NULL, '测试相关依赖');

-- ----------------------------
-- 初始化依赖库数据
-- ----------------------------
-- Web开发相关
INSERT INTO dependencies VALUES(1, 'spring-boot-starter-web', 'org.springframework.boot', 'Spring Web', 'Spring MVC Web开发，包含RESTful应用程序', 1, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(2, 'spring-boot-starter-webflux', 'org.springframework.boot', 'Spring WebFlux', '响应式Web开发框架', 1, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(3, 'spring-boot-starter-validation', 'org.springframework.boot', 'Validation', '数据验证框架', 1, '1', '1', '1', 'admin', NOW(), '', NULL, '');

-- 数据库相关
INSERT INTO dependencies VALUES(4, 'spring-boot-starter-data-jpa', 'org.springframework.boot', 'Spring Data JPA', 'JPA数据访问层', 2, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(5, 'mybatis-spring-boot-starter', 'org.mybatis.spring.boot', 'MyBatis', 'MyBatis持久层框架', 2, '1', '0', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(6, 'mysql-connector-java', 'mysql', 'MySQL Driver', 'MySQL数据库驱动', 2, '0', '0', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(7, 'postgresql', 'org.postgresql', 'PostgreSQL Driver', 'PostgreSQL数据库驱动', 2, '0', '0', '1', 'admin', NOW(), '', NULL, '');

-- 缓存相关
INSERT INTO dependencies VALUES(8, 'spring-boot-starter-data-redis', 'org.springframework.boot', 'Spring Data Redis', 'Redis数据访问', 3, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(9, 'spring-boot-starter-cache', 'org.springframework.boot', 'Spring Cache', 'Spring缓存抽象', 3, '1', '1', '1', 'admin', NOW(), '', NULL, '');

-- 安全相关
INSERT INTO dependencies VALUES(10, 'spring-boot-starter-security', 'org.springframework.boot', 'Spring Security', 'Spring安全框架', 4, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(11, 'jjwt-api', 'io.jsonwebtoken', 'JWT', 'JWT令牌处理', 4, '0', '0', '1', 'admin', NOW(), '', NULL, '');

-- 消息队列相关
INSERT INTO dependencies VALUES(12, 'spring-boot-starter-amqp', 'org.springframework.boot', 'RabbitMQ', 'RabbitMQ消息队列', 5, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(13, 'spring-kafka', 'org.springframework.kafka', 'Apache Kafka', 'Kafka消息流处理', 5, '0', '0', '1', 'admin', NOW(), '', NULL, '');

-- 监控相关
INSERT INTO dependencies VALUES(14, 'spring-boot-starter-actuator', 'org.springframework.boot', 'Spring Boot Actuator', '应用监控和管理', 7, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(15, 'micrometer-registry-prometheus', 'io.micrometer', 'Prometheus', 'Prometheus监控集成', 7, '0', '0', '1', 'admin', NOW(), '', NULL, '');

-- 开发工具相关
INSERT INTO dependencies VALUES(16, 'lombok', 'org.projectlombok', 'Lombok', '简化Java代码编写', 8, '0', '0', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(17, 'spring-boot-devtools', 'org.springframework.boot', 'Spring Boot DevTools', '开发时热重载工具', 8, '1', '1', '1', 'admin', NOW(), '', NULL, '');
INSERT INTO dependencies VALUES(18, 'springfox-boot-starter', 'io.springfox', 'Swagger UI', 'API文档生成', 8, '1', '0', '1', 'admin', NOW(), '', NULL, '');

-- 测试相关
INSERT INTO dependencies VALUES(19, 'spring-boot-starter-test', 'org.springframework.boot', 'Spring Boot Test', '测试框架集合', 9, '1', '1', '1', 'admin', NOW(), '', NULL, '');