package com.github.jodevnull.woodwalkers_spells.config;

import com.github.jodevnull.woodwalkers_spells.WoodwalkersSpellBooks;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.monster.Monster;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;

public final class ConfigLevelEntry
{
    private static final int[] DURATION = { 30, 45, 75, 90, 120, 240 };

    private static final MobTargetTier[] MOBTIERS = {
        MobTargetTier.FRIENDLY,
        MobTargetTier.NEUTRAL,
        MobTargetTier.NEUTRAL,
        MobTargetTier.MONSTER,
        MobTargetTier.MONSTER,
        MobTargetTier.BOSS
    };

    private final ModConfigSpec.IntValue xpCost;
    private final ModConfigSpec.IntValue duration;
    private final ModConfigSpec.EnumValue<MobTargetTier> mobtier;

    public ConfigLevelEntry(int level) {
        assert level >= 1 && level <= 6;

        Config.Builder.comment(" Define the amount of xp levels required to unlock a shape at this level.");
        this.xpCost = Config.Builder.defineInRange("xp_cost", 7 - level, 0, 999);

        Config.Builder.comment(" Define the duration (in seconds) of the spell at this level.");
        this.duration = Config.Builder.defineInRange("duraration", DURATION[level-1], 0, 999);

        Config.Builder.comment(" Define the tier of mob players will be able to shapeshift at this level.");
        this.mobtier = Config.Builder.defineEnum("mob_tier", MOBTIERS[level-1]);
    }

    public int getXpCost() {
        return xpCost.get();
    }

    public int getDuration() {
        return duration.get();
    }

    public MobTargetTier getMobTier() {
        return mobtier.get();
    }

    public enum MobTargetTier
    {
        FRIENDLY,
        NEUTRAL,
        MONSTER,
        BOSS;

        public static MobTargetTier from(LivingEntity entity) {
            if (entity.getType().is(WoodwalkersSpellBooks.BOSSES)) {
                return BOSS;
            }

            else if (entity instanceof Monster) {
                return MONSTER;
            }

            else if (entity instanceof NeutralMob) {
                return NEUTRAL;
            }

            else return FRIENDLY;
        }

        public boolean test(LivingEntity target) {
            return MobTargetTier.from(target).ordinal() <= this.ordinal();
        }

        public String getTranslatable() {
            return switch (this) {
                case FRIENDLY -> Component.translatable("ui.woodwalkers_spellbooks.mob_tier.friendly").getString();
                case NEUTRAL -> Component.translatable("ui.woodwalkers_spellbooks.mob_tier.neutral").getString();
                case MONSTER -> Component.translatable("ui.woodwalkers_spellbooks.mob_tier.monsters").getString();
                case BOSS -> Component.translatable("ui.woodwalkers_spellbooks.mob_tier.bosses").getString();
            };
        }
    }
}
