@echo off
chcp 65001 >nul
echo ====================================
echo 线上点餐系统 - 启动脚本
echo ====================================
echo.

echo 1. 检查Java环境...
java -version
if %errorlevel% neq 0 (
    echo [错误] 未找到Java，请先安装JDK 1.8+
    pause
    exit /b 1
)

echo.
echo 2. 检查Maven环境...
where mvn >nul 2>&1
if %errorlevel% neq 0 (
    echo [警告] 未找到Maven命令，请使用IDE运行项目
    echo 或者安装Maven并配置到PATH环境变量
    echo.
    echo 使用IDE运行：
    echo 1. 打开IntelliJ IDEA或Eclipse
    echo 2. 导入项目
    echo 3. 运行OnlineOrderApplication.java
    pause
    exit /b 1
)

echo.
echo 3. 修复pom.xml文件...
powershell -Command "(Get-Content 'pom.xml' -Raw) -replace '<n>Online Order System</n>', '<name>Online Order System</name>' | Set-Content 'pom.xml' -Encoding UTF8"

echo.
echo 4. 编译项目...
call mvn clean compile -DskipTests
if %errorlevel% neq 0 (
    echo [错误] 编译失败，请检查错误信息
    pause
    exit /b 1
)

echo.
echo 5. 启动项目...
echo 请确保：
echo   - MySQL服务已启动
echo   - 数据库已创建并导入脚本
echo   - application.yml中的数据库配置正确
echo   - Redis服务已启动（可选）
echo.
pause

call mvn spring-boot:run

pause
