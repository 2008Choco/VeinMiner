package wtf.choco.veinminer.client.render.layer;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import org.jetbrains.annotations.NotNull;

import wtf.choco.veinminer.client.VeinMinerClient;
import wtf.choco.veinminer.client.network.FabricServerState;

public abstract class VeinMinerHudElement implements HudElement {

    private final VeinMinerClient client;

    public VeinMinerHudElement(VeinMinerClient client) {
        this.client = client;
    }

    @Override
    public final void extractRenderState(@NotNull GuiGraphicsExtractor graphics) {
        if (shouldRender()) {
            this.render(client.getServerState(), graphics);
        }
    }

    public abstract void render(@NotNull FabricServerState state, @NotNull GuiGraphicsExtractor graphics);

    private boolean shouldRender() {
        if (!client.hasServerState()) {
            return false;
        }

        FabricServerState state = client.getServerState();
        return state.isEnabledOnServer() && shouldRender(state);
    }

    public abstract boolean shouldRender(@NotNull FabricServerState state);

}
