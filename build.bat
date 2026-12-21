@echo off
chcp 65001 >nul
where gradle >nul 2>nul
if errorlevel 1 (
  echo 未找到 Gradle。请安装 Gradle 8.x，并确保 gradle 命令加入 PATH。
  pause
  exit /b 1
)
java -version
if errorlevel 1 (
  echo 未检测到 Java。请安装 64 位 JDK 17。
  pause
  exit /b 1
)
gradle build
if errorlevel 1 (
  echo 构建失败，请检查上方错误日志。
) else (
  echo 构建成功：build\libs\rift_echoes-1.0.0.jar
)
pause
