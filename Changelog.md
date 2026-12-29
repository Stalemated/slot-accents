# Changelog

## 1.0.1

- Fixed borders being drawn fully opaque on items with an animated gradient name, or any other name color that includes alpha
- Each slot border is now drawn in one batch, improving performance

## 1.0.0

**Initial release!**
- Colored borders on item slots
- Low or full borders, with optional rounded corners and glow, behind or over the item
- Color rules: give the items you choose their own color, by id, tag, mod, rarity or regex
- Items with a Tierify tier use the color of their tier
- Marks on the slots that received new items, with four icons and four corners to choose from
- Marks go away when you hover over them, close the screen, select them in the hotbar or move the item
- Client side only