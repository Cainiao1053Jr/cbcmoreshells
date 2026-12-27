package com.cainiao1053.cbcmoreshells.munitions.dual_cannon.shaolib;

import com.verr1.shaolib.api.projectile.motion.ProjectileMotionModel;
import com.verr1.shaolib.munitions.config.properties.MunitionPropertyComponents.BallisticsProperties;
import com.verr1.shaolib.munitions.config.properties.MunitionPropertyResolver;
import com.verr1.shaolib.munitions.projectile.motion.MunitionMotionModels;
import net.minecraft.world.phys.Vec3;

/** shaolib's configured ballistics, with heavier drag while {@link CBCMSDualCannonData#IN_WATER} is set. */
public final class DualCannonMotionModel {

	private static final double WATER_DRAG_MULTIPLIER = 2.0;

	private DualCannonMotionModel() {}

	/** Runs on both sides, so it may only read synced projectile data. */
	public static <P extends DualCannonMunitionProperties> ProjectileMotionModel configured(
		MunitionPropertyResolver<P> resolver) {
		return (projectile, scale) -> {
			BallisticsProperties ballistics = resolver.resolve(projectile).ballistics();
			Vec3 velocity = projectile.velocity();
			Vec3 acceleration = acceleration(velocity, ballistics, projectile.get(CBCMSDualCannonData.IN_WATER));
			projectile.setPosition(projectile.position()
				.add(velocity.scale(scale))
				.add(acceleration.scale(0.5 * scale * scale)));
			projectile.setVelocity(velocity.add(acceleration.scale(scale)));
		};
	}

	static Vec3 acceleration(Vec3 velocity, BallisticsProperties ballistics, boolean inWater) {
		Vec3 inAir = MunitionMotionModels.acceleration(velocity, ballistics);
		if (!inWater) return inAir;
		// Only the drag part is scaled; gravity stays as configured.
		Vec3 gravity = new Vec3(0.0, ballistics.gravity(), 0.0);
		return gravity.add(inAir.subtract(gravity).scale(WATER_DRAG_MULTIPLIER));
	}

}
