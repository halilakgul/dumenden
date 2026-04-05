package com.nationarchitect.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.nationarchitect.game.Main;
import com.nationarchitect.game.ui.AnimatedMenuButton;

public class CreditsScreen extends BaseScreen {
    private Texture backgroundTexture;
    private Skin localSkin;
    private AnimatedMenuButton backBtn;

    public CreditsScreen(Main game) {
        super(game);
        // Skin ve dümenden PNG mermilerini sike sike yükle
        localSkin = new Skin(Gdx.files.internal("button.json")); 
        backgroundTexture = new Texture(Gdx.files.internal("backgrounds/credits_bg.png")); // Burayi ayarla oç!
        
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        // 1. Arka Plan
        Image bg = new Image(backgroundTexture);
        bg.setFillParent(true);
        stage.addActor(bg);

        // 2. Ana Tablo (Tam Orta İçin)
        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        // Yapanlar (a, b, c, d) sike sike alt alta diziliyor
        Label title = new Label("CREDITS", localSkin);
        Label devA = new Label("Developer A: Halil Akgul", localSkin);
        Label devB = new Label("Developer B: Bilkentli CS", localSkin);
        Label devC = new Label("Artist C: Figma Master", localSkin);
        Label devD = new Label("Music D: Tchaikovsky", localSkin);

        // Tabloya mermi gibi (nizami) ekle
        root.add(title).padBottom(50).row();
        root.add(devA).padBottom(10).row();
        root.add(devB).padBottom(10).row();
        root.add(devC).padBottom(10).row();
        root.add(devD).padBottom(50).row();

        // Geri Dönüş Butonu
        backBtn = new AnimatedMenuButton("BACK", localSkin);
        root.add(backBtn).size(200, 60);
    }

    @Override
    public void addListeners() {
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MainMenuScreen(game)); // Sike sike ana menüye dön
            }
        });
    }

    @Override
    public void dispose() {
        super.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
        if (localSkin != null) localSkin.dispose(); // RAM oç'luğu yapma!
    }
}