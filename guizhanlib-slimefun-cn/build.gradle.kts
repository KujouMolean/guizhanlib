java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

dependencies {
    api(project(":guizhanlib-common", configuration = "shadow"))
    api(project(":guizhanlib-localization", configuration = "shadow"))
    api(project(":guizhanlib-minecraft", configuration = "shadow"))
    compileOnly("com.github.slimefun:Slimefun:UNOFFICIAL")
    compileOnly("com.molean:FoliaAdapter:1.1-SNAPSHOT")
}
