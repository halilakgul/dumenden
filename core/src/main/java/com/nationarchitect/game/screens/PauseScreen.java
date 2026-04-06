package com.nationarchitect.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin; // Skin'i buraya sike sike ekledik
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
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
    private Table menuTable;
    
    private Texture frameTexture;
    private Image frameImage;
    
    private Skin localSkin;

    public PauseScreen(Main game) { 
        super(game);
        localSkin = new Skin(Gdx.files.internal("button.json"));
        
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        frameTexture = new Texture(Gdx.files.internal("backgrounds/pause_frame.png"));
        frameImage = new Image(frameTexture);

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Table frameTable = new Table();
        frameTable.setBackground(frameImage.getDrawable()); 
        
       
        saveGameBtn = new AnimatedMenuButton("SAVE GAME", localSkin);
        loadGameBtn = new AnimatedMenuButton("LOAD GAME", localSkin);
        mainMenuBtn = new AnimatedMenuButton("MAIN MENU", localSkin);
        exitToDesktop = new AnimatedMenuButton("EXIT TO DESKTOP", localSkin);

        frameTable.add(returnToGameBtn).size(300, 50).padTop(80).padBottom(10).row();
        frameTable.add(saveGameBtn).size(300, 50).padBottom(10).row();
        frameTable.add(loadGameBtn).size(300, 50).padBottom(10).row();
        frameTable.add(mainMenuBtn).size(300, 50).padBottom(10).row();
        frameTable.add(exitToDesktop).size(300, 50).padBottom(40);

        root.add(frameTable).width(frameTexture.getWidth()).height(frameTexture.getHeight());
    }

    @Override
    public void addListeners() {
        returnToGameBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) { //TO DO
            }
        });

        mainMenuBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // game.setScreen(new MainMenuScreen(game)); 
            }
        });

        exitToDesktop.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });
    }

    @Override
    public void dispose() {
        super.dispose();
        //CLEANING THE MEMORY
        if (frameTexture != null) frameTexture.dispose();
        if (localSkin != null) localSkin.dispose(); 
    }
}