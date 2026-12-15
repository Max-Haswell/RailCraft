package com.gamerforea.eventhelper.config;

/** Client-only compatibility shim: server-side EventHelper configuration is disabled. */
public final class ConfigUtils {
	private ConfigUtils() {}

	public static void readConfig(Class<?> configClass) {
		// Keep EventConfig's built-in defaults in the standalone client build.
	}
}
