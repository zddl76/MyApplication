pluginManagement {
    repositories {
        // 🔧 阿里云镜像（放在最前面）
        maven {
            url = uri("https://maven.aliyun.com/repository/public/")
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        maven {
            url = uri("https://maven.aliyun.com/repository/gradle-plugin/")
        }

        // 官方仓库（作为 fallback）
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // 🔧 阿里云镜像（放在最前面）
        maven {
            url = uri("https://maven.aliyun.com/repository/public/")
        }
        maven {
            url = uri("https://maven.aliyun.com/repository/google/")
        }

        // 官方仓库（作为 fallback）
        google()
        mavenCentral()
    }
}

rootProject.name = "My Application"
include(":app")