import java.time.LocalDateTime

plugins {
    id("java")
    id("application")
    id("com.gradleup.shadow") version "9.0.0-beta4"
}

group = "org.example"
version = "1.0-SNAPSHOT"

java { toolchain { languageVersion = JavaLanguageVersion.of(17) } }

repositories { mavenCentral() }

dependencies {
    implementation("org.apache.commons:commons-lang3:3.17.0")
    implementation("ch.qos.logback:logback-classic:1.5.12")
    implementation("org.slf4j:slf4j-api:2.0.16")
    implementation(project(":string-utils"))
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

application { mainClass.set("org.example.Main") }

tasks.withType<Test> { useJUnitPlatform() }
tasks.named<JavaExec>("run") { standardInput = System.`in` }

tasks.shadowJar {
    archiveClassifier.set("all")
    manifest { attributes["Main-Class"] = "org.example.Main" }
}

abstract class PrintInfoTask : DefaultTask() {
    @TaskAction
    fun print() {
        println("======================================")
        println("Это моя первая пользовательская задача!")
        println("Проект: ${project.name}")
        println("Версия Gradle: ${project.gradle.gradleVersion}")
        println("======================================")
    }
}

tasks.register<PrintInfoTask>("printInfo") {
    group = "Custom"
    description = "Выводит информацию о проекте"
}

abstract class GenerateBuildPassportTask : DefaultTask() {
    @get:OutputFile
    abstract val buildNumberFile: RegularFileProperty

    @TaskAction
    fun generate() {
        val gitCommitHash = getGitCommitHash()
        val username = System.getenv("USERNAME") ?: System.getenv("USER") ?: "unknown"
        val os = System.getProperty("os.name")
        val javaVersion = System.getProperty("java.version")
        val dateTime = LocalDateTime.now().toString()
        val bnFile = buildNumberFile.get().asFile
        var buildNumber = 1
        if (bnFile.exists()) buildNumber = (bnFile.readText().trim().toIntOrNull() ?: 0) + 1
        bnFile.parentFile.mkdirs()
        bnFile.writeText(buildNumber.toString())
        val props = buildString {
            appendLine("username=$username")
            appendLine("os=$os")
            appendLine("javaVersion=$javaVersion")
            appendLine("buildDateTime=$dateTime")
            appendLine("welcomeMessage=Добро пожаловать в систему сборки!")
            appendLine("gitCommitHash=$gitCommitHash")
            appendLine("buildNumber=$buildNumber")
        }
        val resDir = project.file("src/main/resources")
        if (!resDir.exists()) resDir.mkdirs()
        project.file("src/main/resources/build-passport.properties").writeText(props)
        println("Паспорт сборки создан. Номер сборки: $buildNumber")
    }

    private fun getGitCommitHash(): String {
        return try {
            if (!project.file(".git").exists()) return "not-a-git-repo"
            val process = ProcessBuilder("git", "rev-parse", "HEAD").directory(project.projectDir).redirectErrorStream(true).start()
            val output = process.inputStream.bufferedReader().readText().trim()
            if (process.waitFor() == 0 && output.isNotEmpty()) output else "no-git-commit"
        } catch (e: Exception) { "git-not-available" }
    }
}

val generateBuildPassport = tasks.register<GenerateBuildPassportTask>("generateBuildPassport") {
    group = "Custom"
    description = "Создаёт build-passport.properties"
    buildNumberFile.set(layout.buildDirectory.file("build-number.txt"))
}

tasks.named("processResources") { dependsOn(generateBuildPassport) }
