package com.gamerforea.eventhelper.fake;

import com.gamerforea.eventhelper.util.ExplosionByPlayer;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;

import java.util.UUID;

/**
 * Minimal standalone-client substitute for EventHelper's fake-player wrapper.
 * Protection checks are intentionally not implemented in the client build.
 */
public abstract class FakePlayerContainer {
	public GameProfile profile;
	private final GameProfile modProfile;
	private FakePlayer fake;

	protected FakePlayerContainer(GameProfile modProfile) {
		this.modProfile = modProfile;
	}

	public abstract World getWorld();

	public final FakePlayer getPlayer() {
		World world = this.getWorld();
		if (!(world instanceof WorldServer)) {
			return null;
		}
		if (this.fake == null || this.fake.worldObj != world) {
			this.fake = FakePlayerFactory.get((WorldServer) world, this.profile != null ? this.profile : this.modProfile);
		}
		return this.fake;
	}

	public final EntityPlayer get() {
		return this.getPlayer();
	}

	public final GameProfile getProfile() {
		return this.profile;
	}

	public final void setProfile(GameProfile profile) {
		this.profile = profile == null || !profile.isComplete() ? null : profile;
		this.fake = null;
	}

	public final void setProfile(EntityPlayer player) {
		this.setProfile(player == null ? null : player.getGameProfile());
	}

	public final void setProfile(Entity entity) {
		this.setProfile(entity instanceof EntityPlayer ? (EntityPlayer) entity : null);
	}

	public final void setRealPlayer(EntityPlayer player) {
		this.setProfile(player);
	}

	public final void setRealPlayer(Entity entity) {
		this.setProfile(entity);
	}

	public final boolean cantBreak(int x, int y, int z) {
		return false;
	}

	public final boolean cantBreak(double x, double y, double z) {
		return false;
	}

	public final boolean cantDamage(Entity target) {
		return false;
	}

	public final ExplosionByPlayer createExplosion(Entity source, double x, double y, double z, float strength, boolean smoking) {
		return ExplosionByPlayer.createExplosion(this.getPlayer(), this.getWorld(), source, x, y, z, strength, smoking);
	}

	public final ExplosionByPlayer newExplosion(Entity source, double x, double y, double z, float strength, boolean flaming, boolean smoking) {
		return ExplosionByPlayer.newExplosion(this.getPlayer(), this.getWorld(), source, x, y, z, strength, flaming, smoking);
	}

	public final void writeToNBT(NBTTagCompound nbt) {
		if (this.profile != null) {
			nbt.setString("eventhelper_fakeName", this.profile.getName());
			nbt.setString("eventhelper_fakeUUID", this.profile.getId().toString());
		} else {
			nbt.removeTag("eventhelper_fakeName");
			nbt.removeTag("eventhelper_fakeUUID");
		}
	}

	public final void readFromNBT(NBTTagCompound nbt) {
		String name = nbt.getString("eventhelper_fakeName");
		String uuid = nbt.getString("eventhelper_fakeUUID");
		if (name.isEmpty() || uuid.isEmpty()) {
			this.setProfile((GameProfile) null);
			return;
		}
		try {
			this.setProfile(new GameProfile(UUID.fromString(uuid), name));
		} catch (IllegalArgumentException ignored) {
			this.setProfile((GameProfile) null);
		}
	}
}
