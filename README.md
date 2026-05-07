# JavaEE CRUD 项目

一个基于 Spring Boot + MyBatis 的 CRUD 项目，包含用户认证、部门管理和员工管理功能。

## 技术栈

- **框架**: Spring Boot 3.5.13
- **语言**: Java 17
- **数据库**: MySQL
- **ORM**: MyBatis 3.0.5
- **认证**: Sa-Token 1.37.0
- **构建工具**: Maven

## 功能特性

### 1. 用户认证
- **登录**: `GET /auth/login?username=xxx&password=xxx`
- **注册**: `POST /auth/register?username=xxx&password=xxx`

### 2. 部门管理 (Dept)
- 新增部门
- 删除部门（单个/批量）
- 修改部门
- 查询部门（单个/全部）

### 3. 员工管理 (Emp)
- 新增员工
- 删除员工（单个/批量）
- 修改员工
- 查询员工（单个/全部）

## 项目结构

```
src/main/java/com/example/crud/
├── CrudApplication.java      # 启动类
├── common/
│   └── AjaxResult.java       # 统一响应结果封装
├── controller/
│   ├── AuthController.java   # 认证控制器
│   ├── DeptController.java   # 部门控制器
│   └── EmpController.java    # 员工控制器
├── entity/
│   ├── Dept.java             # 部门实体
│   ├── Emp.java              # 员工实体
│   └── User.java             # 用户实体
├── mapper/
│   ├── DeptMapper.java       # 部门数据访问层
│   ├── EmpMapper.java        # 员工数据访问层
│   └── UserMapper.java       # 用户数据访问层
└── service/
    ├── AuthService.java      # 认证服务接口
    └── impl/
        └── AuthServiceImpl.java  # 认证服务实现
```

## 数据库配置

修改 `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/school?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&useSSL=false
    username: root
    password: 123456
```

## 启动方式

### 开发环境

```bash
mvn spring-boot:run
```

### 打包运行

```bash
mvn clean package
java -jar target/CRUD-0.0.1-SNAPSHOT.jar
```

## API 接口

### 认证接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/auth/login` | GET | 用户登录 |
| `/auth/register` | POST | 用户注册 |

### 部门接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/dept` | POST | 新增部门 |
| `/dept/{id}` | DELETE | 删除部门 |
| `/dept` | PUT | 修改部门 |
| `/dept/{id}` | GET | 查询单个部门 |
| `/dept/list` | GET | 查询所有部门 |
| `/dept/batch/delete` | POST | 批量删除部门 |

### 员工接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/emp` | POST | 新增员工 |
| `/emp/{id}` | DELETE | 删除员工 |
| `/emp` | PUT | 修改员工 |
| `/emp/{id}` | GET | 查询单个员工 |
| `/emp/list` | GET | 查询所有员工 |
| `/emp/batch/delete` | POST | 批量删除员工 |

## 响应格式

```json
{
  "code": 200,
  "msg": "success",
  "data": {}
}
```

- `code`: 200 成功, 400 失败
- `msg`: 响应消息
- `data`: 响应数据

## 测试

注册测试页面：`http://localhost:8080/register.html`

## License

MIT License