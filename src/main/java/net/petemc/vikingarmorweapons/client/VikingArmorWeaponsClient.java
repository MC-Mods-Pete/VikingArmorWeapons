package net.petemc.vikingarmorweapons.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.petemc.vikingarmorweapons.client.model.VikingArmorModel;
import net.petemc.vikingarmorweapons.client.renderer.ThrowableAxeRenderer;
import net.petemc.vikingarmorweapons.client.renderer.VikingArmorRenderer;
import net.petemc.vikingarmorweapons.entity.ModEntities;
import net.petemc.vikingarmorweapons.items.ModItems;

/**
 * Client entrypoint (replaces the Forge client event subscribers ModModels and ModEvents).
 * The flat inventory icons of battle axe, hammer and broken throwing axe no longer need code: since 1.21.4 the item
 * model definitions (assets/vikingarmorweapons/items/*.json) pick the "_gui" model for the GUI display context.
 */
public class VikingArmorWeaponsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(VikingArmorModel.LAYER_LOCATION, VikingArmorModel::createBodyLayer);
        registerRenderer(ModEntities.THROWABLE_AXE, ThrowableAxeRenderer::new);
        ArmorRenderer.register(VikingArmorRenderer::new,
                ModItems.VIKING_HELMET, ModItems.VIKING_CHESTPLATE, ModItems.VIKING_LEGGINGS, ModItems.VIKING_BOOTS);
    }

    /**
     * Since Minecraft 26.4 entity renderers live in a client registry, key = ID of the entity type
     * (Fabric keeps it open until the client mods are initialized).
     */
    private static <T extends Entity> void registerRenderer(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), provider);
    }
}
