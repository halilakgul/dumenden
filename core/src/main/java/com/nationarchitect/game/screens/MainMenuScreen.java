package com.nationarchitect.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.nationarchitect.game.Main;
import com.nationarchitect.game.ui.AnimatedMenuButton;

public class MainMenuScreen extends BaseScreen {
    protected AnimatedMenuButton newGameBtn;
    protected AnimatedMenuButton loadGameBtn;
    protected AnimatedMenuButton settingsBtn;
    protected AnimatedMenuButton creditsBtn;
    protected AnimatedMenuButton quitBtn;

    public MainMenuScreen(Main game) {
        super(game);
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        Table table = new Table();
        table.setFillParent(true); 
        stage.addActor(table);

        newGameBtn = new AnimatedMenuButton("YENI OYUN", skin);
        loadGameBtn = new AnimatedMenuButton("OYUN YUKLE", skin);
        settingsBtn = new AnimatedMenuButton("AYARLAR", skin);
        creditsBtn = new AnimatedMenuButton("YAPIMCILAR", skin);
        quitBtn = new AnimatedMenuButton("CIKIS", skin);

        table.add(newGameBtn).fillX().uniformX().pad(10);
        table.row(); 
        table.add(loadGameBtn).fillX().uniformX().pad(10);
        table.row();
        table.add(settingsBtn).fillX().uniformX().pad(10);
        table.row();
        table.add(creditsBtn).fillX().uniformX().pad(10);
        table.row();
        table.add(quitBtn).fillX().uniformX().pad(10);
    }

    @Override
    public void addListeners() {
        newGameBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // game.navigateTo(ScreenTypes.NEW_GAME); //gamemenager gerekli
            }
        });

        quitBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });
    }

    @Override
    public void render(float delta) {
        super.render(delta);
    }
}