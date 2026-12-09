<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/Mk2gxRm/better-durability.png" alt="Better Durability Banner"></p>

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt=""></p>

# Better Durability

[![GitHub License](https://img.shields.io/github/license/darkorg69/better-durability)](https://github.com/Darkorg69/Better-Durability?tab=MIT-1-ov-file)

[![CurseForge](https://img.shields.io/badge/CurseForge-Download-F16436?logo=curseforge)](https://www.curseforge.com/minecraft/mc-mods/better-durability)
[![Modrinth Downloads](https://img.shields.io/modrinth/dt/better-durability?logo=modrinth)](https://modrinth.com/mod/better-durability)

A mod that keeps your tools from breaking.

## 📖 About

Your favourite tool should not vanish at the worst possible moment. Better Durability turns it into a **Broken** item instead: it stays in your inventory, loses its power, and can be repaired later.

Broken items are meant to be useless until repaired — no block breaking, no stripping logs, no making paths, no shields, no special abilities. If you prefer a softer rule, the config can let broken tools break blocks like a bare hand.

**Requires Light Config:**
[![CurseForge](https://img.shields.io/badge/CurseForge-Light%20Config-F16436?logo=curseforge)](https://www.curseforge.com/minecraft/mc-mods/lightconfig)
[![Modrinth](https://img.shields.io/badge/Modrinth-Light%20Config-1BD96A?logo=modrinth)](https://modrinth.com/mod/lightconfig)

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 📘 Features

- **Never lose a tool** — at 1 durability the item becomes **Broken** instead of disappearing.
- **Truly broken** — block breaking and right-click interactions are disabled by default.
- **Repair, don't replace** — repair the item at an anvil or with its repair material to restore normal behavior.
- **Configurable** — optionally let broken tools break blocks at a chosen speed. `0.0` is the default; `1.0` behaves like a bare hand.
- **Damageable items** — tools, weapons, and other gear are covered; use the blacklist for exceptions.
- **Blacklist** — items like Carrot on a Stick keep vanilla durability.
- **Fabric + Forge** — Minecraft 1.20.1, requires Light Config.

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 🧭 How It Works

1. Your item reaches critical durability.
2. It becomes **Broken** and shows a red tooltip.
3. By default, it stays in your inventory but cannot be used.
4. Repair it to restore normal behavior.

Broken tools cannot harvest blocks that require the correct tool. With the default config they cannot break blocks at all.

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## ⚙️ Configuration

Better Durability uses [Light Config](https://github.com/Darkorg69/LightConfig). Settings live in `serverconfig/betterdurability/gameplay-server.toml` and are hot-reloaded while the game is running.

- `defaultItemDestroySpeed` — normal item destroy speed. Default `1.0`.
- `defaultItemBrokenDestroySpeed` — broken item destroy speed. Default `0.0` (cannot break blocks). Set above `0.0` to allow it; `1.0` acts like a bare hand.
- `blacklist` — item IDs that follow vanilla durability. Default: `minecraft:carrot_on_a_stick`, `minecraft:warped_fungus_on_a_stick`.

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 🔌 Compatibility

Better Durability supports **Fabric** and **Forge** on Minecraft **1.20.1**. It requires **Light Config 1.0.1+**.

Works alongside Jade, JEI, and ModMenu.

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 📷 Media

![](https://i.ibb.co/7YgFSf4/better-durability.png)

<p><img style="width: 100%; height: 100%;" src="https://i.ibb.co/q9ZCqmY/line.png" alt="Line"></p>

## 💡 FAQ's

**Q:** Does a broken tool disappear?  
**A:** No. It stays in your inventory as a Broken item until you repair it.

**Q:** Can a broken tool still break blocks?  
**A:** Not by default. Set `defaultItemBrokenDestroySpeed` above `0.0` if you want that; `1.0` behaves like a bare hand.

**Q:** Can I still strip logs or make paths with a broken tool?  
**A:** No. Right-click interactions are blocked while the item is broken.

**Q:** Does it work on Fabric and Forge?  
**A:** Yes, both loaders are supported for Minecraft 1.20.1.

**Q:** Can I include this mod in my modpack?  
**A:** Yes!

**Q:** Experiencing bugs/issues while using the mod?  
**A:** Please submit your bug/issue report [here](https://github.com/darkorg69/better-durability/issues).
