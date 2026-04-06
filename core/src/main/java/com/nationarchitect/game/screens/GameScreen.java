package com.nationarchitect.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.nationarchitect.game.Main;
import com.nationarchitect.game.modules.GameMap;
import com.nationarchitect.game.modules.Region;
import com.nationarchitect.game.ui.AnimatedMenuButton;
import com.nationarchitect.game.ui.RegionalDataPanel;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.InputListener;

public class GameScreen extends BaseScreen {

    private String nationName;
    private GameMap gameMap;
    private Skin localSkin;
    private Texture bgTexture;
    private Texture mapTexture;
    private Image mapImage;

    private RegionalDataPanel regionalDataPanel;

    private static final float MAP_X      = 0f;
    private static final float MAP_Y      = 0f;
    private static final float MAP_WIDTH  = WIDTH;
    private static final float MAP_HEIGHT = HEIGHT;

    public GameScreen(Main game, String nationName, GameMap gameMap) {
        super(game);
        this.nationName = nationName;
        this.gameMap = gameMap;
        localSkin = new Skin(Gdx.files.internal("button.json"));

        bgTexture = new Texture(Gdx.files.internal("backgrounds/new game screen.png"));

        if (Gdx.files.internal("map/turkeyRegion.png").exists()) {
            mapTexture = new Texture(Gdx.files.internal("map/turkeyRegion.png"));
        } else {
            mapTexture = new Texture(Gdx.files.internal("backgrounds/pause_frame.png"));
        }

        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        stage.clear();

        Image bg = new Image(bgTexture);
        bg.setFillParent(true);
        stage.addActor(bg);

        mapImage = new Image(mapTexture);
        mapImage.setBounds(MAP_X, MAP_Y, MAP_WIDTH, MAP_HEIGHT);
        stage.addActor(mapImage);

        buildRegionLabels();
        buildTopLeftBar();
        buildTopRightBar();
        buildBottomRightBar();
        buildTimeWidget();

        regionalDataPanel = new RegionalDataPanel(this);
        regionalDataPanel.buildLayout();
        regionalDataPanel.setPosition(WIDTH - 460f, HEIGHT / 2f - 290f);
        stage.addActor(regionalDataPanel);
    }

    private void buildRegionLabels() {
    Label.LabelStyle ls = new Label.LabelStyle();
    ls.font = localSkin.getFont("default-font");
    ls.fontColor = new Color(0x00E5FFFF);

    float[][] labelPositions = {
        {145f,  820f},
        {155f,  390f},   // Marmara        — sol orta
        {430f,  200f},   // Mediterranean  — alt orta sol
        {680f,  490f},   // Central Anatolia — merkez
        {750f,  870f},   // Black Sea      — üst orta
        {1300f, 490f},   // Eastern Anatolia — sağ orta
        {1200f,  210f},   // Southeastern Anatolia — alt orta sağ
    };

    for (int i = 0; i < gameMap.getRegions().size && i < labelPositions.length; i++) {
        Region r = gameMap.getRegions().get(i);
        Label lbl = new Label(r.getName(), ls);
        lbl.setFontScale(0.7f);
        lbl.setPosition(labelPositions[i][0], labelPositions[i][1]);
        stage.addActor(lbl);
    }
}

    private void buildTopLeftBar() {
        Table bar = new Table();
        bar.setBackground(makeBarBg());
        bar.pad(6);

        String[][] buttons = {
            {"POLICIES", "icons/policies.jpeg"},
            {"BUDGET",   "icons/budget.jpeg"},
            {"TAX",      "icons/tax.jpeg"},
            {"METRIC",   "icons/metric.jpeg"},
            {"ECONOMY",  "icons/economy.jpeg"}
        };

        for (String[] btn : buttons) {
            Table cell = new Table();
            cell.setBackground(makeBarBg());
            cell.pad(4);

            if (Gdx.files.internal(btn[1]).exists()) {
                Image icon = new Image(new Texture(Gdx.files.internal(btn[1])));
                cell.add(icon).size(36, 36).row();
            }

            Label.LabelStyle ls = new Label.LabelStyle();
            ls.font = localSkin.getFont("default-font");
            ls.fontColor = new Color(0x00E5FFFF);
            Label lbl = new Label(btn[0], ls);
            lbl.setFontScale(0.5f);
            cell.add(lbl);

            bar.add(cell).size(100, 70).padRight(4);
        }

        bar.pack();
        bar.setPosition(10f, HEIGHT - bar.getHeight() - 10f);
        stage.addActor(bar);
    }

