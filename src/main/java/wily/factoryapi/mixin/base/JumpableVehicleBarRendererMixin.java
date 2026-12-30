//? if >=1.21.6 {
package wily.factoryapi.mixin.base;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.Mixin;
import wily.factoryapi.base.client.UIAccessor;
import wily.factoryapi.util.FactoryGuiElement;
import wily.factoryapi.util.FactoryScreenUtil;

@Mixin(net.minecraft.client.gui.contextualbar./*? if <26.2 {*//*JumpableVehicleBarRenderer*//*?} else {*/JumpableVehicleBar/*?}*/.class)
public class JumpableVehicleBarRendererMixin {
    @WrapMethod(method = /*? if <26.1 {*//*"renderBackground"*//*?} else {*/"extractBackground"/*?}*/)
    private void extractBackground(net.minecraft.client.gui.GuiGraphicsExtractor graphics/*? if <26.2 {*//*, net.minecraft.client.DeltaTracker deltaTracker*//*?}*/, Operation<Void> original) {
        UIAccessor accessor = FactoryScreenUtil.getGuiAccessor();
        FactoryGuiElement guiElement = FactoryGuiElement.JUMP_METER;
        if (!guiElement.isVisible(accessor)) return;
        guiElement.prepareRender(graphics, accessor);
        original.call(graphics/*? if <26.2 {*//*, deltaTracker*//*?}*/);
        guiElement.finalizeRender(graphics, accessor);
    }
}
//?}
