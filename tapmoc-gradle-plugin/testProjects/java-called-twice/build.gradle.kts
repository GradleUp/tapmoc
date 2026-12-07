buildscript {
  dependencies {
    classpath("com.gradleup.tapmoc:tapmoc-gradle-plugin:PLACEHOLDER")
  }
}

plugins {
  id("org.jetbrains.kotlin.jvm").version("2.2.0")
}

pluginManager.apply("com.gradleup.tapmoc")

extensions.getByType(com.gradleup.tapmoc.TapmocExtension::class.java).apply {
  java(17)
  java(8) // last one wins
}

tasks.register("printJdkRelease") {
  val args = tasks.named("compileKotlin", org.jetbrains.kotlin.gradle.tasks.KotlinCompile::class.java)
    .flatMap { it.compilerOptions.freeCompilerArgs }
  doLast {
    println("jdkRelease=" + args.get().filter { it.startsWith("-Xjdk-release") })
  }
}
