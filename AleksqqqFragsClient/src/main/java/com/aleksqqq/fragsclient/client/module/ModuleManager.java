package com.aleksqqq.fragsclient.client.module;

import com.aleksqqq.fragsclient.client.module.impl.WatermarkModule;

import java.util.List;

/**
 * Central registry of every module the client has. Add new Module
 * subclasses to the list here and they'll automatically show up in
 * the ClickGUI menu.
 */
public final class ModuleManager {

	private static final WatermarkModule WATERMARK = new WatermarkModule();

	private static final List<Module> MODULES = List.of(
			WATERMARK
	);

	private ModuleManager() {
	}

	public static List<Module> getModules() {
		return MODULES;
	}

	public static WatermarkModule getWatermark() {
		return WATERMARK;
	}
}
