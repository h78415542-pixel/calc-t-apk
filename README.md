# 做T计算器 · 安卓 WebView 工程包

把单文件 HTML 计算器封装成安卓 App 的完整工程。应用名：**做T计算器**，包名 `com.zuot.calculator`。

> **为什么压缩包里没有 `.apk`？**
> 当前云端环境没有 JDK、Android SDK、Gradle 和签名工具，无法直接编译并签名出可安装 APK。
> 按需求约定「不要长时间盲装环境」，因此交付的是**可直接构建出 APK 的完整工程**。
> 详细探测结果见 [环境检查报告.md](./环境检查报告.md)。

---

## 一、快速开始（3 步出 APK）

前置条件（在本机准备，非云端）：
- **Android Studio**（Hedgehog 2023.1.1 或更高），或命令行 **JDK 17 + Android SDK Platform 35 + Build-Tools**
- 首次同步需联网下载 Gradle 8.11.1 与依赖

```bash
# 1. 解压本压缩包，进入工程目录
cd 做T计算器_安卓工程/android

# 2. 构建 debug 包（Windows 用 gradlew.bat assembleDebug）
./gradlew assembleDebug

# 3. 产物位置（已带 debug 签名，可直接安装）
#    android/app/build/outputs/apk/debug/app-debug.apk
```

用 Android Studio 打开 `android/` 目录，等 Gradle Sync 完成后点 **Run ▶** 也可直接装到手机。

### 另一条路：在云端直接构建 APK

工程内已附 `android/.github/workflows/build-apk.yml`。把 `android/` 作为仓库根目录推送到 GitHub，
在 **Actions → Build APK → Run workflow** 手动触发（或 push 触发），云端会自动装好 JDK 17 与
Android SDK、跑单元测试、产出 `app-debug.apk`，并在工作流页面以 **Artifact** 形式提供下载。
这条路径不需要你本机安装 Android Studio，也符合「在云端生成」的诉求。

APK 安装方式：
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```
或把 `app-debug.apk` 传到手机，点击安装（需允许「安装未知来源应用」）。

---

## 二、目录结构

```
做T计算器_安卓工程/                 ← 唯一顶层文件夹（整包删除只需删它）
├── README.md                        ← 本文件
├── 环境检查报告.md                  ← 云端环境探测结论与需求对照表
├── android/                         ← 完整 Android Studio 工程
│   ├── settings.gradle / build.gradle / gradle.properties
│   ├── gradlew / gradlew.bat / gradle/wrapper/   ← 官方 Gradle Wrapper（含 jar）
│   └── app/
│       ├── build.gradle
│       ├── proguard-rules.pro
│       └── src/
│           ├── main/
│           │   ├── AndroidManifest.xml
│           │   ├── assets/index.html            ← 【原始 HTML，字节级未改动】
│           │   ├── java/com/zuot/calculator/
│           │   │   ├── common/                  ← 常量、日志、WebView 配置、资源拦截
│           │   │   └── ui/                     ← MVP：Activity / Contract / Presenter
│           │   └── res/                        ← 布局、颜色、主题、启动图标、备份规则
│           ├── test/                           ← JUnit + Mockito 单元测试
│           └── androidTest/                    ← Espresso UI 测试
├── 原始HTML备份.html                ← 便于直接双击在浏览器核对，与 assets 内文件一致
└── 中间产物/                        ← 提取记录、校验报告、依赖来源、缓存副本
```

**整包删除**：解压后你只会得到 `做T计算器_安卓工程/` 这**一个**文件夹，工程文件、中间产物、最终结果都在里面；后续不需要时删掉这一个文件夹即可，不会在桌面散落残留文件。

---

## 三、HTML 保真说明（需求第 1 条）

- `android/app/src/main/assets/index.html` 由 docx 正文按 `<w:t>` 节点**逐字还原**，与原文 **SHA256 完全一致**：
  `f670156438830150287fd304042e397e6897029152fc7b58df52c14d75fbf8c1`
- 四个固定费率常量原样保留，未做任何调整：

  | 常量 | 值 | 含义 |
  | --- | --- | --- |
  | `COMM_RATE` | `0.0001` | 佣金万 1 |
  | `MIN_COMM` | `5.00` | 最低佣金 5 元 |
  | `TRANSFER_RATE` | `0.00001` | 沪市过户费万 0.1 |
  | `STAMP_RATE` | `0.0005` | 卖出印花税万 5 |

- CSS、DOM 结构、`onclick` 交互、`calculate()` 等全部函数**一处未改**。
- 工程内 `HtmlIntegrityTest` 会在每次 `./gradlew test` 时自动校验上述费率与核心函数；万一有人误改 HTML，测试会失败，防止计算规则被悄悄改动。

### 为保持界面与交互一致所做的壳层适配

| 原网页行为 | App 内处理 |
| --- | --- |
| `alert()` 校验提示（如「请至少输入买入或卖出的价格和数量！」） | `WebChromeClient.onJsAlert` 桥接为原生对话框，提示不丢失 |
| `viewport maximum-scale=1.0, user-scalable=no` | WebView 关闭缩放、固定 `setTextZoom(100)`，布局不被系统字体撑变形 |
| 浅色 CSS 配色 | 关闭强制深色 / 算法反色，固定浅色主题，避免夜间模式反色改样式 |
| 纯本地单文件 | 自定义 `shouldInterceptRequest` 从 assets 读取，禁用 `file://`、不申请联网权限、不添加 JS 桥 |
| 旋转屏幕 | Manifest 声明 `configChanges`，旋转不重建 Activity，已填数据不丢失 |

---

## 四、技术选型

- **原生 WebView 工程**（而非 Capacitor 运行时）：零第三方运行时依赖，只需 Android SDK 即可构建，离线可用、体积最小、最不容易因依赖版本冲突构建失败。
- 采用 **MVP 分层**（`ui` + `common`），成员变量 `m` 前缀、常量大写、注释只标注用途、统一 `LogUtil`、具体异常捕获，符合团队 Android 编码规范。
- Gradle Wrapper 与 `gradlew` 脚本取自 Capacitor 官方 Android 模板（Gradle 8.11.1 / AGP 8.7.2），保证 `./gradlew` 开箱可用。
- 启动图标为按界面主色 `#1A56DB` 生成的专属「T」标（含 5 档密度 + 自适应图标），非默认机器人图标。

---

## 五、验证命令

```bash
cd android
./gradlew test                 # 单元测试：费率完整性、URL 规则、Presenter
./gradlew assembleDebug        # 构建可安装 APK
./gradlew lint                 # 静态检查（可选）
```

---

## 六、注意事项

- `targetSdk` 设为 34、`compileSdk` 35，兼容 Android 6.0（API 23）及以上设备。
- `minifyEnabled false`，未做代码混淆，便于审阅。
- 应用**不申请任何运行时权限**，不访问网络，所有计算在设备本地完成。
- debug 包使用 Android 自动生成的 debug 签名；若需上架应用商店，请自行配置正式签名与 `versionCode` / `versionName`。
