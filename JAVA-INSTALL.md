# Java 17 安装指南（macOS）

本项目需要 **Java 17+**，以下是几种安装方式，推荐使用 **SDKMAN**（可以管理多个 Java 版本，不污染环境）。

## 🎯 方式一：使用 SDKMAN（推荐 ⭐）

SDKMAN 可以管理多个 Java 版本，非常适合开发环境，不会污染系统。

### 1. 安装 SDKMAN

```bash
# 安装 SDKMAN
curl -s "https://get.sdkman.io" | bash

# 重新加载 shell 配置
source "$HOME/.sdkman/bin/sdkman-init.sh"
```

### 2. 安装 Java 17

```bash
# 查看可用的 Java 17 版本
sdk list java | grep 17

# 安装 Java 17（推荐使用 Temurin）
sdk install java 17.0.12-tem

# 或者安装最新的 Java 17 LTS
sdk install java 17.0.12-tem

# 设置为默认版本
sdk default java 17.0.12-tem
```

### 3. 验证安装

```bash
java -version
# 应该显示 openjdk version "17.0.12"
```

### 4. 切换 Java 版本

```bash
# 查看已安装的版本
sdk list java | grep installed

# 切换到 Java 17
sdk use java 17.0.12-tem

# 切换到其他版本（如 Java 11）
sdk use java 11.0.11-open
```

### 5. 在项目中使用特定版本

可以在项目根目录创建 `.sdkmanrc` 文件：

```bash
# 在项目根目录执行
echo "java=17.0.12-tem" > .sdkmanrc

# 进入项目目录时自动切换
sdk env
```

---

## 🍺 方式二：使用 Homebrew（简单快速）

如果你已经安装了 Homebrew，这是最简单的方式。

### 1. 安装 Java 17

```bash
# 安装 OpenJDK 17
brew install openjdk@17

# 或者安装 Temurin（推荐）
brew install --cask temurin@17
```

### 2. 配置环境变量

```bash
# 添加到 ~/.zshrc 或 ~/.bash_profile
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
echo 'export JAVA_HOME="/opt/homebrew/opt/openjdk@17"' >> ~/.zshrc

# 重新加载配置
source ~/.zshrc
```

### 3. 验证安装

```bash
java -version
```

---

## 📦 方式三：直接下载安装包

### 1. 下载 Java 17

访问以下任一网站下载 macOS 安装包：

- **Eclipse Temurin**（推荐）：https://adoptium.net/temurin/releases/?version=17
- **Oracle JDK**：https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
- **Amazon Corretto**：https://aws.amazon.com/corretto/

### 2. 安装

下载 `.dmg` 文件后，双击安装即可。

### 3. 配置环境变量

```bash
# 查找 Java 安装路径
/usr/libexec/java_home -V

# 添加到 ~/.zshrc
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
export PATH=$JAVA_HOME/bin:$PATH

# 重新加载
source ~/.zshrc
```

---

## 🔍 验证安装

安装完成后，验证 Java 版本：

```bash
# 检查 Java 版本
java -version

# 检查 Java 编译器版本
javac -version

# 检查 JAVA_HOME
echo $JAVA_HOME

# 检查 Java 路径
which java
```

应该看到类似输出：
```
openjdk version "17.0.12" 2024-10-15
OpenJDK Runtime Environment Temurin-17.0.12+7 (build 17.0.12+7)
OpenJDK 64-Bit Server VM Temurin-17.0.12+7 (build 17.0.12+7, mixed mode, sharing)
```

---

## 🎯 推荐方案对比

| 方式 | 优点 | 缺点 | 适用场景 |
|------|------|------|----------|
| **SDKMAN** ⭐ | 多版本管理、不污染系统、切换方便 | 需要额外安装 | **推荐**：需要多个 Java 版本 |
| **Homebrew** | 简单快速、与系统集成好 | 版本管理不如 SDKMAN 灵活 | 只需要一个 Java 版本 |
| **直接下载** | 官方安装包、稳定 | 版本切换麻烦 | 企业环境、固定版本 |

---

## 🛠️ 常见问题

### 1. 如何切换 Java 版本？

**使用 SDKMAN：**
```bash
sdk use java 17.0.12-tem
```

**使用 Homebrew：**
```bash
# 查看已安装的版本
/usr/libexec/java_home -V

# 切换版本（临时）
export JAVA_HOME=$(/usr/libexec/java_home -v 17)

# 切换版本（永久，修改 ~/.zshrc）
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

### 2. 如何卸载旧版本？

**SDKMAN：**
```bash
sdk uninstall java 11.0.11-open
```

**Homebrew：**
```bash
brew uninstall openjdk@11
```

### 3. IDE 中如何配置 Java 版本？

**IntelliJ IDEA：**
1. `File` → `Project Structure` → `Project`
2. 设置 `SDK` 为 Java 17
3. 设置 `Language level` 为 17

**Eclipse：**
1. `Preferences` → `Java` → `Installed JREs`
2. 添加 Java 17 的路径

### 4. Maven 使用错误的 Java 版本？

```bash
# 检查 Maven 使用的 Java 版本
mvn -version

# 如果不对，设置 JAVA_HOME
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

---

## 📝 下一步

安装完 Java 17 后：

1. ✅ 验证 Java 版本：`java -version`
2. ✅ 启动 Docker 服务：`./docker-start.sh`
3. ✅ 在 IDE 中运行后端应用

---

## 🔗 相关资源

- [SDKMAN 官网](https://sdkman.io/)
- [Eclipse Temurin](https://adoptium.net/)
- [OpenJDK 官网](https://openjdk.org/)

