/*
 * Copyright (c) CovertJaguar, 2014 http://railcraft.info This code is the property of CovertJaguar and may only be used
 * with explicit written permission unless otherwise specified on the license page at
 * http://railcraft.info/wiki/info:license.
 */
package mods.railcraft.common.plugins.forestry;

import net.minecraft.init.Items;

import cpw.mods.fml.common.Optional;
import forestry.api.storage.IBackpackDefinition;

/**
 *
 * @author CovertJaguar <http://www.railcraft.info>
 */
@Optional.Interface(iface = "forestry.api.storage.IBackpackDefinition", modid = "Forestry")
public class ApothecariesBackpack extends BaseBackpack implements IBackpackDefinition {

    private static ApothecariesBackpack instance;

    public static ApothecariesBackpack getInstance() {
        if (instance == null) instance = new ApothecariesBackpack();
        return instance;
    }

    protected ApothecariesBackpack() {}

    public void setup() {
        addItem(Items.potionitem);
        addItem(Items.glass_bottle);
    }

    @Override
    public String getKey() {
        return "APOTHECARY";
    }

    @Override
    public int getPrimaryColour() {
        return 16262179;
    }

    @Override
    public int getSecondaryColour() {
        return 0xFFFFFF;
    }

    /**
     * Kept for binary compatibility. Thaumcraft research registration was disabled upstream;
     * this class must not link Thaumcraft API classes because the backpack itself works without Thaumcraft.
     */
    @Deprecated
    public static void registerThaumcraftResearch() {}
}
