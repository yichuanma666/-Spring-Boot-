# 基于Spring Boot的线上点餐系统

## 项目简介

这是一个完整的线上点餐系统，包含消费者端、商家端和管理员端三个模块，采用Spring Boot + Vue.js技术栈开发。

## 技术栈

### 后端
- Spring Boot 2.7.14
- MyBatis
- MySQL 8.0
- Redis
- JWT认证
- Maven

### 前端
- Vue.js 2.6
- Vue Router
- Vuex
- Element UI
- Axios

## 功能模块

### 消费者端
- 用户注册/登录
- 菜品浏览与搜索
- 购物车管理（Redis缓存）
- 订单创建与支付
- 订单查询与跟踪
- 评价与反馈

### 商家端
- 商家注册/登录
- 店铺信息管理
- 菜品管理（增删改查）
- 订单处理
- 营业管理
- 数据统计

### 管理员端
- 管理员登录
- 用户管理
- 商家管理
- 菜品管理
- 订单管理

## 项目结构

```
基于Spring Boot的线上点餐系统/
├── src/
│   ├── main/
│   │   ├── java/com/onlineorder/
│   │   │   ├── common/          # 通用类
│   │   │   ├── config/          # 配置类
│   │   │   ├── controller/      # 控制器
│   │   │   ├── entity/          # 实体类
│   │   │   ├── interceptor/     # 拦截器
│   │   │   ├── mapper/          # Mapper接口
│   │   │   ├── service/         # 服务层
│   │   │   └── util/            # 工具类
│   │   └── resources/
│   │       ├── mapper/          # MyBatis XML
│   │       ├── db/              # 数据库脚本
│   │       └── application.yml  # 配置文件
├── frontend/                     # Vue前端项目
└── pom.xml                       # Maven配置
```

## 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Redis 5.0+
- Node.js 14+
- npm 6+

## 快速开始

### 1. 数据库配置

1. 创建MySQL数据库
2. 执行 `src/main/resources/db/schema.sql` 创建表结构
3. 执行 `src/main/resources/db/data.sql` 初始化数据

### 2. 配置文件

修改 `src/main/resources/application.yml` 中的数据库和Redis配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/online_order?...
    username: root
    password: your_password
  
  redis:
    host: localhost
    port: 6379
```

### 3. 启动后端

```bash
# 在项目根目录执行
mvn clean install
mvn spring-boot:run
```

后端服务将在 `http://localhost:8080` 启动

### 4. 启动前端

```bash
cd frontend
npm install
npm run serve
```

前端服务将在 `http://localhost:8081` 启动

## 默认账号

### 管理员
- 用户名: admin
- 密码: admin123

### 测试商家
- 手机号: 13800138001
- 密码: merchant123

### 测试用户
- 手机号: 13900139001
- 密码: user123

## API接口

### 用户相关
- POST `/api/user/register` - 用户注册
- POST `/api/user/login` - 用户登录
- GET `/api/user/info` - 获取用户信息
- PUT `/api/user/info` - 更新用户信息
- PUT `/api/user/password` - 修改密码

### 购物车相关
- POST `/api/cart/add` - 加入购物车
- GET `/api/cart/list` - 获取购物车
- PUT `/api/cart/update` - 更新数量
- DELETE `/api/cart/remove` - 删除商品
- DELETE `/api/cart/clear` - 清空购物车

### 订单相关
- POST `/api/order/create` - 创建订单
- GET `/api/order/list` - 获取订单列表
- POST `/api/order/pay/{id}` - 支付订单
- POST `/api/order/accept/{id}` - 接单
- POST `/api/order/complete/{id}` - 完成订单

### 菜品相关
- GET `/api/dish/list` - 获取菜品列表
- GET `/api/dish/search` - 搜索菜品
- GET `/api/dish/{id}` - 获取菜品详情

### 商家相关
- POST `/api/merchant/register` - 商家注册
- POST `/api/merchant/login` - 商家登录
- GET `/api/merchant/list` - 获取商家列表
- PUT `/api/merchant/info` - 更新商家信息

## 注意事项

1. 密码使用BCrypt加密存储
2. JWT Token有效期7天
3. 购物车数据存储在Redis中
4. 文件上传目录为 `uploads/`
5. 订单号格式：ORD + 时间戳 + 随机数

## 开发计划

- [x] 后端基础架构
- [x] 用户认证系统
- [x] 购物车功能
- [x] 订单系统
- [x] 前端基础页面
- [ ] 商家管理后台
- [ ] 管理员后台
- [ ] 数据统计功能
- [ ] 评价系统完善

## 许可证

MIT License
