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

The config file is `config/slot_accents.json5`. With [YACL](https://github.com/isXander/YetAnotherConfigLib) installed, it can also be changed in-game.

Inside `"borders"`:

| Key              | Default  | Meaning                                                                                  |
|------------------|----------|------------------------------------------------------------------------------------------|
| `enabled`        | `true`   | Draws the borders                                                                        |
| `hotbar`         | `true`   | Also draws them in the hotbar and on the offhand slot next to it                         |
| `colorSource`    | `"NAME"` | `"NAME"` uses the first color of the item's name, `"RARITY"` only its rarity             |
| `tierColor`      | `true`   | Uses the tier color on items with a Tierify tier, except on renamed and dyed ones        |
| `showForCommon`  | `false`  | Draws a white border on items with a white name or no color                              |
| `shape`          | `"LOW"`  | `"LOW"` fades out toward the top, `"FULL"` has four solid lines                          |
| `roundedCorners` | `false`  | Leaves out the corner pixels                                                             |
| `glow`           | `true`   | Adds a soft glow inside the border                                                       |
| `overItem`       | `false`  | Draws the border over the item. The count and the durability bar stay on top             |
| `colorRules`     | empty    | Colors for the items you choose, see [Color rules](#color-rules)                         |

Inside `"newItemMarks"`:

| Key             | Default      | Meaning                                                             |
|-----------------|--------------|---------------------------------------------------------------------|
| `enabled`       | `true`       | Marks the slots that received new items                             |
| `icon`          | `"GEM"`      | `"DOT"`, `"GEM"`, `"EXCLAMATION"` or `"STAR"`                       |
| `hotbar`        | `true`       | Also draws the marks in the hotbar                                  |
| `corner`        | `"TOP_LEFT"` | `"TOP_LEFT"`, `"TOP_RIGHT"`, `"BOTTOM_LEFT"` or `"BOTTOM_RIGHT"`    |
| `clearOnHover`  | `true`       | Removes a mark when the mouse is over its slot                      |
| `clearOnClose`  | `true`       | Removes every mark when you close the inventory or a container      |
| `clearOnSelect` | `true`       | Removes a mark when you select its slot in the hotbar               |

### Color rules

Each rule has a name, a list of targets and a color. They come before any other color, and if an item matches several rules, the first one in the file wins.

```json5
{
    "borders": {
        "colorRules": [
            {
                "name": "Favorites",
                "targets": ["minecraft:elytra", "minecraft:totem_of_undying"],
                "color": "#E8664F"
            },
            {
                "name": "Swords",
                "targets": ["#minecraft:swords", "regex:.*_greatsword"],
                "color": "gold"
            }
        ]
    }
}
```

A target can be an item id, a `#tag`, `namespace:*` for a whole mod, `rarity:epic`, or `regex:` and a pattern. Put `!` in front of any of them to reverse it.

### Mark icons

A resource pack can replace the icons in `assets/slot_accents/textures/gui/new_item/`: `dot.png`, `gem.png`, `exclamation.png` and `star.png`. Each one is 7x7 pixels and sits against the corner of the slot, so leave a 1 pixel margin.

## Dependencies

- [Fabric API](https://github.com/FabricMC/fabric)
- [S-Lib](https://github.com/Stalemated/s-lib) 4.3.0 or newer
- **Optional:** [YACL](https://github.com/isXander/YetAnotherConfigLib) for the in-game config screen
- **Optional:** [Mod Menu](https://github.com/TerraformersMC/ModMenu) for the config button

## Versions

| Minecraft     | Fabric |
|---------------|--------|
| 1.20 - 1.20.1 | Yes    |

## Building

Building needs JDK 25. S-Lib comes from Modrinth's Maven. To build against a development version of S-Lib in your mavenLocal, set `slibLocal=true` in `gradle.properties`.

Build and test:

```bash
./gradlew build
```

Run the game with the mod:

```bash
./gradlew :1.20.1-fabric:runClient
```

It also loads Tierify, Trinkets, EMI, ImmediatelyFast and Inventory Sorter, to test the mod next to them. Turn one off with its `dev.<mod>` flag in `stonecutter.properties.toml`.

## License

[MIT](LICENSE)
