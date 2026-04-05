package com.nationarchitect.game.ui;

import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.nationarchitect.game.modules.GameMap;
import com.nationarchitect.game.screens.BaseScreen;

/**
 * SaveSlotPanel is now a direct Table (Actor). 
 * This fixes the "add(slot)" error because it is now a valid LibGDX Actor.
 */
public class SaveSlotPanel extends Table { 
    private String saveDate;
    private String nationName;
    private GameMap map; 
    private Label nameLabel;
    private Label infoLabel;
    private StaticGameButton selectBtn;
    private BaseScreen rootScreen;

    public SaveSlotPanel(BaseScreen rootScreen, String nationName, String saveDate, GameMap map) {
        this.rootScreen = rootScreen;
        this.nationName = nationName;
        this.saveDate = saveDate;
        this.map = map;
        
        buildLayout();
    }

    public void buildLayout() {
        Skin skin = rootScreen.getSkin();
        
        // Setting the background of this Table
        this.setBackground(skin.getDrawable("default-pane"));
        
        nameLabel = new Label(nationName, skin);
        infoLabel = new Label("Date: " + saveDate, skin);
        selectBtn = new StaticGameButton("SELECT", skin);
        
        // Adding elements directly to "this" Table
        this.add(nameLabel).left().pad(10);
        this.add(infoLabel).expandX().center();
        this.add(selectBtn).right().pad(10);
    }

    // Methods required by LoadGameScreen
    
    public String getSaveName() {
        return nationName;
    }

    public GameMap getMap() {
        return map;
    }

    public StaticGameButton getSelectBtn() {
        return selectBtn;
    }
}