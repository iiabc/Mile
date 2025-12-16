import io.izzel.taboolib.gradle.*
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    java
    `maven-publish`
    id("io.izzel.taboolib") version "2.0.27"
    kotlin("jvm") version "1.8.22"
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "maven-publish")
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "io.izzel.taboolib")

    // 全局仓库
    repositories {
        mavenCentral()
        maven("https://repo.hiusers.com/releases")
        maven("https://repo.codemc.io/repository/maven-releases/")
        maven("https://repo.codemc.io/repository/maven-snapshots/")
    }

    // TabooLib 配置
    taboolib {
        subproject = true
        version {
            taboolib = "6.2.4-abd325ee"
        }
        env {
            install(Basic, Bukkit, BukkitUtil, BukkitNavigation)
            install(Kether, JavaScript)
        }
    }

    dependencies {
        compileOnly(kotlin("stdlib"))
        // TabooLib 提供的 Bukkit API 映射
        compileOnly("ink.ptms.core:v12104:12104:mapped")
        compileOnly("ink.ptms.core:v12104:12104:universal")
        // Gson
        compileOnly("com.google.code.gson:gson:2.8.7")
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
    }

    tasks.withType<KotlinCompile> {
        kotlinOptions {
            jvmTarget = "1.8"
            freeCompilerArgs = listOf("-Xjvm-default=all")
        }
    }

    configure<JavaPluginConvention> {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    publishing {
        repositories {
            maven {
                name = "HiusersRepo"
                url = uri("https://repo.hiusers.com/releases")
                isAllowInsecureProtocol = true
                credentials {
                    username = project.findProperty("mavenUsername")?.toString() 
                        ?: project.findProperty("MAVEN_USERNAME")?.toString()
                        ?: System.getenv("MAVEN_USERNAME")
                    password = project.findProperty("mavenPassword")?.toString() 
                        ?: project.findProperty("MAVEN_PASSWORD")?.toString()
                        ?: System.getenv("MAVEN_PASSWORD")
                }
            }
            mavenLocal()
        }
        publications {
            create<MavenPublication>("maven") {
                from(components.findByName("java"))
                groupId = project.group.toString()
                artifactId = project.name
                version = project.version.toString()
            }
        }
    }
}
