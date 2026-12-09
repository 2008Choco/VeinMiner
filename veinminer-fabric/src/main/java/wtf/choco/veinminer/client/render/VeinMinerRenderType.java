package wtf.choco.veinminer.client.render;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;

import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.LineRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class VeinMinerRenderType {

    public static final RenderPipelines.LinesParameters PIPELINE_LINES_TRANSLUCENT_LESS_THAN_DEPTH = new RenderPipelines.LinesParameters(
            new LineRenderPipelineVariant(
                "veinminer_companion_translucent_less_than_depth",
                    new ColorTargetState(BlendFunction.TRANSLUCENT),
                    new DepthStencilState(CompareOp.LESS_THAN, true),
                    false
            ),
            null
    );

    public static final RenderType LINES_TRANSLUCENT_LESS_THAN_DEPTH = RenderType.create("veinminer_companion_lines_translucent_less_than_depth", RenderSetup.nonOitBuilder(RenderPipelines.lines(PIPELINE_LINES_TRANSLUCENT_LESS_THAN_DEPTH))
            .setLayeringTransform(LayeringTransform.NO_LAYERING)
            .createRenderSetup()
    );

}
