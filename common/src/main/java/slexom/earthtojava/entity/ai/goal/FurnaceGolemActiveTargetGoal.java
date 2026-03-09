package slexom.earthtojava.entity.ai.goal;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import org.jetbrains.annotations.Nullable;
import slexom.earthtojava.entity.passive.FurnaceGolemEntity;
import slexom.earthtojava.init.SoundEventsInit;

import java.util.function.Predicate;

public final class FurnaceGolemActiveTargetGoal extends NearestAttackableTargetGoal<Mob> {
    final FurnaceGolemEntity golem;

    public FurnaceGolemActiveTargetGoal(FurnaceGolemEntity entity, Class<Mob> targetClass, int reciprocalChance, boolean checkVisibility, boolean checkCanNavigate, @Nullable Predicate<LivingEntity> targetPredicate) {
        super(entity, targetClass, reciprocalChance, checkVisibility, checkCanNavigate, targetPredicate == null ? null : (target, level) -> targetPredicate.test(target));
        golem = entity;
    }

    @Override
    public void start() {
        golem.playSound(SoundEventsInit.FURNACE_GOLEM_AGGRO.get(), 1.0F, 1.0F);
        golem.setAngry(true);
        super.start();
    }

    @Override
    public void stop() {
        golem.setAngry(false);
        super.stop();
    }
}
