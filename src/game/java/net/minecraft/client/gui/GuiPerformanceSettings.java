package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiPerformanceSettings extends GuiScreen {
	private final GuiScreen parentGuiScreen;
	protected String screenTitle = "Performance Settings";
	private final GameSettings guiGameSettings;
	private GuiListExtended optionsRowList;

	/** An array of all performance options. */
	private static final GameSettings.Options[] PERFORMANCE_OPTIONS = new GameSettings.Options[] {
			GameSettings.Options.LIGHTING, GameSettings.Options.BLUR, GameSettings.Options.OPTIMIZE_SLABS,
			GameSettings.Options.WATER_PARTICLE_ANIMATION, GameSettings.Options.DISABLE_ALL_PARTICLES,
			GameSettings.Options.OPTIMIZE_PLAYERS, GameSettings.Options.ANIMATION_ENCHANTMENT,
			GameSettings.Options.ENABLE_GLINT };

	public GuiPerformanceSettings(GuiScreen parentScreenIn, GameSettings gameSettingsIn) {
		this.parentGuiScreen = parentScreenIn;
		this.guiGameSettings = gameSettingsIn;
	}

	/**
	 * Adds the buttons (and other controls) to the screen in question. Called when
	 * the GUI is displayed and when the window resizes, the buttonList is cleared
	 * beforehand.
	 */
	public void initGui() {
		this.screenTitle = I18n.format("options.performanceTitle");
		this.buttonList.clear();
		this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height - 27, I18n.format("gui.done")));
		this.buttonList.add(new GuiButton(201, this.width / 2 - 100, this.height - 50, I18n.format("options.animations")));

		this.optionsRowList = new GuiOptionsRowList(this.mc, this.width, this.height, 32, this.height - 55, 25,
				PERFORMANCE_OPTIONS);
	}

	protected void actionPerformed(GuiButton button) throws IOException {
		if (button.enabled) {
			if (button.id == 200) {
				this.mc.gameSettings.saveOptions();
				this.mc.displayGuiScreen(this.parentGuiScreen);
			}
			if (button.id == 201) {
				this.mc.gameSettings.saveOptions();
				this.mc.displayGuiScreen(new GuiAnimationSettings(this, this.guiGameSettings));
			}
		}
	}

	/**
	 * Handles mouse input.
	 */
	public void handleMouseInput() throws IOException {
		super.handleMouseInput();
		this.optionsRowList.handleMouseInput();
	}

	/**
	 * Fired when a key is typed (except F11 which toggles full screen). This is the
	 * equivalent of KeyListener.keyTyped(KeyEvent e). Args : character (character
	 * on the key), keyCode (lwjgl Keyboard key code)
	 */
	protected void keyTyped(char typedChar, int keyCode) throws IOException {
		if (keyCode == 1) {
			this.mc.gameSettings.saveOptions();
		}

		super.keyTyped(typedChar, keyCode);
	}

	/**
	 * Called by the controls from the buttonList when activated. (Mouse pressed for
	 * buttons)
	 */

	/**
	 * Called when the mouse is clicked. Args: mouseX, mouseY, clickedButton
	 */
	protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
		int i = this.guiGameSettings.guiScale;
		super.mouseClicked(mouseX, mouseY, mouseButton);
		this.optionsRowList.mouseClicked(mouseX, mouseY, mouseButton);

		if (this.guiGameSettings.guiScale != i) {
			ScaledResolution scaledresolution = mc.scaledResolution = new ScaledResolution(mc);
			int j = scaledresolution.getScaledWidth();
			int k = scaledresolution.getScaledHeight();
			this.setWorldAndResolution(this.mc, j, k);
			this.mc.notifRenderer.setResolution(this.mc, j, k, scaledresolution.getScaleFactor());
		}
	}

	/**
	 * Called when a mouse button is released.
	 */
	protected void mouseReleased(int mouseX, int mouseY, int state) {
		int i = this.guiGameSettings.guiScale;
		super.mouseReleased(mouseX, mouseY, state);
		this.optionsRowList.mouseReleased(mouseX, mouseY, state);

		if (this.guiGameSettings.guiScale != i) {
			ScaledResolution scaledresolution = mc.scaledResolution = new ScaledResolution(mc);
			int j = scaledresolution.getScaledWidth();
			int k = scaledresolution.getScaledHeight();
			this.setWorldAndResolution(this.mc, j, k);
		}
	}

	/**
	 * Draws the screen and all the components in it.
	 */
	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		this.drawDefaultBackground();
		this.optionsRowList.drawScreen(mouseX, mouseY, partialTicks);
		this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 5, 16777215);
		super.drawScreen(mouseX, mouseY, partialTicks);
	}
}
