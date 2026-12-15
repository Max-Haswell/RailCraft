/*
 * Copyright (c) CovertJaguar, 2014 http://railcraft.info
 *
 * This code is the property of CovertJaguar
 * and may only be used with explicit written
 * permission unless otherwise specified on the
 * license page at http://railcraft.info/wiki/info:license.
 */
package mods.railcraft.common.items.firestone;

import com.gamerforea.eventhelper.util.EventUtils;
import com.gamerforea.railcraft.ModUtils;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import mods.railcraft.common.blocks.ore.BlockOre;
import mods.railcraft.common.blocks.ore.EnumOre;
import mods.railcraft.common.core.RailcraftConfig;
import mods.railcraft.common.plugins.forge.WorldPlugin;
import mods.railcraft.common.util.inventory.InvTools;
import mods.railcraft.common.util.misc.MiscTools;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;




/**
 * @author CovertJaguar <http://www.railcraft.info>
 */
public class FirestoneTickHandler
{
	private int clock;

	private boolean shouldBurn(ItemStack stack)
	{
		if (stack == null || stack.getItem() == null)
			return false;
		if (stack.getItem() instanceof IItemFirestoneBurning)
			return ((IItemFirestoneBurning) stack.getItem()).shouldBurn(stack);
		return InvTools.isStackEqualToBlock(stack, BlockOre.getBlock()) && stack.getItemDamage() == EnumOre.FIRESTONE.ordinal();
	}

	@SubscribeEvent
	public void tick(TickEvent.PlayerTickEvent event)
	{
		if (event.side == Side.CLIENT || !RailcraftConfig.firestoneIgnitesBlocks)
			return;
		this.clock++;
		if (this.clock % 4 != 0)
			return;
		EntityPlayer player = event.player;
		if (player.openContainer != player.inventoryContainer)
			return;
		for (ItemStack stack : player.inventory.mainInventory)
		{
			if (this.shouldBurn(stack))
			{
				boolean spawnedFire = false;
				for (int i = 0; i < stack.stackSize; i++)
				{
					spawnedFire |= this.spawnFire(player);
				}
				if (spawnedFire && stack.isItemStackDamageable() && stack.getItemDamage() < stack.getMaxDamage() - 1)
					InvTools.damageItem(stack, 1);
			}
		}
	}

	@SubscribeEvent
	public void tick(TickEvent.WorldTickEvent event)
	{
		if (event.side == Side.CLIENT || !RailcraftConfig.firestoneIgnitesBlocks || this.clock % 4 != 0)
			return;

		List<int[]> fireBlocks = new ArrayList<int[]>();
		for (Object entity : event.world.loadedEntityList)
		{
			if (entity instanceof EntityItem)
			{
				EntityItem item = (EntityItem) entity;
				if (this.shouldBurn(item.getEntityItem()))
				{
					int[] position = this.getFirePosition(event.world.rand, item);
					if (position != null && !EventUtils.cantBreak(ModUtils.NEXUS_FACTORY.getFake(event.world), position[0], position[1], position[2]))
						fireBlocks.add(position);
				}
			}
		}

		for (int[] position : fireBlocks)
			event.world.setBlock(position[0], position[1], position[2], Blocks.fire);
	}

	private boolean spawnFire(EntityPlayer player)
	{
		int[] position = this.getFirePosition(player.getRNG(), player);
		if (position == null || EventUtils.cantBreak(player, position[0], position[1], position[2]))
			return false;
		return player.worldObj.setBlock(position[0], position[1], position[2], Blocks.fire);
	}

	private int[] getFirePosition(Random random, Entity entity)
	{
		int x = (int) Math.round(entity.posX) - 5 + random.nextInt(12);
		int y = (int) Math.round(entity.posY) - 5 + random.nextInt(12);
		int z = (int) Math.round(entity.posZ) - 5 + random.nextInt(12);

		if (y < 1)
			y = 1;
		if (y > entity.worldObj.getActualHeight())
			y = entity.worldObj.getActualHeight() - 2;
		return this.canBurn(entity.worldObj, x, y, z) ? new int[] { x, y, z } : null;
	}

	private boolean canBurn(World world, int x, int y, int z)
	{
		if (!world.blockExists(x, y, z) || world.getBlock(x, y, z) != Blocks.air)
			return false;
		for (ForgeDirection side : ForgeDirection.VALID_DIRECTIONS)
		{
			int sx = MiscTools.getXOnSide(x, side);
			int sy = MiscTools.getYOnSide(y, side);
			int sz = MiscTools.getZOnSide(z, side);
			if (world.blockExists(sx, sy, sz) && !world.isAirBlock(sx, sy, sz))
			{
				Block block = WorldPlugin.getBlock(world, sx, sy, sz);
				if (block != Blocks.fire)
					return true;
			}
		}
		return false;
	}

}
