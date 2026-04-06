package com.nationarchitect.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.nationarchitect.game.Main;
import com.nationarchitect.game.modules.GameMap;
import com.nationarchitect.game.ui.AnimatedMenuButton;
import com.nationarchitect.game.ui.ChangeableButton;

public class NewGameScreen extends BaseScreen {
    private ChangeableButton mapSelector;
    private TextField nicknameField;
    private AnimatedMenuButton initGovernanceBtn;
    private AnimatedMenuButton backBtn;
    private GameMap currentMap;

    private Skin localSkin;

    public NewGameScreen(Main game) {
        super(game);
        localSkin = new Skin(Gdx.files.internal("button.json"));
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        nicknameField = new TextField("", localSkin);
        nicknameField.setMessageText("Enter Nation Name...");

        backBtn = new AnimatedMenuButton("BACK", localSkin);
        initGovernanceBtn = new AnimatedMenuButton("INITIATE GOVERNANCE", localSkin);

        root.add(nicknameField).width(400).padBottom(20).row();
        root.add(initGovernanceBtn).size(300, 60).pad(10).row();
        root.add(backBtn).size(200, 50).pad(10);
    }

    @Override
    public void addListeners() {
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onBackClicked();
            }
        });

        initGovernanceBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onStartClicked();
            }
        });
    }

    public void updatePreview() { // TO DO map preview

    }

    public void syncRegionalData() { // TO DO needs backend data
        
    }

    public boolean validatePresidentName() {
        return nicknameField.getText().length() > 0;
    }

    public void onStartClicked() {
        if (validatePresidentName()) {
            Gdx.app.log("GAME", "Nation Created: " + nicknameField.getText());
            // game.setScreen(new GameScreen(game)); //starts the game
        } else {
            Gdx.app.error("ERROR", "Needs to be a valid name");
        }
    }

    public void onBackClicked() {
        game.setScreen(new MainMenuScreen(game));
    }

    @Override
    public void dispose() {
        super.dispose();
        if (localSkin != null) {
            localSkin.dispose();
        }
    }
}