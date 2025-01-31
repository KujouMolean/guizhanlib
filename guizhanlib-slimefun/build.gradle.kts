dependencies {
    api(project(":guizhanlib-common", configuration = "shadow"))
    api(project(":guizhanlib-localization", configuration = "shadow"))
    api(project(":guizhanlib-minecraft", configuration = "shadow"))
    compileOnly("com.github.slimefun:Slimefun:UNOFFICIAL")
    testImplementation("com.github.slimefun:Slimefun:UNOFFICIAL")
}
