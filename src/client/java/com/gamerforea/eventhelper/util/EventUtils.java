package com.gamerforea.eventhelper.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

/** Client-only no-op protection facade. Server protection remains in EventHelper. */
public final class EventUtils {
	private EventUtils() {}

	public static boolean cantBreak(EntityPlayer player, int x, int y, int z) {
		return false;
	}

	public static boolean cantDamage(EntityPlayer player, Entity target) {
		return false;
	}
}
