# String Duper Return

Brings back the classic Minecraft string duplication bug (MC-59471 / MC-129055) on **Minecraft 26.3**.
在 **Minecraft 26.3** 上让经典的刷线机 bug（MC-59471 / MC-129055）回归。

## 用法 / Usage

- Install this mod on the server (client does not need it). In singleplayer, just drop it into `mods/`.
- Build a classic tripwire string farm: two tripwire hooks with string between them, plus the usual trapdoors/water/shears setup.
- The traditional rules still apply: the setup is **directional** and the string must be cut with **shears**.

- 服务端安装即可生效，客户端无需安装；单人游戏直接放进 `mods/`。
- 搭建经典刷线机结构：两个绊线钩 + 中间的线，配合活板门/水流/剪刀。
- 原版 bug 的**方向性**和**必须用剪刀拆线**的限制依然存在。

## 原理 / How it works

Mojang fixed the bug in 24w33a by adding a guard in `TripWireHookBlock.calculateState`: after a tripwire is disarmed with shears, the hook no longer writes the cached `attached` state back onto the line.

This mod uses a Mixin (`@WrapOperation`, ordinal 3) to force that specific `BlockState.is(...)` check to return `true`, undoing the guard. No new blocks, items, recipes, network packets, or world scanning. Server-side logic only.

Mojang 在 24w33a 中于 `TripWireHookBlock.calculateState` 加了一道判断：线被剪刀解除武装后，钩子不再把缓存的 `attached` 状态写回线上。
本模组用 Mixin（`@WrapOperation`，ordinal 3）强制该处 `BlockState.is(...)` 判断返回 `true`，从而撤销这道修复。不新增方块/物品/配方/网络包，不进行世界扫描，纯服务端逻辑。

## Compatibility / 兼容性

- Minecraft **26.3**
- Fabric Loader **>= 0.20.1**
- Java **25**

## Build / 构建

```bash
./gradlew build
```

Credits: mechanism researched from Mojira MC-59471 / MC-129055 and the public implementation `ticua07/stringduperfix` (AGPL-3.0). This is an independent implementation.
