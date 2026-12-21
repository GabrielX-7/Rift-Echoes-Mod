# AetherLite Shader Pack

**轻量级写实风格 Minecraft Shader Pack**  
版本：0.1.0-alpha  
目标环境：Minecraft Java 1.20.1 / Forge 47.3.0 / Oculus（Iris 的 Forge 分支）

AetherLite 是标准 shader pack，不是 Forge jar 模组，也不是单纯的资源包。它在 GPU 着色阶段处理水面、天空、阴影与后期画面。

## 视觉目标

- **水体**：生物群系水色、Fresnel 边缘反射、太阳高光、可选屏幕空间反射（SSR）。
- **天空**：昼夜渐变、日落暖色、轻量程序化云层、夜间星点。
- **光照**：实时阴影、4-tap PCF、冷暖色温、火把暖光。
- **性能**：默认 1024 阴影贴图；SSR 仅做 10 次步进；云层和 SSR 可单独关闭。
- **不过度堆料**：不使用路径追踪、体素全局光照或昂贵的全屏模糊。

## 安装

1. 安装 Minecraft 1.20.1、Forge 47.3.0，以及相互匹配的 Oculus 与 Embeddium（或整合包指定的渲染依赖）。
2. 将发布包 AetherLite-0.1.0-alpha.zip 原样放进 .minecraft/shaderpacks，不要解压。
3. 启动游戏，在视频设置的 Shader Packs / 光影包中选择 AetherLite。
4. 不要同时安装 OptiFine。

## 推荐设置

默认 Balanced 配置：
- 阴影贴图：1024
- 阴影距离：96 blocks
- 水面 SSR：开启
- 程序化云层：开启

帧率不理想时，建议依次关闭 WATER_REFLECTIONS、关闭 PROCEDURAL_CLOUDS、把阴影分辨率调到 512、把阴影距离降到 64。

RTX 3060 Laptop 6GB 可以从默认配置起步；实际帧率仍取决于分辨率、渲染距离、驱动、模组数量与笔记本功耗策略。项目不提供未经测试的 FPS 承诺。

## 当前状态与限制

这是 0.1.0-alpha 原型，不是 Complementary、BSL 或 Photon 的完整替代品。当前重点是天空、水体、基础实时阴影和轻量后处理。

SSR 只能反射屏幕内可见的几何体，屏幕外物体、遮挡后物体和部分透明物体不会正确出现在反射中。当前源码尚未在实际 Minecraft 1.20.1 + Forge 47.3.0 + Oculus 客户端内启动验证。首次加载后如遇 shader compile error，请提供 latest.log 或 Oculus shader log 继续修复。

## 目录

- shaders/：GLSL 着色器程序
- shaders/lib/：共享设置
- shaders/lang/：选项本地化

## License

原创 shader 源码采用 MIT License。Minecraft、Forge、Oculus 与 Iris 均属于各自权利人，本项目不包含它们的代码或二进制文件。
