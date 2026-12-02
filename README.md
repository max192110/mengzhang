# 萌账本 · 安卓版

一个给自己用的小记账 App：粉粉的、圆圆的，点开就能记，**不用注册、不用登录**，数据全存在手机本地。

- 记支出 / 收入，11 种支出分类 + 5 种收入分类，带可爱图标
- 首页看本月支出、收入、结余和最近账单，可设月度预算
- 明细按天分组，能筛选、能点进去改和删
- 统计页有环形图、分类排行、收支对比
- 数据可导出成备份文件（.json）或表格（.csv），也能导回来
- 完全离线，界面就是 `app/src/main/assets/index.html` 这一个文件

---

## 一、怎么拿到 APK（只做一次，之后一键重出包）

手机上没有编译环境，所以用 GitHub 的免费服务器帮你编译。

### 第 1 步：准备一个 GitHub 账号
手机浏览器打开 https://github.com ，注册（免费），邮箱验证一下。

### 第 2 步：新建仓库并上传代码
1. 网页右上角 `+` → **New repository**
2. 名字随便，比如 `mengzhang`，可见性选 **Private**（私有也行，Actions 照样免费跑）或 Public，点 **Create repository**
3. 进入仓库后点 **uploading an existing file**（或者 `Add file` → `Upload files`）
4. 把本文件夹里的**所有内容**拖进去（`app` 文件夹、`build.gradle.kts`、`settings.gradle.kts`、`gradle.properties`、`.github` 文件夹、`.gitignore`）
   - 手机上不方便拖拽的话，用电脑上传会轻松很多
   - ⚠️ `.github` 是隐藏文件夹，**必须上传**，它就是自动打包的脚本。如果上传时被跳过（仓库里没有 `.github/workflows/build-apk.yml`），用第 4 步的手动办法补上
5. 最后点 **Commit changes**

### 第 3 步：等它自动编译
- 点仓库顶部的 **Actions** 标签
- 会看到一条 `打包 APK` 正在跑（黄色圆点），等 2~4 分钟变成绿色对勾
- 点进去，页面底部 **Artifacts** → 下载 `萌账本-apk`（是个 zip）
- 解压得到 **mengzhang.apk**，传到手机安装

### 第 4 步（备用）：仓库里没有 workflow 文件时手动补
在仓库页面点 `Add file` → `Create new file`，文件名填：

```
.github/workflows/build-apk.yml
```

把下面内容粘进去，Commit：

```yaml
name: 打包 APK
on:
  push:
    branches: [ main, master ]
  workflow_dispatch:
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'
      - uses: gradle/actions/setup-gradle@v4
        with:
          gradle-version: '8.7'
      - run: gradle assembleDebug --no-daemon --stacktrace
      - name: 上传 APK
        uses: actions/upload-artifact@v4
        with:
          name: 萌账本-apk
          path: app/build/outputs/apk/debug/*.apk
```

---

## 二、手机上安装

1. 把 `mengzhang.apk` 存到手机（微信传文件、网盘、数据线都行）
2. 文件管理器里点它 → 系统会提示"未知来源"，选择**允许**（不同品牌叫法不一样：允许安装未知应用 / 允许来自此来源）
3. 安装完桌面上会出现粉色小猫图标，打开就是账本了

> 这个包装的是 debug 签名，安装时可能提示"未经过 Google Play 保护"，点仍然安装即可，自己用没问题。

## 三、以后想改、想升级

- **改样子/功能**：直接编辑 `app/src/main/assets/index.html`（就是普通网页），改完在仓库里覆盖上传，Actions 会自动重新打包
- **升级安装**：每次打包用的签名不同，新版本**不能直接覆盖旧版本**，需要先卸载。所以升级前先打开 App → 我的 → 数据 → **导出**，存一份 json；装好新版 → 导入那份 json，记录全回来
- **版本号**：想改显示版本，编辑 `app/build.gradle.kts` 里的 `versionName`

## 四、常见问题

**Actions 一直失败？**
点进失败的任务看红色那一步的日志。最常见原因是 `.github` 文件夹没上传成功，用上面的第 4 步补文件。

**能不能不装 App，直接用？**
可以。把 `app/src/main/assets/index.html` 发到手机，用 Chrome 打开就能记账（逻辑完全一样）。缺点是本地网页的存储可能被浏览器清理，记得定期导出备份。

**数据会丢吗？**
不会上传到任何服务器，但也意味着**卸载 App 就没了**。养个习惯：每月导出一次备份，存网盘或发自己微信。

**想换颜色/加分类？**
`index.html` 顶部的 `:root{}` 里是一套粉色配色变量；`CATS` 对象里是分类清单，照着加一行就是一个新分类。

## 五、工程结构

```
app/src/main/assets/index.html      整个 App 的界面和逻辑（单文件网页）
app/src/main/java/.../MainActivity.java  安卓外壳：全屏 WebView + 导出保存 + 返回键
app/src/main/res/                   图标、名称、主题
.github/workflows/build-apk.yml     自动打包脚本
```
