plugins {
    kotlin("jvm") version "2.0.20"
    application
}

repositories { mavenCentral() }

dependencies {
    implementation(kotlin("stdlib"))
}

kotlin {
    // Compile & run on Java 21
    jvmToolchain(21)
}

application {
    // Your main() lives in com.tickets.MainKt
    mainClass.set("com.tickets.MainKt")
}

// Give the run task a bigger heap and silence the native-access warning
tasks.withType<JavaExec>().configureEach {
    maxHeapSize = "1g"
    jvmArgs("--enable-native-access=ALL-UNNAMED")
}
