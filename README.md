<!--suppress HtmlDeprecatedAttribute -->
<div align="center">
    <h2><i>PacketEvents</i></h2>
    <h3>A streamlined Minecraft Java Edition protocol library (1.21.11+, Java 21+) for Spigot/Paper and Velocity.</h3>
    <a href="https://github.com/danielmillar/packetevents/actions"><img src="https://img.shields.io/github/actions/workflow/status/danielmillar/packetevents/gradle-publish.yml?style=for-the-badge&logo=github"></a>
    <a href="https://discord.danielmillar.dev"><img src="https://img.shields.io/badge/Discord-Join-5562e9?style=for-the-badge&logo=discord&logoColor=white"></a>
    <a href="LICENSE"><img src="https://img.shields.io/badge/License-GPL--3.0-blue?style=for-the-badge&logo=gnu&logoColor=white"></a>
    <a href="https://github.com/danielmillar/packetevents/releases"><img src="https://img.shields.io/github/downloads/danielmillar/packetevents/total.svg?style=for-the-badge&logo=github"></a>
</div>

<h3>Supported Targets</h3>

- **Minecraft:** `1.21.11` – `26.3`
- **Java:** `21+` (Java `25` toolchain for `26.1+` platform builds)
- **Platforms:** Spigot / Paper (`spigot`), Velocity (`velocity`)

<h3>Dependency (JitPack)</h3>

```kotlin
repositories {
    maven("https://jitpack.io")
}

dependencies {
    compileOnly("com.github.danielmillar.packetevents:packetevents-api:<tag>")
    // or packetevents-spigot / packetevents-velocity
}
```

<h3>Building &amp; Checks</h3>

```bash
./gradlew check --continue
./gradlew build
```

Built artifacts are written to `build/libs/`.

<h3>License</h3>

Licensed under the [GNU General Public License v3.0](LICENSE).

This repository is a modified fork of PacketEvents (original copyright © retrooper and contributors), modified to drop legacy Minecraft versions (< 1.21.11) and unused platform modules, target Java 21+, and add versioned protocol/data APIs.
