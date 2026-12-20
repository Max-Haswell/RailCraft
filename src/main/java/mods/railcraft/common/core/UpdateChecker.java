package mods.railcraft.common.core;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import com.gamerforea.railcraft.EventConfig;
import mods.railcraft.common.util.misc.Game;
import net.minecraft.entity.player.EntityPlayer;
import org.apache.logging.log4j.Level;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Checks the latest public GitHub release once during each server session. */
public final class UpdateChecker
{
	private static final String LATEST_RELEASE_API = "https://api.github.com/repos/Max-Haswell/RailCraft/releases/latest";
	private static final Pattern VERSION_AT_END = Pattern.compile("(\\d+(?:\\.\\d+)+)$");
	private static final AtomicBoolean CHECK_STARTED = new AtomicBoolean();
	public static final UpdateChecker INSTANCE = new UpdateChecker();

	private UpdateChecker()
	{
	}

	public static void checkOnServerStart()
	{
		checkAsync();
	}

	@SubscribeEvent
	public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event)
	{
		EntityPlayer player = event.player;
		if (player != null && player.worldObj != null && !player.worldObj.isRemote)
			checkAsync();
	}

	public static void resetForNextServer()
	{
		CHECK_STARTED.set(false);
	}

	private static void checkAsync()
	{
		if (!EventConfig.checkForUpdates || !CHECK_STARTED.compareAndSet(false, true))
			return;

		Thread thread = new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				checkLatestRelease();
			}
		}, "RailCraft Update Check");
		thread.setDaemon(true);
		thread.start();
	}

	private static void checkLatestRelease()
	{
		HttpURLConnection connection = null;
		try
		{
			connection = (HttpURLConnection) new URL(LATEST_RELEASE_API).openConnection();
			connection.setRequestMethod("GET");
			connection.setRequestProperty("Accept", "application/vnd.github+json");
			connection.setRequestProperty("User-Agent", "RailCraft-UpdateChecker");
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);

			int responseCode = connection.getResponseCode();
			if (responseCode != HttpURLConnection.HTTP_OK)
				throw new IOException("GitHub returned HTTP " + responseCode);

			JsonObject release;
			try (InputStreamReader reader = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))
			{
				release = new JsonParser().parse(reader).getAsJsonObject();
			}

			String tag = release.get("tag_name").getAsString();
			String releaseUrl = release.get("html_url").getAsString();
			String latestVersion = extractVersion(tag);
			if (latestVersion == null)
			{
				Game.log(Level.WARN, "RailCraft update check found an unrecognized release tag: {0}", tag);
				return;
			}

			int comparison = compareVersions(latestVersion, Railcraft.VERSION);
			if (comparison > 0)
				Game.log(Level.INFO, "A newer RailCraft release is available: {0} (current: {1}). Download: {2}", latestVersion, Railcraft.VERSION, releaseUrl);
			else
				Game.log(Level.INFO, "RailCraft is up to date (version {0}).", Railcraft.VERSION);
		}
		catch (Exception exception)
		{
			Game.log(Level.WARN, "Could not check for RailCraft updates: {0}", exception.toString());
		}
		finally
		{
			if (connection != null)
				connection.disconnect();
		}
	}

	private static String extractVersion(String tag)
	{
		if (tag == null)
			return null;
		Matcher matcher = VERSION_AT_END.matcher(tag);
		return matcher.find() ? matcher.group(1) : null;
	}

	private static int compareVersions(String left, String right)
	{
		String[] leftParts = left.split("\\.");
		String[] rightParts = right.split("\\.");
		int count = Math.max(leftParts.length, rightParts.length);
		for (int i = 0; i < count; i++)
		{
			long leftPart = i < leftParts.length ? Long.parseLong(leftParts[i]) : 0;
			long rightPart = i < rightParts.length ? Long.parseLong(rightParts[i]) : 0;
			if (leftPart != rightPart)
				return Long.compare(leftPart, rightPart);
		}
		return 0;
	}
}
