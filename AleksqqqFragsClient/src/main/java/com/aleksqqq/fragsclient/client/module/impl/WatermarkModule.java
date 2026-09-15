package com.aleksqqq.fragsclient.client.module.impl;

import com.aleksqqq.fragsclient.FragsClient;
import com.aleksqqq.fragsclient.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

/**
 * Renders "AleksqqqFrags v1.0" with a small icon in the top-left corner
 * of the screen. This is the only module in the client.
 */
public class WatermarkModule extends Module {

	// src/main/resources/assets/aleksqqqfrags/textures/gui/watermark_icon.png
	public static final Identifier ICON_TEXTURE =
			Identifier.of(FragsClient.MOD_ID, "textures/gui/watermark_icon.png");

	private static final String CLIENT_NAME = "AleksqqqFrags";
	private static final String CLIENT_VERSION = "v1.0";

	private static final int ICON_SIZE = 16;
	private static final int PADDING = 6;
	private static final int TEXT_COLOR = 0xB080FF; // neon purple, matches the texture accent

	public WatermarkModule() {
		super("Watermark", true);
	}

	public void render(DrawContext context) {
		if (!isEnabled()) return;

		MinecraftClient mc = MinecraftClient.getInstance();

		int x = PADDING;
		int y = PADDING;

		// Icon texture
		context.drawTexture(
				ICON_TEXTURE,
				x, y,
				0.0F, 0.0F,
				ICON_SIZE, ICON_SIZE,
				ICON_SIZE, ICON_SIZE
		);

		// Text next to the icon, vertically centered on it
		String text = CLIENT_NAME + " " + CLIENT_VERSION;
		int textX = x + ICON_SIZE + 4;
		int textY = y + (ICON_SIZE / 2) - (mc.textRenderer.fontHeight / 2);

		context.drawTextWithShadow(mc.textRenderer, text, textX, textY, TEXT_COLOR);
	}
}
