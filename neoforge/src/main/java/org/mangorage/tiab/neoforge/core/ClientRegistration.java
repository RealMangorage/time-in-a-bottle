package org.mangorage.tiab.neoforge.core;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import org.mangorage.tiab.common.CommonConstants;
import org.mangorage.tiab.common.client.renderer.TimeAcceleratorEntityRenderer;
import org.mangorage.tiab.common.entities.TimeAcceleratorEntity;

public final class ClientRegistration {
    public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(CommonConstants.MODID);

    public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<TimeAcceleratorEntity>> ACCELERATOR_RENDERER =
            ENTITY_RENDERERS.registerRenderer(Registration.ACCELERATOR_ENTITY, TimeAcceleratorEntityRenderer::new);

    private ClientRegistration() {}
}
