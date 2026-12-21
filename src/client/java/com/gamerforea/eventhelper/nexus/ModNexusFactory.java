package com.gamerforea.eventhelper.nexus;

import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;

/** Minimal client-side factory shim; concrete EventHelper wrappers are not shadowed. */
public final class ModNexusFactory {
	private final GameProfile profile;

	ModNexusFactory(GameProfile profile) {
		this.profile = profile;
	}

	public GameProfile getProfile() {
		return this.profile;
	}

	public FakePlayer getFake(World world) {
		return world instanceof WorldServer ? FakePlayerFactory.get((WorldServer) world, this.profile) : null;
	}
}
