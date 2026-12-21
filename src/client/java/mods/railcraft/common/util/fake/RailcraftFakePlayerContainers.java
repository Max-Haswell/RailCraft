package mods.railcraft.common.util.fake;

import com.gamerforea.railcraft.ModUtils;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;

import java.util.UUID;

/** Client implementation that never links against EventHelper's fake-container classes. */
public final class RailcraftFakePlayerContainers
{
	private RailcraftFakePlayerContainers()
	{
	}

	public static RailcraftFakePlayerContainer forTile(TileEntity tile)
	{
		return new ClientContainer(ModUtils.NEXUS_FACTORY.getProfile(), tile, null);
	}

	public static RailcraftFakePlayerContainer forEntity(Entity entity)
	{
		return new ClientContainer(ModUtils.NEXUS_FACTORY.getProfile(), null, entity);
	}

	private static final class ClientContainer implements RailcraftFakePlayerContainer
	{
		private final GameProfile modProfile;
		private final TileEntity tile;
		private final Entity entity;
		private GameProfile profile;

		private ClientContainer(GameProfile modProfile, TileEntity tile, Entity entity)
		{
			this.modProfile = modProfile;
			this.tile = tile;
			this.entity = entity;
			if (entity instanceof EntityPlayer)
				this.profile = ((EntityPlayer) entity).getGameProfile();
		}

		@Override
		public GameProfile getProfile()
		{
			return this.profile;
		}

		@Override
		public void setProfile(GameProfile profile)
		{
			this.profile = profile != null && profile.isComplete() ? profile : null;
		}

		@Override
		public void writeToNBT(NBTTagCompound nbt)
		{
			if (this.profile != null && this.profile.isComplete())
			{
				nbt.setString("eventhelper_fakeName", this.profile.getName());
				nbt.setString("eventhelper_fakeUUID", this.profile.getId().toString());
			}
			else
			{
				nbt.removeTag("eventhelper_fakeName");
				nbt.removeTag("eventhelper_fakeUUID");
			}
		}

		@Override
		public void readFromNBT(NBTTagCompound nbt)
		{
			String name = nbt.getString("eventhelper_fakeName");
			String uuid = nbt.getString("eventhelper_fakeUUID");
			if (name.isEmpty() || uuid.isEmpty())
			{
				this.profile = null;
				return;
			}
			try
			{
				this.setProfile(new GameProfile(UUID.fromString(uuid), name));
			}
			catch (IllegalArgumentException ignored)
			{
				this.profile = null;
			}
		}

		@Override
		public boolean cantBreak(int x, int y, int z)
		{
			return false;
		}

		@Override
		public boolean cantBreak(double x, double y, double z)
		{
			return false;
		}

		@Override
		public void createExplosion(Entity source, double x, double y, double z, float strength, boolean smoking)
		{
			this.explode(x, y, z, strength, false, smoking);
		}

		@Override
		public void newExplosion(Entity source, double x, double y, double z, float strength, boolean flaming, boolean smoking)
		{
			this.explode(x, y, z, strength, flaming, smoking);
		}

		private void explode(double x, double y, double z, float strength, boolean flaming, boolean smoking)
		{
			World world = this.getWorld();
			if (!(world instanceof WorldServer))
				return;
			GameProfile profile = this.profile != null ? this.profile : this.modProfile;
			FakePlayer player = FakePlayerFactory.get((WorldServer) world, profile);
			world.newExplosion(player, x, y, z, strength, flaming, smoking);
		}

		private World getWorld()
		{
			return this.tile != null ? this.tile.getWorldObj() : this.entity.worldObj;
		}
	}
}
