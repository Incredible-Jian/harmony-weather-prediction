# HarmonyOS Weather App

[简体中文](README.md) | [English](README.en.md)

![HarmonyOS](https://img.shields.io/badge/HarmonyOS-API%207-0A59F7)
![Java](https://img.shields.io/badge/Language-Java-orange)
![Gradle](https://img.shields.io/badge/Gradle-7.3-02303A?logo=gradle)

A Java course project for HarmonyOS API 7. It queries city weather and daily living indices through the Juhe Data API, with pages for city search, weather details, and weather types.

## Features and stack

- Search by city name and select frequently used cities.
- View weather details.
- Query daily living indices, including air conditioning, allergy, umbrella, and car-washing advice.
- Display weather types and bundled JSON resources.

The project uses Java, Ability / AbilitySlice, XML layouts, and Gradle, with Gson, json-lib, and Glide dependencies. Queries use city names; available data depends on the Juhe Data API.

## Requirements

- A DevEco Studio environment supporting legacy HarmonyOS Java projects and the API 7 SDK.
- The project declares `compileSdkVersion 7` and HAP plugin `3.1.5.0`.
- Gradle Wrapper 7.3, with JDK and signing configuration compatible with that development environment.

Compatibility with newer DevEco Studio versions has not been verified. The SDK, device signing credentials, and a valid API key are not included.

## Getting started

1. Open the repository root in DevEco Studio, configure the SDK, and sync Gradle.
2. Copy [`weather.properties.example`](entry/src/main/resources/rawfile/weather.properties.example) to `weather.local.properties` in the same directory.
3. Set `JUHE_API_KEY=your-juhe-api-key` in the copied file. Your account needs access to the weather query and living-index APIs.
4. Configure a compatible device or emulator and debug signing, then run the `entry` module.

The relevant pages show a configuration message when the key is missing. The local configuration file is excluded from Git. Its contents are bundled into the app, so this setup is intended for personal development; use your own backend proxy when distributing the app publicly. Replace any old key previously committed to source control in the provider dashboard.

Weather requests depend on network connectivity, API quotas, and account permissions. The current code uses HTTP endpoints and allows cleartext traffic in `config.json`. Verify the provider's HTTPS support and test compatibility before deployment.

## Structure

```text
entry/src/main/java/com/example/finalwork/
  bean/           Weather and living-index data models
  slice/          Pages and interaction logic
  utils/          HTTP, resource loading, list providers, local configuration
entry/src/main/resources/
  base/layout/    XML page layouts
  rawfile/        Sample JSON and local configuration template
entry/src/main/config.json   App entry point and network permissions
gradle/wrapper/              Gradle launcher configuration
```

## Verification and maintenance

Build in a compatible IDE and verify city search, living indices, missing-key behavior, and API errors. Device regression tests have not been completed, and the external weather APIs were not called during the repository cleanup.

## Project scope

The current version uses manually selected cities and does not implement location detection. Forecast coverage depends on the actual API response and page implementation. This is a legacy HarmonyOS Java course project; see the requirements and verification notes above.

## License

No repository license has been specified. Third-party dependencies retain their respective licenses.
