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
        localSkin = new Skin(Gdx.files.internal("button.json")); 
        backgroundTexture = new Texture(Gdx.files.internal("backgrounds/main menu screen.png"));
        
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        Image bg = new Image(backgroundTexture);
        bg.setFillParent(true);
        stage.addActor(bg);

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Label title = new Label("CREDITS", localSkin);
        Label devA = new Label("Halil Akgul", localSkin);
        Label devB = new Label("Arda Aslan Kirdar", localSkin);
        Label devC = new Label("Selim Enes Sezer", localSkin);
        Label devD = new Label("Ilker Can Kaplan", localSkin);

        root.add(title).padBottom(50).row();
        root.add(devA).padBottom(10).row();
        root.add(devB).padBottom(10).row();
        root.add(devC).padBottom(10).row();
        root.add(devD).padBottom(50).row();

        backBtn = new AnimatedMenuButton("BACK", localSkin);
        root.add(backBtn).size(200, 60);
    }

    @Override
    public void addListeners() {
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MainMenuScreen(game)); 
            }
        });
    }

    @Override
    public void dispose() {
        super.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
        if (localSkin != null) localSkin.dispose(); 
    }
}