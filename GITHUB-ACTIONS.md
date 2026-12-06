# 用 GitHub Actions 构建

这个项目已经改成 Minecraft 1.21.1 / NeoForge 21.1.267 的构建配置。

## 上传

1. 在 GitHub 新建一个空仓库。
2. 把本目录里的 `src`、`gradle`、`gradlew`、`gradlew.bat`、`build.gradle`、`settings.gradle`、`gradle.properties`、`.github` 上传到仓库根目录。
3. 不要上传 `build`、`.gradle` 和 `.porting-backup`。

也可以直接解压 `ImmersiveIndustry-1.21-port.zip` 后上传。

## 构建

仓库页面：

```
Actions → Build ImmersiveIndustry 1.21 → Run workflow
```

构建完成后在 Artifacts 下载：

```
ImmersiveIndustry-1.21
```

## 当前预期

构建系统已经能配置，但 Java 源码还是 1.20.1 Forge API，第一次构建会在 `compileJava` 阶段报错。

这些报错就是下一步要移植的清单，不会卡在下载依赖。

## 注意

这是基于 GPL-3.0 的 ImmersiveIndustry 源码修改，公开分发时要保留许可证和源码。
