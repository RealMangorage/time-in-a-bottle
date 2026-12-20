package org.mangorage.tiab.forge.core;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.mangorage.tiab.common.CommonConstants;
import org.mangorage.tiab.common.client.renderer.TimeAcceleratorEntityRenderer;
import org.mangorage.tiab.common.entities.TimeAcceleratorEntity;

public final class ClientRegistration {
    public static final DeferredRegister<EntityRendererProvider<?>> ENTITY_RENDERERS = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, CommonConstants.MODID);

    public static final RegistryObject<EntityRendererProvider<TimeAcceleratorEntity>> ACCELERATOR_RENDERER =
            ENTITY_RENDERERS.register("accelerator", () -> TimeAcceleratorEntityRenderer::new);

    private ClientRegistration() {}
}
