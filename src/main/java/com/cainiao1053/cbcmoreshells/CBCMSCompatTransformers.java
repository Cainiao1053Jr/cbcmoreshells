package com.cainiao1053.cbcmoreshells;

import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;

public class CBCMSCompatTransformers {

    private static final List<shootOnSublevelHandler> SHOOT_ON_SUBLEVEL = new ReferenceArrayList<>();

    public static void addShootOnSublevelHandler(shootOnSublevelHandler handler) {
        SHOOT_ON_SUBLEVEL.add(handler);
    }

    public static boolean shootOnSublevel(Level level, Vec3 pos) {
        return shootOnSublevel(level, pos, 4,4,4);
    }

    public static boolean shootOnSublevel(Level level, Vec3 pos, int x, int y, int z) {
        for (shootOnSublevelHandler t : SHOOT_ON_SUBLEVEL) {
            return  t.shootOnSublevel(level, pos, x, y, z);
        }
        return false;
    }

    public interface shootOnSublevelHandler {
        boolean shootOnSublevel(Level level, Vec3 pos, int x, int y, int z);
    }

    private static final List<hasShipsAroundHandler> HAS_SHIPS_AROUND = new ReferenceArrayList<>();

    public static void addhasShipsAroundHandler(hasShipsAroundHandler handler) {
        HAS_SHIPS_AROUND.add(handler);
    }

    public static boolean hasShipsAround(Level level, AABB box) {
        for (hasShipsAroundHandler t : HAS_SHIPS_AROUND) {
            return  t.hasShipsAround(level, box);
        }
        return false;
    }

    public interface hasShipsAroundHandler {
        boolean hasShipsAround(Level level, AABB box);
    }

    private static final List<isOnSublevelHandler> IS_ON_SUBLEVEL = new ReferenceArrayList<>();

    public static void addIsOnSublevelHandler(isOnSublevelHandler handler) {
        IS_ON_SUBLEVEL.add(handler);
    }

    public static boolean isOnSublevel(Level level, Vec3 pos) {
        for (isOnSublevelHandler t : IS_ON_SUBLEVEL) {
            return  t.isOnSublevel(level, pos);
        }
        return false;
    }

    public interface isOnSublevelHandler {
        boolean isOnSublevel(Level level, Vec3 pos);
    }

    public record SubLevelTarget(Object sublevel, Vec3 position, Vec3 velocity) {}

    public interface SubLevelSearchHandler {
        @Nullable SubLevelTarget findTarget(Level level, Vec3 pos, Vec3 dir,
                                            int searchLength, int searchWidth, float scanAngle);
    }

    public interface SubLevelTrackHandler {
        @Nullable SubLevelTarget trackTarget(Level level, Object sublevel);
    }

    private static SubLevelSearchHandler sublevelSearchHandler = null;
    private static SubLevelTrackHandler sublevelTrackHandler = null;

    public static void setSublevelSearchHandler(SubLevelSearchHandler handler) {
        sublevelSearchHandler = handler;
    }

    public static void setSublevelTrackHandler(SubLevelTrackHandler handler) {
        sublevelTrackHandler = handler;
    }

    @Nullable
    public static SubLevelTarget findSublevelTarget(Level level, Vec3 pos, Vec3 dir,
                                                    int searchLength, int searchWidth, float scanAngle) {
        return sublevelSearchHandler != null
                ? sublevelSearchHandler.findTarget(level, pos, dir, searchLength, searchWidth, scanAngle)
                : null;
    }

    @Nullable
    public static SubLevelTarget trackSublevelTarget(Level level, Object sublevel) {
        return sublevelTrackHandler != null
                ? sublevelTrackHandler.trackTarget(level, sublevel)
                : null;
    }

    private static final List<spawnFireOnSublevelHandler> SPAWNFIRE_ON_SUBLEVEL = new ReferenceArrayList<>();

    public static void addSpawnFireOnSublevelHandler(spawnFireOnSublevelHandler handler) {
        SPAWNFIRE_ON_SUBLEVEL.add(handler);
    }

    public static void spawnFireOnSublevel(Level level, AABB box, int radius, Vec3 pos) {
        for (spawnFireOnSublevelHandler t : SPAWNFIRE_ON_SUBLEVEL) {
            t.spawnFireOnSublevel(level,box, radius, pos);
            return;
        }
    }