    private void buildTopRightBar() {
        Table bar = new Table();
        bar.setBackground(makeBarBg());
        bar.pad(6);

        String[][] buttons = {
            {"SECURITY",       "icons/security.jpeg"},
            {"INDUSTRY",       "icons/economy.jpeg"},
            {"HEALTH",         "icons/metric.jpeg"},
            {"EDUCATION",      "icons/policies.jpeg"},
            {"TRANSPORT",      "icons/budget.jpeg"},
            {"INFRASTRUCTURE", "icons/tax.jpeg"}
        };

        for (String[] btn : buttons) {
            Table cell = new Table();
            cell.setBackground(makeBarBg());
            cell.pad(4);

            if (Gdx.files.internal(btn[1]).exists()) {
                Image icon = new Image(new Texture(Gdx.files.internal(btn[1])));
                cell.add(icon).size(36, 36).row();
            }

            Label.LabelStyle ls = new Label.LabelStyle();
            ls.font = localSkin.getFont("default-font");
            ls.fontColor = new Color(0x00E5FFFF);
            Label lbl = new Label(btn[0], ls);
            lbl.setFontScale(0.45f);
            cell.add(lbl);

            bar.add(cell).size(110, 70).padRight(4);
        }

        bar.pack();
        bar.setPosition(WIDTH / 2f, HEIGHT - bar.getHeight() - 10f);
        stage.addActor(bar);
    }

    private void buildBottomRightBar() {
        Table bar = new Table();
        bar.setBackground(makeBarBg());
        bar.pad(6);

        String[] labels = {"MAP MODE", "TERRAIN", "SECURITY", "INDUSTRY", "POPULATION", "EDUCATION", "HAPPINESS"};
        for (String label : labels) {
            AnimatedMenuButton btn = new AnimatedMenuButton(label, localSkin);
            bar.add(btn).size(110, 44).padRight(4);
        }

        bar.pack();
        bar.setPosition(WIDTH - bar.getWidth() - 10f, 10f);
        stage.addActor(bar);
    }

    private void buildTimeWidget() {
        Table widget = new Table();
        widget.setBackground(makeBarBg());
        widget.pad(10);

        Label.LabelStyle ls = new Label.LabelStyle();
        ls.font = localSkin.getFont("default-font");
        ls.fontColor = new Color(0x00E5FFFF);

        Label dateLabel = new Label("2/2026", ls);
        dateLabel.setFontScale(1.1f);

        AnimatedMenuButton resumeBtn = new AnimatedMenuButton("▶", localSkin);
        AnimatedMenuButton pauseBtn  = new AnimatedMenuButton("⏸", localSkin);
        AnimatedMenuButton slowBtn   = new AnimatedMenuButton("−", localSkin);
        AnimatedMenuButton speedBtn  = new AnimatedMenuButton("+", localSkin);

        widget.add(dateLabel).colspan(4).center().padBottom(8).row();
        widget.add(resumeBtn).size(44, 44).padRight(4);
        widget.add(pauseBtn).size(44, 44).padRight(4);
        widget.add(slowBtn).size(44, 44).padRight(4);
        widget.add(speedBtn).size(44, 44);

        widget.pack();
        widget.setPosition(10f, 10f);
        stage.addActor(widget);
    }

    @Override
    public void addListeners() {
        mapImage.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                float regionX = ((x - 60f) / MAP_WIDTH)  * 1300f;  
                float regionY = (y / MAP_HEIGHT) * 580f;

                Region clicked = gameMap.getRegionAt(regionX, regionY);
                if (clicked != null) {
                    regionalDataPanel.loadRegion(clicked);
                    regionalDataPanel.show();
                }
            }
            
        });

        stage.addListener(new com.badlogic.gdx.scenes.scene2d.InputListener() {
            @Override
            public boolean keyDown(com.badlogic.gdx.scenes.scene2d.InputEvent event, int keycode) {
                if (keycode == com.badlogic.gdx.Input.Keys.ESCAPE) {
                    game.setScreen(new PauseScreen(game, GameScreen.this));
                    return true;
                }
                return false;
            }
        });
    }


    @Override
    public Skin getSkin() { return localSkin; }

    private TextureRegionDrawable makeBarBg() {
        Pixmap pix = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pix.setColor(new Color(0.04f, 0.1f, 0.2f, 0.85f));
        pix.fill();
        TextureRegionDrawable d = new TextureRegionDrawable(new TextureRegion(new Texture(pix)));
        pix.dispose();
        return d;
    }

    @Override
    public void dispose() {
        super.dispose();
        if (localSkin != null) localSkin.dispose();
        if (bgTexture != null) bgTexture.dispose();
        if (mapTexture != null) mapTexture.dispose();
    }
    @Override
    public void show() {
        super.show();
        Gdx.input.setInputProcessor(stage);
    }
}