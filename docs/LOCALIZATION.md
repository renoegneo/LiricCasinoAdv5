# Localization and customization guide

CasinoLiric currently ships with Russian player-facing text. You can adapt it to another language without changing game logic by editing the generated YAML files in `plugins/CasinoLiric/`.

## Where text lives

| File | Purpose |
|---|---|
| `messages.yml` | Command replies, game results, broadcasts, help text, and fallback message templates |
| `menus/*.yml` | GUI titles, item names, lore, and decorative text |
| `webhooks.yml` | Discord embed titles, descriptions, and footers |
| `prizes.yml` | Display names for slot and scratch-card prizes |
| `plugin.yml` | Bukkit command and permission descriptions |

`config.yml` and `economy.yml` mostly contain configuration identifiers and numeric values rather than player-facing prose.

## Safe translation rules

1. Translate YAML values and comments, but keep YAML keys unchanged. The code looks up keys such as `no-funds`, `title`, and `info-item.name`; renaming one can silently select a fallback or break a feature.
2. Keep command names, subcommands, permission nodes, Minecraft material names, and enum/config identifiers intact. They are API identifiers, not translatable labels.
3. Preserve every placeholder exactly, including its braces and spelling. Examples include `{player}`, `{amount}`, `{tax}`, `{number}`, `{prefix}`, `{target}`, `%opponent%`, and `%amount%`.
4. Preserve YAML syntax. Quote text containing `:`, `#`, braces, or special YAML characters where needed. Make a backup before editing and validate the file by restarting or reloading the plugin.
5. Keep MiniMessage tags valid and balanced. The plugin supports MiniMessage tags such as `<red>`, `<bold>`, and `<#FFD700>`, legacy colors such as `&a`, and hex legacy colors such as `&#RRGGBB`.

Example:

```yaml
blackjack:
  no-funds: "{prefix} <red>You do not have enough money."
```

Translate only the message, not the `blackjack` or `no-funds` keys, and retain `{prefix}`.

## Menus

Each menu file has a stable set of keys consumed by its menu class. Edit the values under `title`, `name`, `lore`, or other existing fields; do not rename fields. Slot numbers, material identifiers, GUI row counts, and item behavior should also remain unchanged unless you intentionally want to customize the layout.

Some legacy configuration keys contain Spanish words (for example, the RPS button keys `piedra-btn`, `papel-btn`, and `tijera-btn`). These are retained for compatibility with existing server configurations. Their displayed names and lore are ordinary values and can be translated freely.

## Adding new translatable text

For new user-facing messages, prefer adding a named value to `messages.yml` or the relevant menu YAML file and read it through the existing configuration helper. Supply a Russian fallback in source code, preserve the documented placeholders, and keep technical identifiers in English. Avoid embedding presentation text in game logic when it can be configured.

If a text must remain hard-coded (for example, a short hologram assembled dynamically), keep its fallback in Russian and update this guide or nearby documentation to identify it. Search source strings, YAML values, and defaults together so missing-config behavior stays localized as well.

## Updating existing server files

The plugin may not overwrite a YAML file that already exists in its data folder. Back up the server's current configuration, then copy the updated project resource files into the data folder or merge the translated values manually. Preserve custom settings and check that all required keys/placeholders remain present.
