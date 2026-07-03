# kotlinx-atomicfu（MYKMP fork）

本仓库是 MYKMP 对 [Kotlin/kotlinx-atomicfu](https://github.com/Kotlin/kotlinx-atomicfu) 的二次开发 fork，在上游基础上新增了鸿蒙（HarmonyOS / OpenHarmony）平台支持，使原子操作库可在 `ohosArm64` target 上运行。

## 版本

- 版本号：`0.30.0-beta-alipay`（对应上游 `0.30.0-beta`）

## 构建与发布

### 发布到 Maven Local

```bash
JAVA_HOME=$JAVA_HOME \
./gradlew \
  -p . \
  --console=plain --no-daemon --no-configuration-cache \
  -Pkotlin.native.version=2.3.0.1-alipay \
  :atomicfu:publishToMavenLocal :atomicfu-gradle-plugin:publishToMavenLocal
```
