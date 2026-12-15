package com.gamerforea.eventhelper.util;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.FakePlayer;

/** Vanilla explosion adapter used by the standalone client build. */
public final class ExplosionByPlayer {
	private ExplosionByPlayer() {}

	public static ExplosionByPlayer createExplosion(FakePlayer player, World world, Entity source, double x, double y, double z, float strength, boolean smoking) {
		if (world != null && !world.isRemote) {
			world.newExplosion(player, x, y, z, strength, false, smoking);
		}
		return null;
	}

	public static ExplosionByPlayer newExplosion(FakePlayer player, World world, Entity source, double x, double y, double z, float strength, boolean flaming, boolean smoking) {
		if (world != null && !world.isRemote) {
			world.newExplosion(player, x, y, z, strength, flaming, smoking);
		}
		return null;
	}
}
