package com.gamerforea.eventhelper.nexus;

import com.gamerforea.eventhelper.fake.FakePlayerContainerEntity;
import com.gamerforea.eventhelper.fake.FakePlayerContainerTileEntity;
import com.gamerforea.eventhelper.fake.FakePlayerContainerWorld;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.WorldServer;

import java.util.UUID;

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

	public FakePlayerContainerEntity wrapFake(Entity entity) {
		return new FakePlayerContainerEntity(this.profile, entity);
	}

	public FakePlayerContainerTileEntity wrapFake(TileEntity tile) {
		return new FakePlayerContainerTileEntity(this.profile, tile);
	}

	public FakePlayerContainerWorld wrapFake(World world) {
		return new FakePlayerContainerWorld(this.profile, world);
	}
}
