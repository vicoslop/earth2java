package slexom.earthtojava.entity.base;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Shearable;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;


public class E2JBaseMonoColorSheepEntity extends E2JBaseSheepEntity implements Shearable {

    private static final EntityDataAccessor<Byte> isSheared = SynchedEntityData.defineId(E2JBaseMonoColorSheepEntity.class, EntityDataSerializers.BYTE);
    private final ItemStack wool;

    public E2JBaseMonoColorSheepEntity(EntityType<? extends E2JBaseSheepEntity> type, Level world, ItemStack wool) {
        super(type, world);
        this.wool = wool;
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(isSheared, (byte) 0);
    }

    public boolean isSheared() {
        return (entityData.get(isSheared) & 16) != 0;
    }

    public void setSheared(boolean sheared) {
        byte b0 = entityData.get(isSheared);
        if (sheared) {
            entityData.set(isSheared, (byte) (b0 | 16));
        } else {
            entityData.set(isSheared, (byte) (b0 & -17));
        }
    }

    public boolean readyForShearing() {
        return isAlive() && !isSheared() && !isBaby();
    }

    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (itemStack.is(Items.SHEARS)) {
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
        level.playSound(null, this, SoundEvents.SHEEP_SHEAR, soundSource, 1.0F, 1.0F);
        setSheared(true);
        int i = 1 + random.nextInt(3);
        for (int j = 0; j < i; ++j) {
            ItemEntity itemEntity = spawnAtLocation(level, wool.copyWithCount(1), 1.0F);
            if (itemEntity != null) {
                itemEntity.setDeltaMovement(itemEntity.getDeltaMovement().add((random.nextFloat() - random.nextFloat()) * 0.1F, random.nextFloat() * 0.05F, (random.nextFloat() - random.nextFloat()) * 0.1F));
            }
        }
    }

}
