# SimpleBlog

一个使用 Spring Boot + Vue 3 开发的简单博客系统，支持用户注册登录、博客的创建、编辑、删除和搜索等功能。

## 技术栈

### 后端
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL 8.0
- JWT 认证
- Lombok

### 前端
- Vue 3
- Vite 5
- Element Plus
- Vue Router 4
- Pinia
- Axios

## 项目结构

```
SimpleBlog/
├── backend/                 # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/simpleblog/
│   │   │   │   ├── controller/    # 控制器
│   │   │   │   ├── service/       # 服务层
│   │   │   │   ├── repository/    # 数据访问层
│   │   │   │   ├── entity/        # 实体类
│   │   │   │   ├── dto/           # 数据传输对象
│   │   │   │   ├── config/        # 配置类
│   │   │   │   ├── util/          # 工具类
│   │   │   │   └── SimpleBlogApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   └── pom.xml
└── frontend/               # 前端项目
    ├── src/
    │   ├── views/              # 页面组件
    │   ├── components/         # 公共组件
    │   ├── router/             # 路由配置
    │   ├── stores/             # 状态管理
    │   ├── api/                # API 接口
    │   ├── App.vue
    │   └── main.js
    ├── index.html
    ├── vite.config.js
    └── package.json
```

## 快速开始

### 1. 环境要求

- JDK 17+
- Node.js 18+
- MySQL 8.0+

### 2. 数据库配置

创建数据库：

```sql
CREATE DATABASE simpleblog CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

修改 `backend/src/main/resources/application.yml` 中的数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/simpleblog?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: your_username
    password: your_password
```

### 3. 启动后端

```bash
cd backend
# 使用 Maven 构建和运行
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 4. 启动前端

```bash
cd frontend
# 安装依赖
npm install
# 启动开发服务器
npm run dev
```

前端服务将在 http://localhost:5173 启动

## 功能特性

- 用户注册与登录（JWT 认证）
- 浏览所有博客
- 搜索博客
- 创建新博客
- 编辑自己的博客
- 删除自己的博客
- 查看博客详情
- 个人博客列表

## API 接口

### 认证接口
- `POST /api/auth/register` - 用户注册
- `POST /api/auth/login` - 用户登录

### 博客接口
- `GET /api/blogs` - 获取博客列表（分页）
- `GET /api/blogs/search` - 搜索博客
- `GET /api/blogs/user` - 获取当前用户的博客
- `GET /api/blogs/{id}` - 获取博客详情
- `POST /api/blogs` - 创建博客
- `PUT /api/blogs/{id}` - 更新博客
- `DELETE /api/blogs/{id}` - 删除博客

## 注意事项

- 确保 MySQL 服务已启动
- 首次运行会自动创建数据库表
- 前后端默认端口分别为 8080 和 5173，如需修改请调整配置
