package net.miningz.mixin.client;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

@Mixin(ExperienceDroppingBlock.class)
public abstract class ExperienceDroppingBlockMixin extends Block {

    public ExperienceDroppingBlockMixin(Settings settings) {
        super(settings);
    }

//    @Override
//    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
//        if (!player.getWorld().isClient()) {
//            System.out.println("ON BREAK: " + player.getWorld());
//        }
//        return super.onBreak(world, pos, state, player);
//    }
//
//    @Override
//    public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
//        super.afterBreak(world, player, pos, state, blockEntity, tool);
//    }
//
//    @Override
//    protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) {
//        if (!player.getWorld().isClient()) {
//            AreaEffectCloudEntity areaEffectCloudEntity = new AreaEffectCloudEntity(world, pos.getX(), pos.getY() + 1, pos.getZ());
////            if (this.getOwner() instanceof LivingEntity livingEntity) {
////                areaEffectCloudEntity.setOwner(livingEntity);
////            }
//
//            areaEffectCloudEntity.setRadius(3.0F);
//            areaEffectCloudEntity.setRadiusOnUse(-0.5F);
//            areaEffectCloudEntity.setWaitTime(10);
//            areaEffectCloudEntity.setRadiusGrowth(-areaEffectCloudEntity.getRadius() / areaEffectCloudEntity.getDuration());
////            areaEffectCloudEntity.setPotionContents(potion);
//            world.spawnEntity(areaEffectCloudEntity);
//            System.out.println("START: " + world);
//
//        }
//        super.onBlockBreakStart(state, world, pos, player);
//    }
//
//    @Override
//    protected float calcBlockBreakingDelta(BlockState state, PlayerEntity player, BlockView world, BlockPos pos) {
//        if (!player.getWorld().isClient()) {
//            List<Entity> entities = player.getWorld().getOtherEntities(player,new Box(pos).offset(0,1,0));
//            if(!entities.isEmpty()){
//
//                System.out.println("FOUND: "+entities);
//            }
////            System.out.println("CALCULATE: " + player.getWorld());
//        }
//        return super.calcBlockBreakingDelta(state, player, world, pos);
//    }
//
//    @Override
//    public void onDestroyedByExplosion(World world, BlockPos pos, Explosion explosion) {
//        if (!world.isClient()) {
//            System.out.println("DESTROYED BY EXPLOSION");
//
//        }
//        super.onDestroyedByExplosion(world, pos, explosion);
//    }
}
