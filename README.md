# Empty Hand

A small Minecraft mod that adds a keybinding to free up both of your hands with a single key press, even when your inventory is full.

Press the key and whatever you are holding in your main hand and off hand is tucked away into two hidden storage slots. Press it again to get your items back.

## Features

- **One key, both hands.** Press <kbd>`</kbd> (grave/backtick, by default) to move the items in your main hand and off hand into storage. Press it again to swap them back.
- **Works with a full inventory.** Stored items don't need free inventory slots.
- **HUD display.** Stored items are shown on screen next to the hotbar, so you always know what you have put away. The position can be changed in the config.
- **Persistent.** Stored items are saved with your player, so they stay through logging out, restarting, respawning and changing dimensions.
- **Fair on death.** When you die, stored items drop just like the rest of your inventory, unless the `keepInventory` game rule is on.
- **Tutorial.** A couple of short chat messages explain the key the first time you play in a world. They can be turned off in the config.

## Usage

1. Hold anything in your main hand and/or off hand.
2. Press the **Empty Hand** key (<kbd>`</kbd> by default). Both hands are now empty.
3. Press the key again to swap the stored items back into your hands.

While items are stored, the slots they came from stay empty: picked-up items go elsewhere in your inventory, and you can't place anything there from an inventory screen or with the swap hands key. Locked slots are marked with a red X. Slot locking can be turned off in the server config (see below).

The key works as a swap: if you're holding something when you press it (for example after switching to another hotbar slot), that item goes into storage and you get back what was stored.

You can rebind the key under **Options → Controls → Key Binds**, in the **Inventory** category.

## Configuration

Client settings are in `config/emptyhand-client.toml`:

| Setting | Default | Description |
| --- | --- | --- |
| `hud.anchor` | `BOTTOM_MIDDLE` | Screen position the HUD is placed relative to. One of `TOP_LEFT`, `TOP_MIDDLE`, `TOP_RIGHT`, `LEFT_MIDDLE`, `MIDDLE`, `RIGHT_MIDDLE`, `BOTTOM_LEFT`, `BOTTOM_MIDDLE`, `BOTTOM_RIGHT`. |
| `hud.offset_x` | `124` | Horizontal offset from the anchor, in GUI pixels. |
| `hud.offset_y` | `-19` | Vertical offset from the anchor, in GUI pixels. |
| `hud.show_locked_slots` | `true` | Mark locked slots with a red X on the hotbar and in inventory screens. |
| `tutorial.show_tutorial` | `true` | Show the tutorial messages in chat until the tutorial is completed. |

Gameplay settings are in `config/emptyhand-synced.toml`. They are set by the server and sent to players when they join:

| Setting | Default | Description |
| --- | --- | --- |
| `slot_locking.lock_main_hand_slot` | `true` | While a main hand item is stored, keep the hotbar slot it came from empty. |
| `slot_locking.lock_off_hand_slot` | `true` | While an off hand item is stored, keep the off hand slot empty. |

## Requirements

- Minecraft **26.4**
- [NeoForge](https://neoforged.net/) **26.4.0.31-beta** or newer

The mod must be installed on **both the client and the server**.

Older versions of the mod (NeoForge for 1.21.1, Forge for 1.18.2 and earlier) are on the version branches of this repository and on CurseForge.

## Building from source

Gradle itself needs JDK 17 or newer to run; the mod is compiled with JDK 25 (Gradle will download one if it can't find it).

```sh
./gradlew build
```

The mod jar is written to `build/libs/`. To launch a development client, use `./gradlew runClient`.

## Links and Downloads

- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/empty-hand) (downloads and more information)
- [Modrinth](https://modrinth.com/mod/emptyhand) (pending moderator review as of 2026/11/29)
- [GitHub repository](https://github.com/SilentChaos512/Empty-Hand) (source code)
- [Issue Tracker on GitHub](https://github.com/SilentChaos512/Empty-Hand/issues) (bug reports and feature requests)
- [Discord Server](https://discord.gg/Adyk9zHnUn) (easiest way to get quick questions answered)

### Note on Downloads

**I only upload builds to CurseForge and Modrinth.**
If you downloaded the mod from somewhere other than CurseForge/Modrinth (or as part of a modpack in some cases),
I cannot make any guarantees about the file or its contents, as it was uploaded without my permission.

## License

Empty Hand is released under the [MIT License](LICENSE).
