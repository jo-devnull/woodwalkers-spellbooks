package com.github.jodevnull.woodwalkers_spells;

import com.github.jodevnull.woodwalkers_spells.config.Config;
import com.github.jodevnull.woodwalkers_spells.core.Shapeshifting;
import com.mojang.logging.LogUtils;
import io.redspace.ironsspellbooks.api.events.SpellPreCastEvent;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import tocraft.walkers.api.PlayerShape;

@Mod(WoodwalkersSpellBooks.MODID)
public class WoodwalkersSpellBooks {

    public static final String MODID = "woodwalkers_spellbooks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final TagKey<EntityType<?>> BOSSES = TagKey.create(Registries.ENTITY_TYPE,
        ResourceLocation.fromNamespaceAndPath(MODID, "bosses")
    );

    public WoodwalkersSpellBooks(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, Config.mSpec, "woodwalkers-spellbooks.toml");

        IEventBus modEventBus = context.getModEventBus();

        SpellRegistry.register(modEventBus);
        EffectRegistry.register(modEventBus);
    }

    public static void playsound(ServerPlayer player, SoundEvent sound, SoundSource source) {
        player.serverLevel().playSound(null, player.blockPosition(), sound, source);
    }

    @Mod.EventBusSubscriber
    public static class ModEventHandler
    {
        @SubscribeEvent
        public static void onSpellPreCast(SpellPreCastEvent event) {
            if (event.getEntity() instanceof ServerPlayer player) {
                if (!Config.canUseSpellsTransformed.get() && Shapeshifting.isTransformed(player))
                    event.setCanceled(true);
            }
        }

        @SubscribeEvent
        public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
            if (event.side.isServer() && event.phase == TickEvent.Phase.START) {
                if (event.player instanceof ServerPlayer player) {
                    if (player.tickCount % 20 != 0 || player.isCreative() || Shapeshifting.infinitySpell(player))
                        return;

                    final var shapeshiftEffect = EffectRegistry.SHAPESHIFTER_EFFECT.get();
                    final var secondShape = PlayerShape.getCurrentShape(player);

                    if (!player.hasEffect(shapeshiftEffect) && secondShape != null) {
                        Shapeshifting.doShapeshift(player, 1);
                    }

                    else if (player.hasEffect(shapeshiftEffect) && secondShape == null) {
                        player.removeEffect(shapeshiftEffect);
                    }
                }
            }
        }
    }
}
