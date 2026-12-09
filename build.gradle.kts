plugins {
	java
	alias(libs.plugins.run.paper)
}

version = providers.gradleProperty("plugin_version").get()
group = providers.gradleProperty("maven_group").get()
description = "Teleport back to your last location with /back."

java.toolchain.languageVersion = JavaLanguageVersion.of(25)

repositories {
	maven {
		name = "papermc"
		url = uri("https://repo.papermc.io/repository/maven-public/")
	}

	mavenCentral()
}

dependencies {
	compileOnly(libs.paper.api)
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
	options.encoding = "UTF-8"
	options.compilerArgs.add("-Xlint:all")
}

tasks.runServer {
	minecraftVersion(libs.versions.minecraft.get())
}

tasks.processResources {
	val pluginProperties = mapOf(
		"version" to project.version.toString(),
		"description" to project.description.orEmpty(),
	)
	inputs.properties(pluginProperties)
	filesMatching("plugin.yml") {
		// plugin.yml uses ${project.version} and ${project.description}.
		expand("project" to pluginProperties)
	}
}
