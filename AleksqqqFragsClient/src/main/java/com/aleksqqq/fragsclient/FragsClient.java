package com.aleksqqq.fragsclient;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common (main) entrypoint for AleksqqqFrags Client.
 * The mod is marked "client" only in fabric.mod.json, so this really
 * only ever runs on the client, but it's kept separate from
 * FragsClientClient to follow standard Fabric project structure.
 */
public class FragsClient implements ModInitializer {

	public static final String MOD_ID = "aleksqqqfrags";
	public static final Logger LOGGER = LoggerFactory.getLogger("AleksqqqFrags");

	@Override
	public void onInitialize() {
		LOGGER.info("AleksqqqFrags Client is loading...");
	}
}
