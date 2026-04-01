package com.nationarchitect.game.screens;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.Array;
import com.nationarchitect.game.Main;
import com.nationarchitect.game.modules.GameMap;
import com.nationarchitect.game.ui.AnimatedMenuButton;
import com.nationarchitect.game.ui.SaveSlotPanel; 

public class LoadGameScreen extends BaseScreen {
    private Array<SaveSlotPanel> saveSlots; 
    private AnimatedMenuButton backBtn;
    private AnimatedMenuButton loadSelectedBtn;
    private AnimatedMenuButton deleteBtn;
    private Texture previewTexture;
    private Label stabilityLabel;
    private Label playTimeLabel;

    public LoadGameScreen(Main game) {
        super(game);
        // saveSlots = new Array<>();
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
    }

    @Override
    public void addListeners() {
    }


    public void loadSaveFiles() {
    }

    public void updatePreview(GameMap map) {
    }

    public void uploadTexture(GameMap map) {

    }

    public void onBackClicked() {
    }

    @Override
    public void dispose() {
        super.dispose();
        if (previewTexture != null) previewTexture.dispose();
    }
}