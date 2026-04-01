package com.halil.game.screens;

import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.halil.game.Main;
import com.halil.game.ui.AnimatedMenuButton;
import com.halil.game.ui.ChangeableButton;
import com.halil.game.modules.GameMap; 

public class NewGameScreen extends BaseScreen {

    // Şemadaki özel değişkenler (-)
    private ChangeableButton mapSelector;
    private TextField nicknameField;
    private AnimatedMenuButton initGovernanceBtn;
    private AnimatedMenuButton backBtn;
    private GameMap currentMap; 
    // private NationalDataPanel dataPanel; 

    public NewGameScreen(Main game) {
        super(game);
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
    }

    @Override
    public void addListeners() {
    }

    public void updatePreview() {
    }

    public void syncRegionalData() {
    }

    public boolean validatePresidentName() {
        return nicknameField.getText().length() > 0;
    }

    public void onStartClicked() {
        if(validatePresidentName()) {
        }
    }

    public void onBackClicked() {
    }
}