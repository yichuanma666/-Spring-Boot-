# 🚀 项目启动指南

## ⚠️ 重要提示

**必须先修复 `pom.xml` 文件！**

第18行将：
```xml
<n>Online Order System</n>
```
改为：
```xml
<name>Online Order System</name>
```

## 📋 运行前准备

### 1. 检查环境

- ✅ **Java 1.8+** （已安装）
- ❌ **Maven** （需要安装或使用IDE）
- ⚠️ **MySQL** （需要启动）
- ⚠️ **Redis** （需要启动，可选）

### 2. 配置数据库

**步骤：**
1. 启动MySQL服务
2. 执行 `src/main/resources/db/schema.sql` 创建数据库和表
3. 执行 `src/main/resources/db/data.sql` 初始化数据
4. 修改 `src/main/resources/application.yml` 中的数据库用户名和密码

### 3. 启动Redis（可选）

如果没有Redis，购物车功能将不可用。

## 🎯 运行方式

### 方式1：使用IDE运行（最简单）

#### IntelliJ IDEA：
1. 打开项目文件夹
2. 等待Maven自动导入
3. 找到 `OnlineOrderApplication.java`
4. 右键 -> Run
5. 等待启动完成

#### Eclipse：
1. Import -> Existing Maven Projects
2. 选择项目
3. Run As -> Spring Boot App

### 方式2：命令行运行

**如果没有Maven，请先安装Maven或使用IDE**

```bash
# 进入项目目录
cd "项目路径"

# 编译项目
mvn clean compile

# 运行项目
mvn spring-boot:run
```

### 方式3：打包运行

```bash
# 打包
mvn clean package -DskipTests

# 运行
java -jar target/online-order-system-1.0.0.jar
```

## ✅ 验证运行

启动成功后，访问：
- http://localhost:8080/api/merchant/list

应该返回JSON数据。

## 🌐 运行前端

```bash
cd frontend
npm install
npm run serve
```

访问：http://localhost:8081

## 🔑 测试账号

- **管理员**：admin / admin123
- **商家**：13800138001 / merchant123
- **用户**：13900139001 / user123

## ❗ 常见错误

1. **端口被占用** - 修改 `application.yml` 中的端口
2. **数据库连接失败** - 检查MySQL服务和配置
3. **Redis连接失败** - 启动Redis或暂时禁用
4. **Maven依赖下载失败** - 配置阿里云镜像
