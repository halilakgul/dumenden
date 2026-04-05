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
    
    // Figma cercevesi icin mermiler
    private Texture frameTexture;
    private Image frameImage;
    
    // ASIL MERMI: Skin artik sike sike (yani "nizami olarak") burada!
    private Skin localSkin;

    public PauseScreen(Main game) { 
        super(game);
        localSkin = new Skin(Gdx.files.internal("button.json"));
        
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        // 1. Figma cercevesini yukle (WorkingDir sayesinde yol backgrounds/ ile baslar)
        frameTexture = new Texture(Gdx.files.internal("backgrounds/pause_frame.png"));
        frameImage = new Image(frameTexture);

        // 2. Ana tabloyu kur
        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        // 3. Cerceveyi arka plan yapan tablo
        Table frameTable = new Table();
        frameTable.setBackground(frameImage.getDrawable()); 
        
        // 4. Butonlari artik localSkin ile mermi gibi (yani "nizami") olustur
        // Stil ismi sike sike (pardon, "mutlaka") JSON'dakiyle ayni olmali (orn: "default").
        returnToGameBtn = new AnimatedMenuButton("CONTINUE", localSkin);
        saveGameBtn = new AnimatedMenuButton("SAVE GAME", localSkin);
        loadGameBtn = new AnimatedMenuButton("LOAD GAME", localSkin);
        mainMenuBtn = new AnimatedMenuButton("MAIN MENU", localSkin);
        exitToDesktop = new AnimatedMenuButton("EXIT TO DESKTOP", localSkin);

        // Butonlari diz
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
            public void clicked(InputEvent event, float x, float y) {
                // Oyuna donme mantigi sike sike buraya!
            }
        });

        mainMenuBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // MainMenuScreen'e mermi gibi uçar
                // game.setScreen(new MainMenuScreen(game)); 
            }
        });

        exitToDesktop.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit(); // Sike sike kapatir
            }
        });
    }

    @Override
    public void dispose() {
        super.dispose();
        // Bellek temizligi sike sike (nizami)!
        if (frameTexture != null) frameTexture.dispose();
        if (localSkin != null) localSkin.dispose(); 
    }
}