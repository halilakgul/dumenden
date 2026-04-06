package com.nationarchitect.game.ui;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.nationarchitect.game.screens.BaseScreen;

/**
 * Tüm UI panelleri için sike sike (nizami) temel sınıf.
 */
public abstract class UIPanel extends Table { 
    public boolean isOpen = false;
    protected Table container;
    protected String title;
    protected BaseScreen rootScreen; 

    public UIPanel(BaseScreen rootScreen, String title) {
        this.rootScreen = rootScreen;
        this.title = title;
        // Panelin kendisi sike sike (nizami) bir tablodur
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

    // Alt sınıflar sike sike (nizami) bu metodları doldurmalı!
    public abstract void refreshData();

    public Table getContainer() {
        return this;
    }
    public boolean isOpen() {
    return isOpen;
}

    // DİKKAT: Bu mermi sike sike PARAMETRESİZ kalmalı oç!
    public abstract void buildLayout();
}