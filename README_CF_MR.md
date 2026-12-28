# Slot Accents

**Slot Accents** draws a colored border on your item slots, based on the item's name or rarity, and marks the slots that received new items.

Client side only.

## Features

- **Slot Borders:** In the hotbar and in every screen with regular item slots
    - The color follows the name of the item, as its tooltip shows it
    - It can also follow only the rarity
- **Border Styles:** A low border or a full one, rounded corners, a soft glow, and drawing it behind or over the item
- **Color Rules:** Give the items you choose their own color, by id, tag, mod, rarity or regex
- **Tierify Tiers:** With Tierify installed, items with a tier use the color of that tier
- **New Item Marks:** Marks what you pick up, craft, take from a container or get with `/give`
    - They get cleared when you hover over the slot, close the screen, or select the item in the hotbar
- **Mark Styles:** Four icons and four corners to choose from

## Config

The config file is `config/slot_accents.json5`. With [YACL](https://modrinth.com/mod/yacl) installed, it can also be changed in-game. Every option is explained in the file and on [GitHub](https://github.com/Stalemated/slot-accents#config).

## Dependencies

- [Fabric API](https://modrinth.com/mod/fabric-api)
- [S-Lib](https://modrinth.com/mod/s-lib) 4.3.0 or newer
- **Optional:** [YACL](https://modrinth.com/mod/yacl) for the in-game config screen
- **Optional:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button

## Versions

| Minecraft     | Fabric |
|---------------|--------|
| 1.20 - 1.20.1 | Yes    |

Source code is on [GitHub](https://github.com/Stalemated/slot-accents).
