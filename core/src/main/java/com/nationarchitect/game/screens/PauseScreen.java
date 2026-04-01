package com.nationarchitect.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.nationarchitect.game.Main;
import com.nationarchitect.game.ui.AnimatedMenuButton;
import com.nationarchitect.game.ui.SettingsPanel;

public class PauseScreen extends BaseScreen {

    private AnimatedMenuButton returnToGameBtn;
    private AnimatedMenuButton saveGameBtn;
    private AnimatedMenuButton loadGameBtn;
    private AnimatedMenuButton mainMenuBtn;
    private AnimatedMenuButton exitToDesktop;

    private SettingsPanel settingsPanel;
    private boolean isBlurred = true;
    private Table menuTable;

    public PauseScreen(Main game) { 
        super(game);
    }

    @Override
    public void buildLayout() {
    }

    @Override
    public void addListeners() {
        // Buton fonksiyonları buraya
    }

    @Override
    public void refreshData() {
    }
}