# KitAdderX

A modern port of the **KitAdder** plugin (originally for Minecraft 1.12), adapted for **Minecraft 1.20.4** with **EssentialsX** and full **ItemsAdder** support.

## What it does

KitAdderX lets you create kits from your inventory with a simple command. Unlike EssentialsX's built-in `/createkit`, this plugin preserves **all item data**, including custom NBT from plugins like ItemsAdder.

## Why KitAdderX?

EssentialsX's `/createkit` stores items in a plain-text format that strips custom NBT data — ItemsAdder items, custom models, etc. will lose their custom properties when given to players.

KitAdderX solves this by:
- Storing a **full serialized copy** of every item via Bukkit's `ItemStack.serialize()` — preserving all NBT, including ItemsAdder tags
- Intercepting EssentialsX's `KitClaimEvent` to give items directly from this storage
- Writing cooldown timestamps directly to EssentialsX's userdata files for **full cooldown compatibility**
- Reading cooldown messages from EssentialsX's own language files

## Features

- `/createkit <name> [delay]` — Creates a kit from your current inventory
- `/deletekit <name>` — Deletes a kit
- `/addtokit <name>` — Adds the item in your hand to a kit
- `/idadd <name> <material> <amount>` — Adds a material by name to a kit
- `/renamekit <old> <new>` — Renames a kit
- Full ItemsAdder NBT preservation
- EssentialsX cooldown compatible (reads/writes `Essentials/userdata/`)
- French and English language support
- Cooldown message reads from EssentialsX's own `messages.properties`

## Commands

| Command | Permission | Description |
|---------|-----------|-------------|
| `/createkit <name> [delay]` | `ka.create` | Create a kit from your inventory |
| `/deletekit <name>` | `ka.delete` | Delete a kit |
| `/addtokit <name>` | `ka.addto` | Add held item to a kit |
| `/idadd <name> <material> <amount>` | `ka.idadd` | Add a material to a kit |
| `/renamekit <old> <new>` | `ka.rename` | Rename a kit |

## Requirements

- **Paper** 1.20.4 (or compatible Spigot fork)
- **EssentialsX** 2.20.1+
- **ItemsAdder** (optional — for custom item NBT support)

## Installation

1. Download `KitAdderX.jar` from the [Releases](https://github.com/Binair-Dev/KitAdderX/releases) page
2. Drop it in your `plugins/` folder
3. Restart your server

## How it works

When a player uses `/kit <name>`:
1. EssentialsX checks permissions and cooldown (standard flow)
2. EssentialsX fires `KitClaimEvent`
3. KitAdderX cancels the event if it manages the kit
4. KitAdderX loads items from its own storage (`plugins/KitAdder/items.yml`) with full NBT
5. Items are given directly to the player
6. Cooldown timestamp is written to EssentialsX's userdata file

This ensures **EssentialsX's cooldown system works normally** while **ItemsAdder NBT is fully preserved**.

## Configuration

Language can be set in `plugins/KitAdder/config.yml`:
```yaml
lang: fr  # or "en"
```

Cooldown messages are read directly from `plugins/Essentials/messages_<locale>.properties` — edit them in EssentialsX's language files.

## Building from source

```bash
mvn package
```

## License

This project is a port/adaptation of the original KitAdder plugin for modern Minecraft versions.
