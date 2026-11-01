# HarmonyOS 天气查询应用

[简体中文](README.md) | [English](README.en.md)

![HarmonyOS](https://img.shields.io/badge/HarmonyOS-API%207-0A59F7)
![Java](https://img.shields.io/badge/Language-Java-orange)
![Gradle](https://img.shields.io/badge/Gradle-7.3-02303A?logo=gradle)

使用 Java 编写的 HarmonyOS API 7 天气课程项目，通过聚合数据接口查询城市天气和生活指数，包含城市搜索、天气详情与天气类型展示页面。

## 功能与技术

- 城市名称搜索及常用城市快捷选择。
- 天气详情展示。
- 生活指数查询，如空调、过敏、带伞和洗车建议。
- 本地 JSON 资源与天气类型列表。

项目采用 Java、Ability / AbilitySlice、XML 布局与 Gradle；使用 Gson、json-lib 和 Glide 等依赖。天气查询以城市名称为输入，返回内容取决于聚合数据接口。

## 环境

- 支持 HarmonyOS Java 工程与 API 7 SDK 的 DevEco Studio 环境。
- 工程声明 `compileSdkVersion 7`、HAP 插件 `3.1.5.0`。
- Gradle Wrapper 使用 7.3；JDK 与签名设置应与上述旧版开发环境配套。

新版 DevEco Studio 是否支持此旧工程需要实际验证。仓库没有附带 SDK、设备签名或有效接口密钥。

## 启动

1. 在 DevEco Studio 中打开仓库根目录，配置 SDK 并同步 Gradle。
2. 复制 [`weather.properties.example`](entry/src/main/resources/rawfile/weather.properties.example) 为同目录的 `weather.local.properties`。
3. 在复制文件中设置 `JUHE_API_KEY=你的聚合数据密钥`，确认账号有天气查询和生活指数接口权限。
4. 配置兼容设备或模拟器、调试签名，然后运行 `entry` 模块。

未配置密钥时，相关页面会提示配置。本地配置已加入 `.gitignore`。密钥会随应用资源打包，适用于个人调试；公开分发时应通过自己的后端代理请求天气服务。此前写入源码的旧密钥应在服务商后台更换。

天气数据来自外部接口，网络、配额与账号权限会影响查询。源码目前使用 HTTP 接口，并在 `config.json` 中允许明文流量；上线前需要核实服务商 HTTPS 支持并完成兼容测试。

## 目录

```text
entry/src/main/java/com/example/finalwork/
  bean/           天气与生活指数数据结构
  slice/          页面及交互逻辑
  utils/          请求、资源读取、列表与本地配置工具
entry/src/main/resources/
  base/layout/    XML 页面布局
  rawfile/        示例 JSON 和本地配置模板
entry/src/main/config.json   应用入口与网络权限
gradle/wrapper/              Gradle 启动配置
```

## 验证与维护

在配套 IDE 中构建，并验证城市搜索、生活指数、无密钥和接口错误等场景。当前没有完成设备运行回归，外部天气接口也未在整理过程中调用。

## 项目范围

当前版本使用手动选择城市的查询方式，未实现定位。预报天数需以实际接口响应及页面展示为准。源码属于旧版 HarmonyOS Java 课程工程，运行条件和验证范围见上文。

## 许可证

仓库尚未指定许可证；第三方依赖沿用各自许可证。
