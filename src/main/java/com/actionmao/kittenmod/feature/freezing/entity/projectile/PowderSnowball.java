package com.actionmao.kittenmod.feature.freezing.entity.projectile;

import com.actionmao.kittenmod.registry.ModEntityType;
import com.actionmao.kittenmod.registry.ModItems;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class PowderSnowball extends ThrowableItemProjectile {

    public PowderSnowball(EntityType<? extends PowderSnowball> p_479866_, Level p_479213_) {
        super(p_479866_, p_479213_);
    }

    public PowderSnowball(Level level, LivingEntity owner, ItemStack item) {
        super(ModEntityType.POWDER_SNOWBALL.get(), owner, level, item);
    }

    public PowderSnowball(Level level, double x, double y, double z, ItemStack item) {
        super(ModEntityType.POWDER_SNOWBALL.get(), x, y, z, level, item);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.POWDER_SNOWBALL.get();
    }

    private ParticleOptions getParticle() {
        ItemStack itemstack = this.getItem();
        return (ParticleOptions)(itemstack.isEmpty() ? ParticleTypes.ITEM_SNOWBALL : new ItemParticleOption(ParticleTypes.ITEM, itemstack));
    }

    @Override
    public void handleEntityEvent(byte p_479454_) {
        if (p_479454_ == 3) {
            ParticleOptions particleoptions = this.getParticle();

            for (int i = 0; i < 8; i++) {
                this.level().addParticle(particleoptions, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
            }
        }
    }

    /**
     * Called when the arrow hits an entity
     */
    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity target = result.getEntity();
        int i = target instanceof Blaze ? 3 : 0;
        // target.hurt(this.damageSources().thrown(this, this.getOwner()), i);
        // 1. 只对LivingEntity生效（玩家、生物）
        if (target instanceof LivingEntity livingTarget && !level().isClientSide()) {
            livingTarget.setTicksFrozen(540);
            livingTarget.setIsInPowderSnow(true);
            // 视觉反馈：雪花粒子（不变）
            if (level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(
                        ParticleTypes.SNOWFLAKE,
                        target.getX(), target.getY() + 1, target.getZ(),
                        15, // 粒子数量增加，增强视觉冲击
                        0.8, 0.8, 0.8,
                        0.15
                );
            }

            // 5. 立即触发首次伤害（可选，让效果更直接）
            livingTarget.hurt(livingTarget.damageSources().freeze(), 1.0F);
        }

        // 撞击后销毁投射物（不变）
        this.discard();
    }

    /**
     * Called when this EntityFireball hits a block or entity.
     */
    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }
}
