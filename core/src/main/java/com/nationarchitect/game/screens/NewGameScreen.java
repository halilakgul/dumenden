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
    // Özel Değişkenler
    private ChangeableButton mapSelector;
    private TextField nicknameField;
    private AnimatedMenuButton initGovernanceBtn;
    private AnimatedMenuButton backBtn;
    private GameMap currentMap;
    
    // ASIL MERMI: Skin artik sike sike burada!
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

        // TextField oç'lugu icin default stil sike sike skin icinde olmali
        nicknameField = new TextField("", localSkin);
        nicknameField.setMessageText("Enter Nation Name...");

        // Butonlari localSkin ile sike sike (nizami) olustur
        backBtn = new AnimatedMenuButton("BACK", localSkin);
        initGovernanceBtn = new AnimatedMenuButton("INITIATE GOVERNANCE", localSkin);

        // Senin 116 satirlik layout dizilimlerin sike sike (nizami) buraya:
        root.add(nicknameField).width(400).padBottom(20).row();
        root.add(initGovernanceBtn).size(300, 60).pad(10).row();
        root.add(backBtn).size(200, 50).pad(10);
    }

    @Override
    public void addListeners() {
        // Geri donus mermisi
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onBackClicked();
            }
        });

        // Baslatma mermisi
        initGovernanceBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onStartClicked();
            }
        });
    }

    public void updatePreview() {
        // Harita onizleme mantigi sike sike buraya
    }

    public void syncRegionalData() {
        // Veri senkronizasyonu sike sike buraya
    }

    public boolean validatePresidentName() {
        return nicknameField.getText().length() > 0;
    }

    public void onStartClicked() {
        if(validatePresidentName()) {
            Gdx.app.log("GAME", "Nation Created: " + nicknameField.getText());
            // game.setScreen(new GameScreen(game)); // Sike sike oyuna baslar
        } else {
            Gdx.app.error("HATA", "Isim gir lan oç!");
        }
    }

    public void onBackClicked() {
        // Ana menuye mermi gibi don
        game.setScreen(new MainMenuScreen(game));
    }

    @Override
    public void dispose() {
        super.dispose();
        // Bellek temizligi sike sike (nizami)!
        if (localSkin != null) localSkin.dispose();
    }
}