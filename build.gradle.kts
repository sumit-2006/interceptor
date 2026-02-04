// FIX: Use the OLD package name for the import (even with the new plugin)
import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    java
    application
    // FIX: Use the NEW Plugin ID here
    id("com.gradleup.shadow") version "8.3.8"
}

group = "org.example"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val vertxVersion = "4.5.1" // Updated to 4.5.1 for best stability

dependencies {
    implementation("io.vertx:vertx-core:$vertxVersion")
    implementation("io.vertx:vertx-rx-java3:$vertxVersion")
    implementation("io.vertx:vertx-web-client:$vertxVersion")

    // Database
    implementation("io.vertx:vertx-mysql-client:$vertxVersion")
    implementation("io.ebean:ebean:13.15.0")

    // Utilities
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
    implementation("ch.qos.logback:logback-classic:1.4.11")

    testImplementation("io.vertx:vertx-junit5:$vertxVersion")
    testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

application {
    mainClass.set("io.vertx.core.Launcher")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

// Configures the Shadow Jar (Fat Jar)
tasks.withType<ShadowJar> {
    manifest {
        attributes["Main-Verticle"] = "org.example.MainVerticle"
    }
    mergeServiceFiles()
}