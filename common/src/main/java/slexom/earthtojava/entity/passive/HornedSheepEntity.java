package slexom.earthtojava.entity.passive;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.Shearable;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.EatBlockGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;
import slexom.earthtojava.entity.ai.goal.HornedSheepActiveTargetGoal;
import slexom.earthtojava.entity.ai.goal.HornedSheepMeleeAttackGoal;
import slexom.earthtojava.entity.ai.goal.HornedSheepRevengeGoal;
import slexom.earthtojava.entity.base.E2JBaseSheepEntity;
import slexom.earthtojava.utils.Utils;


public class HornedSheepEntity extends E2JBaseSheepEntity implements NeutralMob, Shearable {

    private static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(HornedSheepEntity.class, EntityDataSerializers.BYTE);
    private static final UniformInt ANGER_TIME_RANGE = TimeUtil.rangeOfSeconds(20, 39);
    private long persistentAngerEndTime = NeutralMob.NO_ANGER_END_TIME;
    private @Nullable EntityReference<LivingEntity> persistentAngerTarget;
    private EatBlockGoal eatGrassGoal;

    public HornedSheepEntity(EntityType<? extends HornedSheepEntity> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createHornedSheepAttributes() {
        return Animal.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 8.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_FLAGS_ID, (byte) 0);
    }

    protected void registerGoals() {
        eatGrassGoal = new EatBlockGoal(this);
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new BreedGoal(this, 1.0D));
        goalSelector.addGoal(3, new TemptGoal(this, 1.1D, Ingredient.of(Items.WHEAT), false));
        goalSelector.addGoal(4, new FollowParentGoal(this, 1.25D));
        goalSelector.addGoal(4, eatGrassGoal);
        goalSelector.addGoal(5, new HornedSheepMeleeAttackGoal(this, 1.4D, true));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, (new HornedSheepRevengeGoal(this)).setAlertOthers());
        targetSelector.addGoal(2, new HornedSheepActiveTargetGoal(this));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        addPersistentAngerSaveData(output);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        readPersistentAngerSaveData(level(), input);
    }

    @Override
    public void setLastHurtByMob(@Nullable LivingEntity livingBase) {
        super.setLastHurtByMob(livingBase);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        updatePersistentAnger(level, true);
        super.customServerAiStep(level);
    }

    @Override
    public boolean isAngry() {
        return NeutralMob.super.isAngry();
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide()) {
            boolean flag = isAngry() && getTarget() != null && getTarget().distanceToSqr(this) < 4.0D;
            setNearTarget(flag);
        }
    }

    private void setNearTarget(boolean p_226452_1_) {
        setSheepFlag(p_226452_1_);
    }

    private void setSheepFlag(boolean p_226404_2_) {
        if (p_226404_2_) {
            entityData.set(DATA_FLAGS_ID, (byte) (entityData.get(DATA_FLAGS_ID) | 2));
        } else {
            entityData.set(DATA_FLAGS_ID, (byte) (entityData.get(DATA_FLAGS_ID) & ~2));
        }
    }

    public ResourceKey<LootTable> getDefaultLootTable() {
        if (isSheared()) {
            return getType().getDefaultLootTable().orElseThrow();
        }

        return switch (getColor()) {
            case WHITE -> Utils.lootTableOf("entities/horned_sheep/white");
            case ORANGE -> Utils.lootTableOf("entities/horned_sheep/orange");
            case MAGENTA -> Utils.lootTableOf("entities/horned_sheep/magenta");
            case LIGHT_BLUE -> Utils.lootTableOf("entities/horned_sheep/light_blue");
            case YELLOW -> Utils.lootTableOf("entities/horned_sheep/yellow");
            case LIME -> Utils.lootTableOf("entities/horned_sheep/lime");
            case PINK -> Utils.lootTableOf("entities/horned_sheep/pink");
            case GRAY -> Utils.lootTableOf("entities/horned_sheep/gray");
            case LIGHT_GRAY -> Utils.lootTableOf("entities/horned_sheep/light_gray");
            case CYAN -> Utils.lootTableOf("entities/horned_sheep/cyan");
            case PURPLE -> Utils.lootTableOf("entities/horned_sheep/purple");
            case BLUE -> Utils.lootTableOf("entities/horned_sheep/blue");
            case BROWN -> Utils.lootTableOf("entities/horned_sheep/brown");
            case GREEN -> Utils.lootTableOf("entities/horned_sheep/green");
            case RED -> Utils.lootTableOf("entities/horned_sheep/red");
            case BLACK -> Utils.lootTableOf("entities/horned_sheep/black");
        };
    }

    public boolean setSheepAttacker(Entity attacker) {
        if (attacker instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity) attacker;
            setLastHurtByMob(livingEntity);
            setTarget(livingEntity);
            setPersistentAngerTarget(EntityReference.of(livingEntity));
            setPersistentAngerEndTime(level().getGameTime() + 400L + random.nextInt(400));
        }
        return true;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (isInvulnerableTo(level, source)) {
            return false;
        }
        Entity entity = source.getEntity();
        if (entity instanceof Player player && !player.isCreative() && hasLineOfSight(entity) && !isNoAi()) {
            setSheepAttacker(entity);
        }
        return super.hurtServer(level, source, amount);
    }

    @Override
    public long getPersistentAngerEndTime() {
        return this.persistentAngerEndTime;
    }

    @Override
    public void setPersistentAngerEndTime(long endTime) {
        this.persistentAngerEndTime = endTime;
    }

    @Override
    public @Nullable EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> persistentAngerTarget) {
        this.persistentAngerTarget = persistentAngerTarget;
    }

    @Override
    public void startPersistentAngerTimer() {
        setTimeToRemainAngry(ANGER_TIME_RANGE.sample(random));
    }


}
