package com.nationarchitect.game.screens;

import com.badlogic.gdx.ScreenAdapter;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.Gdx;


public class fgdfds extends ScreenAdapter {
    // 1. Sadece değişkenleri tanımla (Bellekte yer açma, sadece isim ver)
    private Skin skin;
    private Stage stage;
    private Button button;

    public void show() {
        // 2. Objeleri metodun İÇİNDE oluştur (Initialization)
        // LibGDX hazır olduğunda burası tetiklenir.
        skin = new Skin(Gdx.files.internal("bv.json"));
        stage = new Stage(new ExtendViewport(1000, 300));

        // 3. Komutları burada çalıştır
        Gdx.input.setInputProcessor(stage);

        button = new Button(skin);
        Table table = new Table();
        table.setFillParent(true); 
         table.add(button).width(100).height(50);
         stage.addActor(table);
         stage.draw();
       
    }

    public void render(float delta) {
        // 4. Çizim işlemlerini burada yap
        stage.act(delta);
        stage.draw();
    }
}


