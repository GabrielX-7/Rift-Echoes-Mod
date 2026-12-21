# GitHub 云端构建（v1.1.0）

1. 把本目录内的工程文件上传到 GitHub 仓库根目录，遇到同路径文件时选择覆盖。
2. 确保 `.github/workflows/main.yml` 已上传；`build.yml` 也可保留。
3. 打开仓库顶部 Actions，选择 `Build Forge Mod`，点击 Run workflow。
4. 等待绿色勾。进入成功的运行记录，在 Summary 底部找到 Artifacts。
5. 下载 `rift-echoes-forge-1.20.1-v1.1.0`，解压得到 `rift_echoes-1.1.0.jar`。
6. 将 JAR 放进 `.minecraft/mods`，并先删除旧版 `rift_echoes-1.0.0.jar`。

构建环境：Java 17、Gradle 8.8、Minecraft Forge 1.20.1-47.3.0。
