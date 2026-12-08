# fdx-imgui

Renderer, input bridge, texture registry, and viewport integration for jImGui applications using libFDX. The adapter depends on [libFDX](https://github.com/libfdx/libfdx) and [jImGui](https://github.com/xpenatan/jImGui). The [version catalog](gradle/libs.versions.toml) records the compatible versions. Select the matching jImGui runtime for each application platform.

## Use a snapshot

A successful [Snapshot workflow](https://github.com/libfdx/fdx-imgui/actions/workflows/snapshot.yml) publishes `io.github.libfdx:imgui_ext:<commit>-SNAPSHOT` on Sonatype. Replace `<commit>` with the first seven characters of the fdx-imgui commit from that run.

```kotlin
repositories {
    mavenCentral()
    maven("https://central.sonatype.com/repository/maven-snapshots/")
}

dependencies {
    implementation("com.github.xpenatan.jImGui:imgui-core:<binding-version>")
    implementation("io.github.libfdx:imgui_ext:<commit>-SNAPSHOT")
}
```