    public interface spawnFireOnSublevelHandler {
        void spawnFireOnSublevel(Level level, AABB box, int radius, Vec3 pos);
    }

    private static final List<extinguishFireOnSublevelHandler> EXTINGUISH_FIRE_ON_SUBLEVEL = new ReferenceArrayList<>();

    public static void addExtinguishFireOnSublevelHandler(extinguishFireOnSublevelHandler handler) {
        EXTINGUISH_FIRE_ON_SUBLEVEL.add(handler);
    }

    public static void extinguishFireOnSublevel(Level level, AABB box, int radius, Vec3 pos) {
        for (extinguishFireOnSublevelHandler t : EXTINGUISH_FIRE_ON_SUBLEVEL) {
            t.extinguishFireOnSublevel(level,box, radius, pos);
            return;
        }
    }

    public interface extinguishFireOnSublevelHandler {
        void extinguishFireOnSublevel(Level level, AABB box, int radius, Vec3 pos);
    }

    private static final List<getShipAABBHandler> GET_SHIP_AABB = new ReferenceArrayList<>();

    public static void addGetShipAABBHandler(getShipAABBHandler handler) {
        GET_SHIP_AABB.add(handler);
    }

    public static AABB getShipAABB(Level level, Vec3 pos) {
        for (getShipAABBHandler t : GET_SHIP_AABB) {
            return t.getShipAABB(level, pos);
        }
        return AABB.ofSize(pos, 1, 1, 1);
    }

    public interface getShipAABBHandler {
        AABB getShipAABB(Level level,  Vec3 pos);
    }

    private static final List<rotateOnSublevelHandler> ROTATE_ON_SUBLEVEL = new ReferenceArrayList<>();

    public static void addRotateOnSublevelHandler(rotateOnSublevelHandler handler) {
        ROTATE_ON_SUBLEVEL.add(handler);
    }

    /**
     * Rotates {@code vec} by the orientation of the sublevel containing {@code pos}, i.e. from sublevel-local to
     * world space. Returns {@code vec} unchanged when {@code pos} is not on a sublevel.
     */
    public static Vec3 rotateOnSublevel(Level level, Vec3 pos, Vec3 vec) {
        for (rotateOnSublevelHandler t : ROTATE_ON_SUBLEVEL) {
            return t.rotateOnSublevel(level, pos, vec);
        }
        return vec;
    }

    public interface rotateOnSublevelHandler {
        Vec3 rotateOnSublevel(Level level, Vec3 pos, Vec3 vec);
    }

    private static final List<sublevelVelocityHandler> SUBLEVEL_VELOCITY = new ReferenceArrayList<>();

    public static void addSublevelVelocityHandler(sublevelVelocityHandler handler) {
        SUBLEVEL_VELOCITY.add(handler);
    }

    /**
     * Velocity, in blocks per tick, of the sublevel at {@code pos}, including the part from its rotation.
     * {@code pos} is in sublevel (plot) coordinates. With {@code localFrame} the result is in the sublevel's own
     * frame, otherwise in world space. Returns {@link Vec3#ZERO} when {@code pos} is not on a sublevel.
     */
    public static Vec3 getSublevelVelocity(Level level, Vec3 pos, boolean localFrame) {
        for (sublevelVelocityHandler t : SUBLEVEL_VELOCITY) {
            return t.getSublevelVelocity(level, pos, localFrame);
        }
        return Vec3.ZERO;
    }

    /** Returns {@code vel} plus the velocity of the sublevel at {@code pos}; see {@link #getSublevelVelocity}. */
    public static Vec3 inheritSublevelVelocity(Level level, Vec3 pos, Vec3 vel, boolean localFrame) {
        return vel.add(getSublevelVelocity(level, pos, localFrame));
    }

    /**
     * Adds the velocity of the sublevel the projectile was spawned on to its motion. Call it after shooting and
     * before {@code addFreshEntity}, while the projectile is still in plot space: the velocity is added in the
     * sublevel's frame, and Sable turns the whole motion into world space when it moves the entity out.
     */
    public static void inheritSublevelVelocity(Entity projectile) {
        projectile.setDeltaMovement(inheritSublevelVelocity(projectile.level(), projectile.position(),
                projectile.getDeltaMovement(), true));
    }

    public interface sublevelVelocityHandler {
        Vec3 getSublevelVelocity(Level level, Vec3 pos, boolean localFrame);
    }



}
