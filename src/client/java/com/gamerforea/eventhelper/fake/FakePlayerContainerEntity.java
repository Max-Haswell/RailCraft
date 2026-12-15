package com.gamerforea.eventhelper.fake;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public final class FakePlayerContainerEntity extends FakePlayerContainer {
	private final Entity entity;

	public FakePlayerContainerEntity(GameProfile profile, Entity entity) {
		super(profile);
		this.entity = entity;
		if (entity instanceof net.minecraft.entity.player.EntityPlayer) {
			this.setProfile((net.minecraft.entity.player.EntityPlayer) entity);
		}
	}

	@Override
	public World getWorld() {
		return this.entity.worldObj;
	}
}
