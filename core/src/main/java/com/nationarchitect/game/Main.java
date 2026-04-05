package com.nationarchitect.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.nationarchitect.game.screens.PauseScreen;
import com.nationarchitect.game.screens.LoadGameScreen;
import com.nationarchitect.game.screens.MainMenuScreen;

public class Main extends Game {
    private SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        this.setScreen(new LoadGameScreen(this));
    }

    @Override
    public void render() {
        // Ekranı temizle ve render'ı tetikle
        com.badlogic.gdx.utils.ScreenUtils.clear(0, 0, 0, 1);
        super.render();
    }

    public SpriteBatch getBatch() { return batch; }

    @Override
    public void dispose() {
        if (screen != null) screen.hide();
        batch.dispose();
    }
}