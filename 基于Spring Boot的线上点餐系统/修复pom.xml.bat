@echo off
chcp 65001 >nul
echo 正在修复pom.xml文件...
powershell -Command "(Get-Content 'pom.xml' -Raw) -replace '<n>Online Order System</n>', '<name>Online Order System</name>' | Set-Content 'pom.xml' -Encoding UTF8"
echo 修复完成！
pause
