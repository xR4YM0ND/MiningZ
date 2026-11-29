package net.miningz.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.miningz.MiningMain;
import net.miningz.util.MiningHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {

    @Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
    private void getBlockBreakingSpeedMixin(BlockState block, CallbackInfoReturnable<Float> info) {
        PlayerEntity playerEntity = (PlayerEntity) (Object) this;
        if (!MiningHelper.hasRequiredItemLevel(playerEntity.getMainHandStack(), block)) {
            info.setReturnValue(info.getReturnValue() * MiningMain.UNDERLEVELED_MINING_SPEED);
        }
    }
}
