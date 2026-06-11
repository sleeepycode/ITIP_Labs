plugins { id("java-library") }

group = "org.example"
version = "1.0-SNAPSHOT"

java { toolchain { languageVersion = JavaLanguageVersion.of(17) } }

repositories { mavenCentral() }

dependencies { api("org.apache.commons:commons-lang3:3.17.0") }
