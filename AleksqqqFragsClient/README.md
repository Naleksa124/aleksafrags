# AleksqqqFrags Client

A minimal Fabric client mod:

- One module: **Watermark** — draws "AleksqqqFrags v1.0" with a small icon in the top-left corner.
- A **ClickGUI menu** opened with the **`;` (semicolon)** key, listing every module as a toggle button.
- Placeholder textures for the watermark icon and the menu panel, under
  `src/main/resources/assets/aleksqqqfrags/textures/gui/` — swap these PNGs for your own art any time,
  same file names, same folder.

## Requirements

- Java 21 (JDK)
- Fabric Loader + Fabric API for **Minecraft 1.21.1**

## Building

```bash
./gradlew build
```

The compiled jar will be in `build/libs/aleksqqqfrags-client-1.0.0.jar`. Drop it (and Fabric API's jar)
into your `.minecraft/mods` folder.

If you don't have a Gradle wrapper yet, run `gradle wrapper` once inside this folder (with Gradle
installed) to generate `gradlew` / `gradlew.bat`.

## Project layout

```
src/main/java/com/aleksqqq/fragsclient/
├── FragsClient.java                 # common entrypoint
└── client/
    ├── FragsClientClient.java       # keybind + HUD registration
    ├── gui/ClickGuiScreen.java      # the menu (";" to open)
    └── module/
        ├── Module.java              # base class for modules
        ├── ModuleManager.java       # module registry — add new modules here
        └── impl/WatermarkModule.java
```

## Adding another module later

1. Create a class in `module/impl` extending `Module`.
2. Give it a `render(DrawContext)` (or whatever logic it needs) and hook that into
   `FragsClientClient` the same way `WatermarkModule` is hooked into `HudRenderCallback`.
3. Add `new YourModule()` to the list in `ModuleManager`. It'll automatically appear as a toggle
   button in the ClickGUI.

## A note on versions

I built this against **Fabric API for Minecraft 1.21.1** (`gradle.properties` has the exact
versions). Minecraft's rendering API (`DrawContext`, `HudRenderCallback`) changes its method
signatures fairly often between minor versions, so:

- I couldn't compile-test this in this environment (no network access to download Minecraft/Fabric
  via Gradle), so treat it as a solid, carefully-written starting point rather than a guaranteed
  clean build.
- If you're actually on a different Minecraft version than 1.21.1, the two most likely compile
  errors are around `DrawContext#drawTexture` and `HudRenderCallback`'s callback signature — both
  are one-line fixes once you see the compiler error, and the Fabric wiki / Linkie
  (linkie.shedaniel.dev) will show you the exact signature for your version.
- Double-check the versions in `gradle.properties` against https://fabricmc.net/develop before
  building, in case newer builds have come out since.
