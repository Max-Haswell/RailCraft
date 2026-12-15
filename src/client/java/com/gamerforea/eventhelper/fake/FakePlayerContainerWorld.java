package com.gamerforea.eventhelper.fake;

import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;

public final class FakePlayerContainerWorld extends FakePlayerContainer {
	private final World world;

	public FakePlayerContainerWorld(GameProfile profile, World world) {
		super(profile);
		this.world = world;
	}

	@Override
	public World getWorld() {
		return this.world;
	}
}
