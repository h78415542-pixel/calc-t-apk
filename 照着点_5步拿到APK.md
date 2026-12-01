# 照着点：5 步拿到 APK（不用装 Android Studio）

要上传的工程目录：`做T计算器_安卓工程/android/`
（49 个文件，已校验：无 local.properties / build 残留，gradlew 为 LF 换行，Linux 可执行）

---

## 第 1 步 · 新建仓库（你现在打开的页面就能做）

| 字段 | 填什么 |
| --- | --- |
| Repository name | `zuot-calculator-android` |
| 可见性 | **Public**（私有仓库也能跑 Actions，但有免费额度限制） |
| Add a README / .gitignore / license | **三个都不要勾**（空仓库最省事，避免和上传文件冲突） |

点 **Create repository**。

## 第 2 步 · 上传工程文件

在空仓库页点 **uploading an existing file**（或 `Add file → Upload files`），
把 `android/` 里的这些**可见内容**全部拖进上传区：

```
app/  gradle/  build.gradle  settings.gradle  gradle.properties  gradlew  gradlew.bat
```

然后 **Commit changes**。

> ⚠️ 坑：`.github/` 和 `.gitignore` 是隐藏项，网页拖拽上传通常会漏掉，
> 漏了 `.github/workflows/` 就**不会有 APK**。所以第 3 步必须单独补。

## 第 3 步 · 补上工作流（关键）

`Add file → Create new file`，在文件名输入框里**直接填完整路径**：

```
.github/workflows/build-apk.yml
```

把本目录下 `build-apk.yml` 的内容**整段复制粘贴**进去，Commit changes。

> 因为工作流里写了 `push` 触发，这次提交会**自动开始构建**，不用手动点 Run workflow。

## 第 4 步 · 看构建

顶部 **Actions** → 左侧 **Build APK** → 点最新一次运行。
等 `Build debug APK` 变绿即成功（首次约 5–10 分钟，云端在下载 Gradle 8.11.1 与 AGP 8.7.2）。

## 第 5 步 · 下载安装包

运行页底部 **Artifacts** → 下载 `做T计算器-debug-apk`（是个 zip），
解压得到 `app-debug.apk`，传到手机点安装即可（已带 debug 签名，可直接装）。

---

## 如果某一步报错

把 Actions 运行页里的报错日志整段发我，我只改对应配置，不重复探测环境、不重装工具链。

## 备注

- 本地零安装：JDK 17 / SDK Platform 35 / build-tools 全部由 GitHub 托管 runner 提供。
- 产物路径：`app/build/outputs/apk/debug/app-debug.apk`。
- 工作流同时跑 `./gradlew test`（含 HtmlIntegrityTest 费率常量校验），测试不过会红灯，属正常保护。
