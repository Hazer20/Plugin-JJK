plugins {
    java
    id("xyz.jpenilla.run-paper") version "2.3.1"
}

group = "dev.jjk"
version = "1.0.0"

repositories {
    mavenCentral()
    maven { name = "papermc"; url = uri("https://repo.papermc.io/repository/maven-public/") }
    maven { name = "breweryteam"; url = uri("https://repo.breweryteam.dev/releases/") }
    maven { name = "jsinco"; url = uri("https://repo.jsinco.dev/releases") }
    maven { name = "modrinth"; url = uri("https://api.modrinth.com/maven") }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
    compileOnly("com.dre.brewery:BreweryX:3.4.5-SNAPSHOT#4")
    compileOnly("maven.modrinth:breweryrecipes:2.0.0")
    testImplementation(platform("org.junit:junit-bom:6.0.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
    options.encoding = "UTF-8"
}

tasks.processResources {
    filesMatching("plugin.yml") { expand("version" to project.version) }
}

tasks.test { useJUnitPlatform() }

tasks.runServer { minecraftVersion("1.21.11") }
