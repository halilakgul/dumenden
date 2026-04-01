package com.nationarchitect.game.ui;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.nationarchitect.game.screens.BaseScreen;

public class SettingsPanel extends UIPanel {
    private Slider volumeSlider;
    private SelectBox<String> resolutionSelect;
    private CheckBox musicToggle;
    private CheckBox sfxToggle;
    private AnimatedMenuButton closeBtn;
    private AnimatedMenuButton applyBtn;

    public SettingsPanel(BaseScreen rootScreen) {
        super(rootScreen, "Settings");
        buildLayout();
    }

    public void buildLayout() {
        Skin skin = rootScreen.getSkin(); 
        volumeSlider = new Slider(0f, 1f, 0.1f, false, skin);
        resolutionSelect = new SelectBox<>(skin);
        resolutionSelect.setItems("1280x720", "1920x1080");
        musicToggle = new CheckBox(" Music", skin);
        sfxToggle = new CheckBox(" SFX", skin);
        closeBtn = new AnimatedMenuButton("Close", skin);
        applyBtn = new AnimatedMenuButton("Apply", skin);

        container.add(new Label("SETTINGS", skin)).colspan(2).pad(20);
        container.row();
        container.add(new Label("Volume", skin)).pad(10);
        container.add(volumeSlider).width(200);
        container.row();
        container.add(musicToggle).pad(10);
        container.add(sfxToggle).pad(10);
        container.row();
        container.add(applyBtn).pad(20);
        container.add(closeBtn).pad(20);
        addListeners();
    }

    private void addListeners() {
        closeBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                hide();
            }
        });

        applyBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                applySettings();
                hide();
            }
        });
    }

    public void applySettings() {
        float vol = volumeSlider.getValue();
        boolean music = musicToggle.isChecked();
        boolean sfx = sfxToggle.isChecked();
    }

    @Override
    public void refreshData() {
    }


    public AnimatedMenuButton getCloseBtn() { return closeBtn; }
    public AnimatedMenuButton getApplyBtn() { return applyBtn; }
}