package com.aleksqqq.fragsclient.client.gui;

import com.aleksqqq.fragsclient.FragsClient;
import com.aleksqqq.fragsclient.client.module.Module;
import com.aleksqqq.fragsclient.client.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

/**
 * The client's menu, opened with the ";" keybind by default.
 * Lists every registered module as a toggle button inside a small
 * textured panel.
 */
public class ClickGuiScreen extends Screen {

	// src/main/resources/assets/aleksqqqfrags/textures/gui/panel.png (32x32, stretched to fit)
	private static final Identifier PANEL_TEXTURE =
			Identifier.of(FragsClient.MOD_ID, "textures/gui/panel.png");
	private static final int PANEL_TEXTURE_SIZE = 32;

	private static final int PANEL_WIDTH = 150;
	private static final int ROW_HEIGHT = 22;
	private static final int HEADER_HEIGHT = 26;

	private int panelX;
	private int panelY;
	private int panelHeight;

	public ClickGuiScreen() {
		super(Text.literal("AleksqqqFrags Client"));
	}

	@Override
	protected void init() {
		List<Module> modules = ModuleManager.getModules();

		panelHeight = HEADER_HEIGHT + (modules.size() * ROW_HEIGHT) + 6;
		panelX = (this.width - PANEL_WIDTH) / 2;
		panelY = (this.height - panelHeight) / 2;

		int rowY = panelY + HEADER_HEIGHT;
		for (Module module : modules) {
			ButtonWidget button = ButtonWidget.builder(
					buttonLabel(module),
					btn -> {
						module.toggle();
						btn.setMessage(buttonLabel(module));
					}
			).dimensions(panelX + 8, rowY, PANEL_WIDTH - 16, 18).build();

			this.addDrawableChild(button);
			rowY += ROW_HEIGHT;
		}
	}

	private static Text buttonLabel(Module module) {
		String state = module.isEnabled() ? "ON" : "OFF";
		return Text.literal(module.getName() + ": " + state);
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.renderBackground(context, mouseX, mouseY, delta);

		// Stretch the small panel texture to fit however many modules we have.
		context.drawTexture(
				PANEL_TEXTURE,
				panelX, panelY,
				PANEL_WIDTH, panelHeight,
				0.0F, 0.0F,
				PANEL_TEXTURE_SIZE, PANEL_TEXTURE_SIZE,
				PANEL_TEXTURE_SIZE, PANEL_TEXTURE_SIZE
		);

		context.drawTextWithShadow(this.textRenderer, this.title, panelX + 8, panelY + 9, 0xFFFFFF);

		super.render(context, mouseX, mouseY, delta);
	}

	@Override
	public boolean shouldPause() {
		return false;
	}
}
