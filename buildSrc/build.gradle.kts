import java.util.*

plugins {
    `kotlin-dsl`
}

val props = Properties().apply {
    file("../gradle.properties").inputStream().use { load(it) }
}

val kotlinVersion = props.getProperty("defaultKotlinVersion")

repositories {
    mavenLocal()
    maven {
        url = uri("https://mykmp-cn-shanghai.devops.aliyuncs.com/packages/api/protocol/maven/1585-release-a6wqiz")
        // 只读凭证，用于依赖拉取
        credentials {
            username = "5a59cbcd-8eca-4d13-bfef-b2524c554e8b"
            password = "6udwdad)zZp1"
        }
    }
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    fun gradlePlugin(id: String, version: String): String = "$id:$id.gradle.plugin:$version"
    implementation(gradlePlugin("org.jetbrains.kotlin.multiplatform", kotlinVersion))
}

kotlin {
    compilerOptions.allWarningsAsErrors = true
}
