package mods.railcraft.common.util.fake;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;

/** RailCraft's side-neutral surface for fake-player operations. */
public interface RailcraftFakePlayerContainer
{
	GameProfile getProfile();

	void setProfile(GameProfile profile);

	void writeToNBT(NBTTagCompound nbt);

	void readFromNBT(NBTTagCompound nbt);

	boolean cantBreak(int x, int y, int z);

	boolean cantBreak(double x, double y, double z);

	void createExplosion(Entity source, double x, double y, double z, float strength, boolean smoking);

	void newExplosion(Entity source, double x, double y, double z, float strength, boolean flaming, boolean smoking);
}
