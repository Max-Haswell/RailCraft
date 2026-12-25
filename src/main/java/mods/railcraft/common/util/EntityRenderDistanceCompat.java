/*
 * Copyright (c) 2026 RailCraft contributors
 */
package mods.railcraft.common.util;

import net.minecraft.entity.Entity;

import java.lang.reflect.Field;

/**
 * Sets the legacy entity render-distance multiplier when the runtime exposes it.
 * Some 1.7.10 clients remove this field, so carts must not link to it directly.
 */
public final class EntityRenderDistanceCompat
{
	private static final Field RENDER_DISTANCE_WEIGHT = findRenderDistanceWeight();

	private EntityRenderDistanceCompat()
	{
	}

	private static Field findRenderDistanceWeight()
	{
		try
		{
			Field field = Entity.class.getField("renderDistanceWeight");
			return field.getType() == double.class ? field : null;
		}
		catch (NoSuchFieldException | SecurityException ignored)
		{
			return null;
		}
	}

	public static void set(Entity entity, double weight)
	{
		if (RENDER_DISTANCE_WEIGHT == null)
			return;

		try
		{
			RENDER_DISTANCE_WEIGHT.setDouble(entity, weight);
		}
		catch (IllegalAccessException | IllegalArgumentException ignored)
		{
			// Keep cart construction safe if a runtime changes the field's access or type.
		}
	}
}
