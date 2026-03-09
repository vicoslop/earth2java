package slexom.earthtojava.entity.passive;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Shearable;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.Level;
import slexom.earthtojava.entity.base.E2JBaseCowEntity;
public abstract class FlowerPlacingCowEntity extends E2JBaseCowEntity implements Shearable {

    public FlowerPlacingCowEntity(EntityType<? extends FlowerPlacingCowEntity> type, Level world) {
        super(type, world);
    }


    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (itemStack.getItem() instanceof ShearsItem) {
            if (level() instanceof ServerLevel serverLevel && readyForShearing()) {
                shear(serverLevel, SoundSource.PLAYERS, itemStack);
                itemStack.hurtAndBreak(1, player, hand.asEquipmentSlot());
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.CONSUME;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void shear(ServerLevel level, SoundSource soundSource, ItemStack tool) {
        level.playSound(null, this, SoundEvents.MOOSHROOM_SHEAR, soundSource, 1.0F, 1.0F);

        Cow cowEntity = EntityType.COW.create(level, EntitySpawnReason.CONVERSION);
        if (cowEntity == null) return;

        level.sendParticles(ParticleTypes.EXPLOSION, getX(), getY(0.5D), getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        discard();
        cowEntity.snapTo(getX(), getY(), getZ(), getYRot(), getXRot());
        cowEntity.setHealth(getHealth());
        cowEntity.yBodyRot = yBodyRot;
        if (hasCustomName()) {
            cowEntity.setCustomName(getCustomName());
            cowEntity.setCustomNameVisible(isCustomNameVisible());
        }
        if (isPersistenceRequired()) {
            cowEntity.setPersistenceRequired();
        }
        cowEntity.setInvulnerable(isInvulnerable());
        level.addFreshEntity(cowEntity);

        dropCustomItems();
    }

    public abstract void dropCustomItems();

    @Override
    public boolean readyForShearing() {
        return isAlive() && !isBaby();
    }
}
