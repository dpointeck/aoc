plugins {
    kotlin("jvm") version "2.5.0"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

application {
    // Pick the day with -Pday=02; day02/Day02.kt runs as day02.Day02Kt.
    mainClass = (findProperty("day") ?: "01").let { "day$it.Day${it}Kt" }
}

tasks.test {
    useJUnitPlatform()
}
