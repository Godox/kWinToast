plugins {
    kotlin("jvm") version "1.9.10"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.bytedeco:javacpp:1.5.8")
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-xml:2.18.1")

    testImplementation(kotlin("test"))
}

// Copier la DLL/.so générée par le projet natif dans resources
tasks.register<Copy>("copyNative") {
    dependsOn(":native:build")
    val os = org.gradle.internal.os.OperatingSystem.current()
    val libFile = when {
        os.isWindows -> "../native/build/libs/native/shared/debug/native.dll"
        os.isMacOsX -> "../native/build/libs/native/shared/debug/libnative.dylib"
        else -> "../native/build/libs/native/shared/debug/libnative.so"
    }
    from(libFile)
    into(layout.buildDirectory.dir("resources/main"))
}

//tasks.named("processResources") {
//    dependsOn("copyNative")
//}
