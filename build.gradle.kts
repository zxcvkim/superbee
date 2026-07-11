plugins {
    java
    id("eclipse")
}

repositories {
  maven {
    name = "papermc"
    url = uri("https://repo.papermc.io/repository/maven-public/")
  }
}

dependencies {
  compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
}

java {
  toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

// .jar 복사
tasks.jar {
    doLast {
        copy {
            from(archiveFile)
            into("/home/zxcvkim/projects/minecraft-test-server/plugins")
        }
    }
}
