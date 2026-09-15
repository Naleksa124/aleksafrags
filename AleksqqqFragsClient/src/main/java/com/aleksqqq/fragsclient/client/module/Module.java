package com.aleksqqq.fragsclient.client.module;

/**
 * Minimal base class for a client module. AleksqqqFrags Client only ships
 * one module (Watermark) right now, but everything is set up so more
 * modules can be dropped into module/impl and registered in ModuleManager.
 */
public abstract class Module {

	private final String name;
	private boolean enabled;

	protected Module(String name, boolean enabledByDefault) {
		this.name = name;
		this.enabled = enabledByDefault;
	}

	public String getName() {
		return name;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		if (this.enabled == enabled) return;
		this.enabled = enabled;
		if (enabled) {
			onEnable();
		} else {
			onDisable();
		}
	}

	public void toggle() {
		setEnabled(!enabled);
	}

	protected void onEnable() {
	}

	protected void onDisable() {
	}
}
