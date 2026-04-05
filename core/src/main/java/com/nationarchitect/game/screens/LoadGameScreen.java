package com.nationarchitect.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;
import com.nationarchitect.game.Main;
import com.nationarchitect.game.modules.GameMap;
import com.nationarchitect.game.ui.AnimatedMenuButton;
import com.nationarchitect.game.ui.SaveSlotPanel;

public class LoadGameScreen extends BaseScreen {
    private Array<SaveSlotPanel> saveSlots;
    private AnimatedMenuButton backBtn;
    private AnimatedMenuButton loadSelectedBtn;
    private AnimatedMenuButton deleteBtn;
    private Texture previewTexture;
    private Texture backgroundTexture; // Arka plan mermisi
    private Image previewImage;
    private Label stabilityLabel;
    private Label playTimeLabel;
    private SaveSlotPanel selectedSlot;
    private Skin localSkin;

    public LoadGameScreen(Main game) {
        super(game);
        localSkin = new Skin(Gdx.files.internal("button.json"));
        
        // Arka plani sike sike yukle oç!
        backgroundTexture = new Texture(Gdx.files.internal("backgrounds/load game screen.png"));
        
        saveSlots = new Array<>();
        loadSaveFiles();
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
    // 1. Arka Plan
        Image backgroundImage = new Image(backgroundTexture);
        backgroundImage.setFillParent(true);
        stage.addActor(backgroundImage);

    // 2. İstatistikler (Sol altta mermi gibi kalıyorlar, dokunmadım!)
        Table statsTable = new Table();
        stabilityLabel = new Label("Stability: 85%", localSkin);
        playTimeLabel = new Label("Time: 12h 40m", localSkin);
        statsTable.add(playTimeLabel).padLeft(85).padBottom(45); 
        statsTable.add(stabilityLabel).padLeft(165).padBottom(45);
        statsTable.setFillParent(true);
        statsTable.bottom().left();
        stage.addActor(statsTable);

    // --- 3. SAĞ TARAF: Butonlar (MANUEL KOORDİNAT - NOKTA ATIŞI) ---
        loadSelectedBtn = new AnimatedMenuButton("LOAD", localSkin);
        deleteBtn = new AnimatedMenuButton("DELETE", localSkin);
        backBtn = new AnimatedMenuButton("BACK TO MAIN MENU", localSkin);

        float btnWidth = 350f;
        float btnHeight = 65f;
    
    // KRİTİK OÇ'LUK (Hata) DÜZELTME:
    // Gdx.graphics.getWidth() bazen oç'luk yapar, stage genişliğini sike sike (nizami) kullanalım.
        float sWidth = stage.getViewport().getWorldWidth();
        float sHeight = stage.getViewport().getWorldHeight();


        float posX = sWidth - btnWidth - 60f; 

        backBtn.setSize(btnWidth, btnHeight);
        backBtn.setPosition(posX, (sHeight / 2) - 100f);

        deleteBtn.setSize(btnWidth, btnHeight);
        deleteBtn.setPosition(posX, (sHeight / 2) - 25f);

        loadSelectedBtn.setSize(btnWidth, btnHeight);
        loadSelectedBtn.setPosition(posX, (sHeight / 2) + 50f);

        stage.addActor(loadSelectedBtn);
        stage.addActor(deleteBtn);
        stage.addActor(backBtn);
    }

    @Override
    public void addListeners() {
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onBackClicked();
            }
        });

        loadSelectedBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (selectedSlot != null) {
                    System.out.println("Loading save: " + selectedSlot.getSaveName());
                }
            }
        });

        for (final SaveSlotPanel slot : saveSlots) {
            slot.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    selectedSlot = slot;
                    updatePreview(slot.getMap());
                }
            });
        }
    }

    public void loadSaveFiles() {
        // To be implemented
    }

    public void updatePreview(GameMap map) {
        if (map != null) {
            uploadTexture(map);
            previewImage.setDrawable(new TextureRegionDrawable(previewTexture));
            stabilityLabel.setText("Stability: 85%");
            playTimeLabel.setText("Time: 12h 40m");
        }
    }

    public void uploadTexture(GameMap map) {
        if (previewTexture != null) previewTexture.dispose();
        previewTexture = new Texture(Gdx.files.internal("maps/" + map.getName() + ".png"));
    }

    public void onBackClicked() {
        game.setScreen(new MainMenuScreen(game));
    }

    @Override
    public void dispose() {
        super.dispose();
        // Bellek temizligi sike sike (nizami)!
        if (previewTexture != null) previewTexture.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose(); // Unutma oç!
        if (localSkin != null) localSkin.dispose();
    }
}