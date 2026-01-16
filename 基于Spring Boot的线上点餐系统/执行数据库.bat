@echo off
chcp 65001 >nul
echo ====================================
echo 数据库脚本执行工具
echo ====================================
echo.

echo 请选择MySQL安装路径：
echo 1. 默认路径 C:\Program Files\MySQL\MySQL Server 8.0\bin
echo 2. 默认路径 C:\Program Files (x86)\MySQL\MySQL Server 8.0\bin
echo 3. 自定义路径
echo.
set /p choice="请选择 (1/2/3): "

if "%choice%"=="1" (
    set MYSQL_PATH=C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe
) else if "%choice%"=="2" (
    set MYSQL_PATH=C:\Program Files (x86)\MySQL\MySQL Server 8.0\bin\mysql.exe
) else if "%choice%"=="3" (
    set /p MYSQL_PATH="请输入mysql.exe的完整路径: "
) else (
    echo 无效选择
    pause
    exit /b 1
)

if not exist "%MYSQL_PATH%" (
    echo 错误：找不到MySQL，请检查路径是否正确
    echo 或者使用MySQL Workbench等图形化工具手动执行SQL文件
    pause
    exit /b 1
)

echo.
echo 请输入MySQL root密码：
set /p MYSQL_PASSWORD=

echo.
echo 正在执行 schema.sql...
"%MYSQL_PATH%" -u root -p%MYSQL_PASSWORD% -e "source src/main/resources/db/schema.sql"

if %errorlevel% neq 0 (
    echo.
    echo 执行schema.sql失败，尝试手动执行...
    echo 请打开 src/main/resources/db/schema.sql 文件
    echo 在MySQL客户端中手动执行
    pause
    exit /b 1
)

echo.
echo 正在执行 data.sql...
"%MYSQL_PATH%" -u root -p%MYSQL_PASSWORD% -e "source src/main/resources/db/data.sql"

if %errorlevel% neq 0 (
    echo.
    echo 执行data.sql失败，尝试手动执行...
    echo 请打开 src/main/resources/db/data.sql 文件
    echo 在MySQL客户端中手动执行
    pause
    exit /b 1
)

echo.
echo ====================================
echo 数据库脚本执行完成！
echo ====================================
pause
