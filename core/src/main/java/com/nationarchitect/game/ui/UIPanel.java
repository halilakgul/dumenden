package com.nationarchitect.game.ui;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.nationarchitect.game.screens.BaseScreen;

/**
 * UIPanel must extend Table to be a valid LibGDX Actor.
 * This allows you to add it directly to the Stage or other Tables.
 */
public abstract class UIPanel extends Table { 
    protected boolean isOpen = false;
    protected Table container;
    protected String title;
    protected BaseScreen rootScreen; 

    public UIPanel(BaseScreen rootScreen, String title) {
        this.rootScreen = rootScreen;
        this.title = title;
        // UIPanel'in kendisi artik bir Table oldugu icin container'i 'this' yapiyoruz.
        this.container = this; 
        this.setVisible(false); 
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
        this.setVisible(true);
    }

    public void hide() {
        isOpen = false;
        this.setVisible(false);
    }

    public abstract void refreshData();

    public Table getContainer() {
        return this;
    }

    public abstract void buildLayout();
}