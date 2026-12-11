# Woodwalkers Spell Books

A simple mod that integrates [Woodwalkers](https://www.curseforge.com/minecraft/mc-mods/woodwalkers) with
[Iron's Spells 'n Spellbooks](https://www.curseforge.com/minecraft/mc-mods/irons-spells-n-spellbooks).

With this mod, you'll need to use a new evocation spell called *Shapeshifting* to transform
into other creatures. The spell also requires and consumes experience from the player.

> Currently only supports Forge 47.3.33 with Minecraft 1.20.1

## How to use

Use the new spell called **Shapeshifting** while targeting an entity to unlock its shape:

https://github.com/user-attachments/assets/3dbae068-385b-4ca9-858f-a68c3c34368a

You'll need to use the spell on an entity at least once in other to shapeshift.
Unlocking a new shape requires XP, depending on the spell level.

https://github.com/user-attachments/assets/d60c089e-eae6-498e-8876-7070eb988411

After a new shape is unlocked you can use the spell without a targer to shapeshift
to your second shape. Using the spell like this doesn't require XP.

## Spell Levels

The **Shapeshiftig** spell has up to ``6`` levels. Level ``1`` is the simplest and ``6``
is the strongest spell level. Each level has its own requirements and conditions.
For example, by default Shapeshifting level ``1`` only works with friendly mobs.

### Per Level Config

The Shapeshifting spell can be configured per spell level. Go to `config/woodwalkers_spellbooks.toml`
to see. There are sections in the config file for each level. Choose what  you want
to edit manually in the file or install the **Configured** mod to edit in-game using
a GUI.

### Example

Default configuration for the spell at level ``2``.

```toml
["Spell Level 2"]
    xp_cost = 5
    duraration = 45
    mob_tier = "NEUTRAL"
```

- ``xp_cost`` defines how much xp levels the player needs to change shape (not to transform).
- ``duration`` defines (in seconds) how longer the spell lasts.
- ``mob_tier`` can be either `FRIENDLY`, `NEUTRAL`, `MONSTER` or `BOSS`. Defines
  the tier of the mob the spell can work on (and below it). For example, the spell at
  level ``2`` (as configured above) can work on neutral and friendly mobs, but not on
  monster or bosses.

> If you want the spell to work on any type of mob, just set it to ``"BOSS"``.

### Bosses

If there is a mob that you think should be considered a ``BOSS``, make a datapack
(or use kubejs/crafttweaker) and add the mob to the `woodwalker_spellbooks:bosses`
entity_type tag.

For example, create the file at:

```
<my_data_pack>/data/woodwalker_spellbooks/tags/entity_type/bosses.json
```

```json
{
    "values": [
        "custom_mod:custom_boss"
    ]
}
```