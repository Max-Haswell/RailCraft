package com.gamerforea.eventhelper.nexus;

import com.mojang.authlib.GameProfile;
import java.util.UUID;

public final class NexusUtils {
	private NexusUtils() {}

	public static ModNexusFactory getFactory() {
		return new ModNexusFactory(new GameProfile(UUID.fromString("95762508-ece9-11e4-90ec-1681e6b88ec1"), "[RailCraft]"));
	}
}
