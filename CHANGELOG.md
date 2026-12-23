## [1.2.0] - 2026-12-22
- Updated to Minecraft 26.4 and 26.4.1 (requires NeoForge 26.4.0.31-beta or newer)
- Switched the build to ModDevGradle
### Added
- Slot locking: while items are stored, the hotbar slot and off hand slot they came from are kept empty (item pickups, inventory screens, and the swap hands key) so the items can always be swapped back. Controlled by `slot_locking.lock_main_hand_slot` and `slot_locking.lock_off_hand_slot` in the new server-synced config (`emptyhand-synced.toml`), both enabled by default
- Locked slots are marked with a translucent red X on the hotbar and in inventory screens. Can be turned off with `hud.show_locked_slots` in the client config

## [1.1.0] - 2026-11-29
- Updated to Minecraft 1.21.1 (NeoForge)
### Fixed
- Stored items not showing on the HUD after respawning or changing dimensions

## [1.0.0]
- Updated to Minecraft 1.18.2 by skyjay1 [#3]

## [0.1.2]
### Added
- Config to disable tutorial messages (#2)

## [0.1.1]
### Fixed
- Error with Silent Lib 3.0.6

## [0.1.0]
- First release
