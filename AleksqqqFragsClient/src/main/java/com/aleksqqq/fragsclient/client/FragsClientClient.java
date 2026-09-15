package com.aleksqqq.fragsclient.client;

import com.aleksqqq.fragsclient.client.gui.ClickGuiScreen;
import com.aleksqqq.fragsclient.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

/**
 * Client-only entrypoint. Registers:
 *  - the ";" keybind that opens the ClickGUI menu
 *  - the HUD render callback that draws the Watermark module
 */
public class FragsClientClient implements ClientModInitializer {

	private static KeyBinding openMenuKey;

	@Override
	public void onInitializeClient() {
		openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.aleksqqqfrags.open_menu",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_SEMICOLON,
				"category.aleksqqqfrags.main"
		));

		// Poll the keybind each tick and open the menu when it's pressed,
		// same pattern vanilla/Fabric mods use for keybinds.
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openMenuKey.wasPressed()) {
				if (client.currentScreen == null) {
					client.setScreen(new ClickGuiScreen());
				}
			}
		});

		// Draw the watermark over the HUD every frame.
		HudRenderCallback.EVENT.register((context, tickCounter) ->
				ModuleManager.getWatermark().render(context));
	}
}
