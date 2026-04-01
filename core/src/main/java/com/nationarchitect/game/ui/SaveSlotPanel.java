package com.nationarchitect.game.ui;

import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.nationarchitect.game.screens.BaseScreen;

public class SaveSlotPanel extends UIPanel {
    private String saveDate;
    private float stability;
    private String nationName;
    private int playTime; 
    private Label nameLabel;
    private Label infoLabel;
    private StaticGameButton selectBtn;

    public SaveSlotPanel(BaseScreen rootScreen, String nationName, String saveDate) {
        super(rootScreen, "Save Slot");
        this.nationName = nationName;
        this.saveDate = saveDate;
        buildLayout();
    }

    @Override
    public void buildLayout() {
        Skin skin = rootScreen.getSkin();
        container.setBackground(skin.getDrawable("default-pane"));
        
        nameLabel = new Label(nationName, skin);
        infoLabel = new Label("Tarih: " + saveDate, skin);
        selectBtn = new StaticGameButton("SEC", skin);
        container.add(nameLabel).left().pad(10);
        container.add(infoLabel).expandX().center();
        container.add(selectBtn).right().pad(10);
        show();
    }

    @Override
    public void refreshData() {
        nameLabel.setText(nationName);
    }

    public StaticGameButton getSelectBtn() {
        return selectBtn;
    }
}