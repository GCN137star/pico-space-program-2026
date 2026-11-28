# PICO Space Program 2026 — 中国区开发者大赛参赛作品

本仓库为 **PICO Space Program 2026 中国区开发者大赛** 参赛工程，赛道 **PICO Spatial**（Android + PICO Spatial SDK，Kotlin）。

目标：**最佳 PICO Spatial 应用**。

## 当前状态

| 阶段 | 内容 | 状态 |
|---|---|---|
| P0 | 环境与构建链路打通（PICO SDK / Android SDK / Gradle 8.13 / `app-debug.apk`） | ✅ 已打通，构建产出 34 MB APK |
| P1 | 选题与差异化、技术路线论证（见 `docs/`） | ✅ 文档已落盘 |
| P2 | 多窗口空间应用主体功能开发 | 进行中 |
| P3 | 空间交互 + 空间音频 + 视觉打磨 | 待开发 |
| P4 | 真机/模拟器验证与证据留档 | 待开发 |
| P5 | 提交材料（演示视频、路演材料、源码说明） | 待产出 |

进度实时记录于 `docs/00_进度.md`。

## 目录结构

```
app/WelcomeSpace/          PICO Spatial SDK 工程（Kotlin）
  app/src/main/            Main.kt / HomeStage.kt / platform 层
docs/                      选题、技术路线、进度文档
submission/                参赛提交材料（视频、截图、说明）
```

## 构建

前置：Android SDK、PICO Spatial Tools。本机通过 `local.properties` 指定绝对路径（该文件不入库）。

```bash
cd app/WelcomeSpace
./gradlew assembleDebug
# 产物：app/build/outputs/apk/debug/app-debug.apk
```

## 开源说明

MIT License（见 `LICENSE`），允许二次开发与分发，符合赛事「开源可二次开发」评分项。
