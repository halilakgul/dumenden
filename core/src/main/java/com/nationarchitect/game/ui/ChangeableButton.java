package com.nationarchitect.game.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Array;
import com.nationarchitect.game.modules.GameMap; 

public class ChangeableButton extends BaseGameButton {
    private Array<GameMap> mapList; 
    private int currentIndex = 0;
    private GameMap selectedMap;
    protected float growFactor = 1.2f; 
    protected Color hoverColor = Color.BLUE;

    public ChangeableButton(String text, Skin skin) {
        super(text, skin);
        this.mapList = new Array<>();
        applyTheme();
    }

    public void nextMap() {

    }

    public GameMap getSelectedMap() {
        return selectedMap;
    }

    public void setMapList(Array<GameMap> maps) {
        this.mapList = maps;
        if(maps.size > 0) {
            this.selectedMap = maps.get(0);
            this.setText(selectedMap.getName());
        }
    }

    @Override
    public void applyTheme() {
        this.getStyle().overFontColor = hoverColor;
    }
}