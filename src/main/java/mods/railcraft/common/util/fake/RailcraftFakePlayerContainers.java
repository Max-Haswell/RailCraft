package mods.railcraft.common.util.fake;

import com.gamerforea.eventhelper.fake.FakePlayerContainer;
import com.gamerforea.railcraft.ModUtils;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

/** Server-side EventHelper adapter. A client-specific implementation is built for the client JAR. */
public final class RailcraftFakePlayerContainers
{
	private RailcraftFakePlayerContainers()
	{
	}

	public static RailcraftFakePlayerContainer forTile(TileEntity tile)
	{
		return new EventHelperContainer(ModUtils.NEXUS_FACTORY.wrapFake(tile));
	}

	public static RailcraftFakePlayerContainer forEntity(Entity entity)
	{
		return new EventHelperContainer(ModUtils.NEXUS_FACTORY.wrapFake(entity));
	}

	private static final class EventHelperContainer implements RailcraftFakePlayerContainer
	{
		private final FakePlayerContainer delegate;

		private EventHelperContainer(FakePlayerContainer delegate)
		{
			this.delegate = delegate;
		}

		@Override
		public GameProfile getProfile()
		{
			return this.delegate.getProfile();
		}

		@Override
		public void setProfile(GameProfile profile)
		{
			this.delegate.setProfile(profile);
		}

		@Override
		public void writeToNBT(NBTTagCompound nbt)
		{
			this.delegate.writeToNBT(nbt);
		}

		@Override
		public void readFromNBT(NBTTagCompound nbt)
		{
			this.delegate.readFromNBT(nbt);
		}

		@Override
		public boolean cantBreak(int x, int y, int z)
		{
			return this.delegate.cantBreak(x, y, z);
		}

		@Override
		public boolean cantBreak(double x, double y, double z)
		{
			return this.delegate.cantBreak(x, y, z);
		}

		@Override
		public void createExplosion(Entity source, double x, double y, double z, float strength, boolean smoking)
		{
			this.delegate.createExplosion(source, x, y, z, strength, smoking);
		}

		@Override
		public void newExplosion(Entity source, double x, double y, double z, float strength, boolean flaming, boolean smoking)
		{
			this.delegate.newExplosion(source, x, y, z, strength, flaming, smoking);
		}
	}
}
