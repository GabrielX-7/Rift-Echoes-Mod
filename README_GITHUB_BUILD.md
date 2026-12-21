# 裂隙回响：GitHub 云端构建

本工程目标为 Minecraft 1.20.1 / Forge 47.3.0，使用 Java 17。当前源码包附带 `.github/workflows/build.yml`，由 GitHub Actions 在云端构建 JAR。

## 操作步骤

1. 登录 GitHub，创建一个空仓库（例如 `rift-echoes`）。
2. 解压本工程 ZIP，把解压后的**全部文件和文件夹**上传到仓库根目录。注意要包含隐藏的 `.github` 文件夹。
3. 提交文件后，打开仓库的 **Actions** 页面，进入 **Build Forge Mod** 工作流。
4. 等待运行结束。绿色勾表示构建步骤成功；点开这次运行，在 **Artifacts** 区域下载 `rift-echoes-forge-1.20.1`。
5. 解压下载包，得到 `rift_echoes-1.0.0.jar`，放进 Minecraft 1.20.1 Forge 的 `mods` 文件夹。

## 兼容环境

- Minecraft 1.20.1
- Forge 47.3.0 或兼容的 Forge 47.x
- Java 17

此工作流配置的是自动构建流程，不代表当前源码已经通过云端编译或游戏内测试。只有 GitHub Actions 显示成功并生成 Artifact 后，才算拿到实际 JAR。
