package com.github.jodevnull.woodwalkers_spells.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.ArrayList;
import java.util.List;

public class Config
{
    public static final ForgeConfigSpec.Builder Builder = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec mSpec;

    public static final ForgeConfigSpec.BooleanValue isXpCostEnabled;
    public static final ForgeConfigSpec.BooleanValue xpCostInCreative;
    public static final ForgeConfigSpec.BooleanValue endlessSpell;
    public static final ForgeConfigSpec.BooleanValue endlessSpellOnCreative;
    public static final ForgeConfigSpec.BooleanValue canUseSpellsTransformed;

    public static final List<ConfigLevelEntry> perLevelConfig = new ArrayList<>(6);

    static {
        Builder.push("General Config");

        isXpCostEnabled = Builder
            .comment("If the shapeshifting spell needs XP levels to work (default true)")
            .define("Requires XP", true);

        xpCostInCreative = Builder
            .comment("If the shapeshifting spell needs XP levels to work when in creative mode (default false)")
            .define("Requires XP On Creative", false);

        endlessSpell = Builder
            .comment("If set to true, players will stay transformed indefinitely (default false).")
            .define("Infinity Spell", false);

        endlessSpellOnCreative = Builder
            .comment("If set to true, players will stay transformed indefinitely when in creative mode (default true).")
            .define("Infinity Spell On Creative", true);

        canUseSpellsTransformed = Builder
            .comment("If players are allowed to use spell while transformed (default false).")
            .define("Spells while Transformed", false);

        Builder.pop();

        for (int i = 1; i <= 6; i++) {
            Config.Builder.push("Spell Level " + i);
            perLevelConfig.add(new ConfigLevelEntry(i));
            Config.Builder.pop();
        }

        mSpec = Builder.build();
    }

    public static ConfigLevelEntry forLevel(int level) {
        assert level >= 1 && level <= 6;
        return perLevelConfig.get(level - 1);
    }

    private static boolean isFixedList(Object list, int size) {
        return list instanceof List && ((List<?>) list).size() == size &&
            ((List<?>) list).stream().allMatch(item -> item instanceof Integer);
    }
}