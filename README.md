# 学员管理系统 (Student Management System)

这是一个基于 Spring Boot 开发的学员管理系统，提供了员工管理、部门管理、班级管理和学员管理等功能。

## 功能特点

- **员工管理**:
  - 员工信息的增删改查
  - 员工工作经历管理
  - 员工登录认证 (JWT)
  - 分页查询与条件筛选

- **部门管理**:
  - 部门信息的增删改查

- **班级管理**:
  - 班级信息的增删改查
  - 班级状态跟踪 (未开始/在读/已结课)

- **学员管理**:
  - 学员信息的增删改查
  - 违纪记录管理
  - 学历统计分析

- **报表统计**:
  - 员工职位分布统计
  - 员工性别比例统计
  - 学员学历分布统计
  - 班级人数统计

- **系统功能**:
  - 基于 JWT 的身份验证
  - 操作日志记录 (AOP)
  - 文件上传至阿里云 OSS
  - 全局异常处理

## 技术栈

- **后端框架**: Spring Boot 3.5.5
- **数据库**: MySQL
- **持久层**: MyBatis + PageHelper 分页插件
- **安全认证**: JWT (JSON Web Tokens)
- **对象存储**: 阿里云 OSS
- **构建工具**: Maven
- **其他**: Lombok, AOP, Logback

## 项目结构

```
src/main/java/com/mwc/
├── anno/           # 自定义注解
├── controller/     # 控制器层
├── exception/      # 异常处理
├── filter/         # 过滤器
├── mapper/         # 数据访问层
├── pojo/           # 实体类和数据传输对象
├── service/        # 服务层
├── utils/          # 工具类
└── TliasWebManagementApplication.java  # 应用入口
```


## 核心实体类

- [Emp](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\pojo\Emp.java#L10-L33): 员工信息
- [Dept](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\pojo\Dept.java#L9-L17): 部门信息
- [Clazz](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\pojo\Clazz.java#L9-L25): 班级信息
- [Student](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\pojo\Student.java#L9-L30): 学员信息
- [EmpExpr](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\pojo\EmpExpr.java#L11-L21): 员工工作经历

## 安装与部署

### 环境要求

- JDK 17+
- MySQL 8.0+
- Maven 3.6+

### 配置步骤

1. 克隆项目代码
2. 创建数据库并导入初始化脚本
3. 修改 [application.yml](file://D:\study\web-ai-project\tlias-web-management\target\classes\application.yml) 中的数据库连接配置
4. 配置阿里云 OSS 凭证环境变量:
   - `OSS_ACCESS_KEY_ID`
   - `OSS_ACCESS_KEY_SECRET`
5. 使用 Maven 构建项目:
   ```bash
   mvn clean install
   ```

6. 运行应用:
   ```bash
   mvn spring-boot:run
   ```


## API 接口

主要 RESTful API 接口:

| 模块 | 请求方式 | URL | 描述 |
|------|----------|-----|------|
| 登录 | POST | `/login` | 用户登录 |
| 员工管理 | GET/POST/PUT/DELETE | `/emps/**` | 员工增删改查 |
| 部门管理 | GET/POST/PUT/DELETE | `/depts/**` | 部门增删改查 |
| 班级管理 | GET/POST/PUT/DELETE | `/clazzs/**` | 班级增删改查 |
| 学员管理 | GET/POST/PUT/DELETE | `/students/**` | 学员增删改查 |
| 报表统计 | GET | `/report/**` | 各类统计数据接口 |

## 安全机制

- 使用 JWT 进行身份验证
- 通过 [TokenFilter](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\filter\TokenFilter.java#L18-L65) 拦截请求进行 token 校验
- 敏感操作使用 [@LogOperation](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\anno\LogOperation.java#L9-L13) 注解记录操作日志

## 扩展性设计

- 使用 AOP 切面编程记录操作日志
- 采用 MyBatis XML 映射处理复杂 SQL 查询
- 通过 PageHelper 实现分页功能
- 利用 Lombok 简化 Java Bean 代码

## 开发规范

- 使用 Lombok 注解简化实体类代码
- 统一使用 [Result](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\pojo\Result.java#L9-L38) 类封装返回结果
- 使用 [GlobalExceptionHandler](file://D:\study\web-ai-project\tlias-web-management\src\main\java\com\mwc\exception\GlobalExceptionHandler.java#L9-L31) 处理全局异常
- 日志记录使用 SLF4J + Logback

## 注意事项

1. 系统默认端口为 8080
2. 数据库连接信息需根据实际情况修改
3. 阿里云 OSS 相关配置需要正确设置
4. 部分敏感操作需要有效的 JWT token 才能访问

## 许可证

本项目仅供学习交流使用。
