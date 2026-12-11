package net.petemc.vikingarmorweapons.client;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.petemc.vikingarmorweapons.VikingArmorWeapons;
import net.petemc.vikingarmorweapons.client.renderer.ThrowableAxeRenderer;
import net.petemc.vikingarmorweapons.entity.ThrowableAxeEntity;

/** Client-only entry point, not loaded on dedicated servers. */
@Mod(value = VikingArmorWeapons.MOD_ID, dist = Dist.CLIENT)
public class VikingArmorWeaponsClient {
    // Since Minecraft 26.4 entity renderers live in a client registry, keyed by the ID of the entity type.
    // A plain DeferredRegister on it (NeoForge fires the RegisterEvent for client registries as well);
    // NeoForge's helper class for this was renamed between the 26.4 betas.
    private static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS =
            DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, VikingArmorWeapons.MOD_ID);

    static {
        // same name as the entity type in ModEntities
        EntityRendererProvider<ThrowableAxeEntity> throwableAxe = ThrowableAxeRenderer::new;
        ENTITY_RENDERERS.register("projectile_throwable_axe", () -> throwableAxe);
    }

    public VikingArmorWeaponsClient(IEventBus modEventBus) {
        ENTITY_RENDERERS.register(modEventBus);
    }
}
