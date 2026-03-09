package slexom.earthtojava.entity.monster;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import slexom.earthtojava.init.SoundEventsInit;

public class SkeletonWolfEntity extends Monster implements NeutralMob {

	protected static final EntityDataAccessor<Long> ANGER_TIME = SynchedEntityData.defineId(SkeletonWolfEntity.class,
			EntityDataSerializers.LONG);
	private static final UniformInt ANGER_TIME_RANGE = TimeUtil.rangeOfSeconds(20, 39);

	private float headRotationCourse;
	private float headRotationCourseOld;
	private EntityReference<LivingEntity> targetReference;

	public SkeletonWolfEntity(EntityType<SkeletonWolfEntity> type, Level world) {
		super(type, world);
	}

	public static AttributeSupplier.Builder createSkeletonWolfAttributes() {
		return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.3D).add(Attributes.MAX_HEALTH, 10.0D)
				.add(Attributes.ATTACK_DAMAGE, 4.0D);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(2, new RestrictSunGoal(this));
		goalSelector.addGoal(3, new FleeSunGoal(this, 1.0D));
		goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Wolf.class, 6.0F, 1.0D, 1.2D));
		goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.2D, false));
		goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
		goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
		goalSelector.addGoal(6, new RandomLookAroundGoal(this));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
		targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
	}

	@Override
	protected SoundEvent getAmbientSound() {
		if (isOnFire()) {
			return null;
		}

		SoundEvent sound;
		if (isAngry()) {
			sound = SoundEventsInit.SKELETON_WOLF_GROWL.get();
		} else if (random.nextInt(3) == 0 && getHealth() < 10.0F) {
			sound = SoundEventsInit.SKELETON_WOLF_WHINE.get();
		} else {
			sound = SoundEventsInit.SKELETON_WOLF_AMBIENT.get();
		}
		return sound;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
		if (damageSourceIn.is(DamageTypeTags.IS_FIRE)) {
			return null;
		}

		return SoundEventsInit.SKELETON_WOLF_HURT.get();
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEventsInit.SKELETON_WOLF_DEATH.get();
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState blockIn) {
		if (!isOnFire() && random.nextFloat() < 0.15F) {
			playSound(SoundEventsInit.SKELETON_WOLF_STEP.get(), 0.12F, 1.0F);
		}
	}

	@Override
	protected float getSoundVolume() {
		return 0.4F;
	}

	@Override
	public int getAmbientSoundInterval() {
		return 160;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(ANGER_TIME, -1L);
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

	@Environment(EnvType.CLIENT)
	public float getTailAngle() {
		if (isAngry()) {
			return 1.5393804F;
		}
		return ((float) Math.PI / 5F);
	}

	public long getPersistentAngerEndTime() {
		return entityData.get(ANGER_TIME);
	}

	public void setPersistentAngerEndTime(long endTime) {
		entityData.set(ANGER_TIME, endTime);
	}

	public void startPersistentAngerTimer() {
		setTimeToRemainAngry(ANGER_TIME_RANGE.sample(random));
	}

	@Nullable
	public EntityReference<LivingEntity> getPersistentAngerTarget() {
		return targetReference;
	}

	public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> target) {
		targetReference = target;
	}

	@Override
	public void aiStep() {
		super.aiStep();
		if (!level().isClientSide()) {
			updatePersistentAnger((ServerLevel) level(), true);
		}
	}

	@Override
	public void tick() {
		super.tick();
		if (isAlive()) {
			headRotationCourseOld = headRotationCourse;
			headRotationCourse += (0.0F - headRotationCourse) * 0.4F;
		}
	}

}
