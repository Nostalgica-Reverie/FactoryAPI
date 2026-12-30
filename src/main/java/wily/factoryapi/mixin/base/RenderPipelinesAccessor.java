//? if >=1.21.5 {
package wily.factoryapi.mixin.base;

//? if 26.3 {
/*import com.mojang.renderpearl.api.pipeline.RenderPipeline;
*///?} else {
import com.mojang.blaze3d.pipeline.RenderPipeline;
//?}
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor {
    //? if <26.4 {
    /*@Invoker("register")
    static RenderPipeline register(RenderPipeline renderPipeline) {
        return renderPipeline;
    }
    *///?}
}
//?}
