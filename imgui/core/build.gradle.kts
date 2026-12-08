plugins {
    `java-library`
    `maven-publish`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

base { archivesName.set("imgui_ext") }

dependencies {
    compileOnlyApi(libs.jimgui.core)
    api(libs.libfdx.fdx)
    api(libs.libfdx.application)
    api(libs.libfdx.display)
    api(libs.libfdx.input)
    api(libs.libfdx.graphics)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "imgui_ext"
            from(components["java"])
        }
    }
}
