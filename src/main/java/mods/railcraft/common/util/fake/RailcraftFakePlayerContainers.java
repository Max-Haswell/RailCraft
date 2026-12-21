package mods.railcraft.common.util.fake;

import com.gamerforea.eventhelper.fake.FakePlayerContainer;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

/**
 * RailCraft-owned adapters for EventHelper's stable base wrapper API.
 *
 * <p>Do not instantiate EventHelper's concrete wrapper subclasses here: some
 * client distributions load a different EventHelper ABI before RailCraft's
 * standalone compatibility shims.</p>
 */
public final class RailcraftFakePlayerContainers
{
	private RailcraftFakePlayerContainers()
	{
	}

	public static FakePlayerContainer forTile(GameProfile profile, TileEntity tile)
	{
		return new TileEntityContainer(profile, tile);
	}

	public static FakePlayerContainer forEntity(GameProfile profile, Entity entity)
	{
		return new EntityContainer(profile, entity);
	}

	private static final class TileEntityContainer extends FakePlayerContainer
	{
		private final TileEntity tile;

		private TileEntityContainer(GameProfile profile, TileEntity tile)
		{
			super(profile);
			this.tile = tile;
		}

		@Override
		public World getWorld()
		{
			return this.tile.getWorldObj();
		}
	}

	private static final class EntityContainer extends FakePlayerContainer
	{
		private final Entity entity;

		private EntityContainer(GameProfile profile, Entity entity)
		{
			super(profile);
			this.entity = entity;
			if (entity instanceof EntityPlayer)
				this.setProfile((EntityPlayer) entity);
		}

		@Override
		public World getWorld()
		{
			return this.entity.worldObj;
		}
	}
}
