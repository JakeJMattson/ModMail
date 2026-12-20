group = "me.jakejmattson"
version = "4.0.0"
description = "A report management bot"

plugins {
    kotlin("jvm") version "2.5.0"
    kotlin("plugin.serialization") version "2.5.0"
    id("com.gradleup.shadow") version "9.6.1"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("me.jakejmattson:DiscordKt:0.24.0")
}

tasks {
    kotlin {
        jvmToolchain(17)
    }

    compileKotlin {
        doLast("writeProperties") {}
    }

    register<WriteProperties>("writeProperties") {
        property("name", project.name)
        property("description", project.description.toString())
        property("version", version.toString())
        property("url", "https://github.com/JakeJMattson/ModMail")
        destinationFile = file("src/main/resources/bot.properties")
    }

    shadowJar {
        archiveFileName.set("ModMail.jar")
        manifest {
            attributes["Main-Class"] = "me.jakejmattson.modmail.MainKt"
        }
    }
}