package org.mangorage.tiab.neoforge;

import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import org.apache.commons.lang3.tuple.Pair;
import org.mangorage.tiab.common.TiabMod;
import org.mangorage.tiab.common.api.ICommonTimeInABottleAPI;
import org.mangorage.tiab.common.api.ITiabConfig;
import org.mangorage.tiab.common.api.ITiabRegistration;
import org.mangorage.tiab.common.api.LoaderSide;
import org.mangorage.tiab.neoforge.core.ClientRegistration;
import org.mangorage.tiab.neoforge.core.Registration;

import static org.mangorage.tiab.common.CommonConstants.MODID;

@Mod(MODID)
public final class NeoForgeTiabMod extends TiabMod {
    private final ITiabRegistration registration = new Registration.NeoForgeRegistration() {};
    private final ITiabConfig config;

    public NeoForgeTiabMod(IEventBus bus, ModContainer modContainer) {
        super(LoaderSide.NEOFORGE);

        Registration.register(bus);

        NeoForge.EVENT_BUS.addListener(this::onRegisterCommands);
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(this::onTooltipEvent);

        Pair<NeoForgeTiabConfig, ModConfigSpec> cfg = new ModConfigSpec.Builder()
                .configure(NeoForgeTiabConfig::new);

        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.SYNCED, cfg.getRight());
        this.config = cfg.getKey();

        if (FMLEnvironment.getDist().isClient()) {
            ClientRegistration.ENTITY_RENDERERS.register(bus);
        }
    }

    public void onRegisterCommands(RegisterCommandsEvent event) {
        registerCommand(event.getDispatcher());
    }

    public void onPlayerTick(PlayerTickEvent.Post event) {
        tickPlayer(event.getEntity());
    }

    public void onTooltipEvent(ItemTooltipEvent event) {
        event.getItemStack().addToTooltip(
                ICommonTimeInABottleAPI.COMMON_API.get().getRegistration().getStoredTime(),
                event.getContext(),
                TooltipDisplay.DEFAULT,
                c -> event.getToolTip().add(c),
                event.getFlags()
        );
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public ITiabRegistration getRegistration() {
        return registration;
    }

    @Override
    public ITiabConfig getConfig() {
        return config;
    }
}
