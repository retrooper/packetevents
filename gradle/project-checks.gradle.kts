tasks.register<Exec>("commentCheck") {
    group = "verification"
    description = "Fail on commented-out code and banner comments."
    commandLine(
        "python3",
        rootProject.file("scripts/check-comments.py").absolutePath,
        "--all-banners",
        "api/src",
        "netty-common/src",
        "spigot/src",
        "velocity/src",
        "buildSrc/src",
        "build.gradle.kts",
        "settings.gradle.kts",
        "api/build.gradle.kts",
        "spigot/build.gradle.kts",
        "velocity/build.gradle.kts",
        "netty-common/build.gradle.kts",
    )
}

if (tasks.findByName("check") == null) {
    tasks.register("check") {
        group = "verification"
        description = "Runs all checks."
        dependsOn("commentCheck")
    }
} else {
    tasks.matching { it.name == "check" }.configureEach {
        dependsOn("commentCheck")
    }
}
