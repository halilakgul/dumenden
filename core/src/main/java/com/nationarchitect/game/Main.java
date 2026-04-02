package com.nationarchitect.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.nationarchitect.game.screens.MainMenuScreen;




public class Main extends ApplicationAdapter {
    private Stage stage;
    private Skin skin;
    private Table table;

    @Override
    public void create() {
        // 1. Sahneyi (Stage) ve Görünümü (Viewport) oluştur
        stage = new Stage(new ScreenViewport());
        
        // 2. Tıklamaları algılaması için Stage'i giriş işlemcisi yap
        Gdx.input.setInputProcessor(stage);

        
        Skin skin = new Skin(Gdx.files.internal("bv.json"));

        // 4. Tablo (Table) oluştur ve ekranı kaplamasını sağla
        table = new Table();
        table.setFillParent(true); 
        stage.addActor(table);

        // 5. Butonu oluştur ve tabloya ekle
        Button button = new Button( skin);
        // Butonu tablonun ortasına ekle
        table.add(button).width(200).height(100);
    }

    @Override
    public void render() {
        // Ekranı temizle (Siyah/Lacivert arka plan)
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        // 6. Stage içindeki bütün aktörleri (butonlar vb.) güncelle ve çiz
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        // Pencere boyutu değişince butonun yerinin kaymaması için
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
    }
}