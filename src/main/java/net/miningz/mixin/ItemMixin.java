package net.miningz.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.miningz.util.MiningHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {

    @Inject(method = "isCorrectForDrops", at = @At("HEAD"), cancellable = true)
    private void isCorrectForDropsMixin(ItemStack stack, BlockState state, CallbackInfoReturnable<Boolean> info) {
        if (MiningHelper.hasRequirement(state)) {
            if (MiningHelper.hasRequiredItemLevel(stack, state)) {
                info.setReturnValue(true);
            } else {
                info.setReturnValue(false);
            }
        }
    }

    // not sure about this yet
//    @Inject(method = "getMiningSpeed", at = @At("HEAD"))
//    private void getMiningSpeedMixin(ItemStack stack, BlockState state, CallbackInfoReturnable<Float> info) {
//    }
}
