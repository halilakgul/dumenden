package com.nationarchitect.game.ui;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.nationarchitect.game.screens.BaseScreen;

public abstract class UIPanel {
    protected boolean isOpen = false;
    protected Table container;
    protected String title;
    protected BaseScreen rootScreen; 

    public UIPanel(BaseScreen rootScreen, String title) {
        this.rootScreen = rootScreen;
        this.title = title;
        this.container = new Table();
        this.container.setVisible(false); 
    }

    public void toggle() {
        if (isOpen) {
            hide();
        } else {
            show();
        }
    }

    public void show() {
        isOpen = true;
        container.setVisible(true);
    }

    public void hide() {
        isOpen = false;
        container.setVisible(false);
    }
    public abstract void refreshData();

    public Table getContainer() {
        return container;
    }

    public abstract void buildLayout();
}