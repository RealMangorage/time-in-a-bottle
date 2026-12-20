package org.mangorage.tiab.fabric.core;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import org.mangorage.tiab.common.client.renderer.TimeAcceleratorEntityRenderer;
import org.mangorage.tiab.common.entities.TimeAcceleratorEntity;

import static org.mangorage.tiab.common.CommonConstants.MODID;

public final class ClientRegistration {
    private static <B, T extends B> T register(Registry<B> registry, String id, T value) {
        return Registry.register(registry, Identifier.fromNamespaceAndPath(MODID, id), value);
    }

    public static final EntityRendererProvider<TimeAcceleratorEntity> ACCELERATOR_RENDERER = register(BuiltInClientRegistries.ENTITY_RENDERER, "accelerator", TimeAcceleratorEntityRenderer::new);

    public static void register() {}

    private ClientRegistration() {}
}
