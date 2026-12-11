## A Velocity-Plugin Addon for [Nexo](https://nexomc.com/)

This plugin is meant as an addon for my [Nexo](https://nexomc.com/) plugin.
It aims to fix some of the headaches caused by proxy servers that Nexo itself cannot fix, mainly related to ResourcePacks & Glyphs.

### Blocking Duplicate ResourcePacks
It will **block duplicate ResourcePacks** when switching servers across your network.
It also supports blocking obfuscated NexoPacks when the original is identical on two servers.
This means players wont have to unload & load the same ResourcePack when using Nexo on multiple backend servers on your network.

### Removing the ResourcePack on specific servers
Servers that do not use the Nexo pack (lobbies, minigames, ...) can have it removed when a player switches to them.
This is disabled by default and configured per server in `config.yml`:
```yaml
resource-pack:
  remove-on-server-switch:
    enabled: true
    servers:
      - lobby1
      - lobby2
```
Only packs sent by Nexo are removed, any other ResourcePack is left untouched.
Clients older than 1.20.3 cannot have a pack removed, they keep it until they disconnect.
The pack is sent again as usual once the player returns to a Nexo server, and switching between servers that are not listed keeps blocking duplicates as before.

### Support for Glyphs
It also adds **support for using Glyph-Tags** (`<glyph:id>`) in other Velocity-plugins like Velocitab & TAB, letting you use Nexo-Glyphs with ease in your other Velocity plugins.
![Glyph-Tag being used in TAB config on Velocity](https://cdn.modrinth.com/data/cached_images/4d578b9a978b8d985850b23a03b6f91c0acc3065.png)
