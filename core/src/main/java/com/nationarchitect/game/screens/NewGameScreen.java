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
import com.nationarchitect.game.ui.AnimatedMenuButton;
import com.nationarchitect.game.ui.ChangeableButton;

public class NewGameScreen extends BaseScreen {

    private ChangeableButton mapSelector;
    private TextField nicknameField;
    private AnimatedMenuButton initGovernanceBtn;
    private AnimatedMenuButton backBtn;
    private GameMap currentMap;
    private Skin localSkin;

    private Texture backgroundTexture;
    private Texture mapPreviewTexture;
    private Image mapPreviewImage;
    private Label titleLabel;
    private ProgressBar oreBar, fossilBar, agriBar, forestBar, waterBar, renewableBar;

    public NewGameScreen(Main game) {
        super(game);
        localSkin = new Skin(Gdx.files.internal("button1.json"), new com.badlogic.gdx.graphics.g2d.TextureAtlas(Gdx.files.internal("button1.atlas")));
        backgroundTexture = new Texture(Gdx.files.internal("backgrounds/new game screen.png"));
        mapPreviewTexture = new Texture(Gdx.files.internal("map/turkeyRegion.png"));
        buildLayout();
        addListeners();
    }

    @Override
    public void buildLayout() {
        stage.clear();

        Image bg = new Image(backgroundTexture);
        bg.setFillParent(true);
        stage.addActor(bg);

        Table root = new Table();
        root.setFillParent(true);
        root.pad(40);
        root.top().left();
        stage.addActor(root);

        // SOL SÜTUN
        Table leftColumn = new Table();
        leftColumn.top().left();

        titleLabel = makeLabel("NEW GAME", 0x00E5FFFF, 2.5f);
        leftColumn.add(titleLabel).left().padBottom(20).row();

        mapPreviewImage = new Image(mapPreviewTexture);
        leftColumn.add(mapPreviewImage).size(500, 250).left().padBottom(16).row();

        mapSelector = new ChangeableButton(localSkin);
        mapSelector.addOption("map1");
        mapSelector.addOption("map2");
        leftColumn.add(mapSelector).width(300).height(50).left().row();

        // SAĞ SÜTUN
        Table rightColumn = new Table();
        rightColumn.top().right();

        TextField.TextFieldStyle tfStyle = new TextField.TextFieldStyle();
        tfStyle.font = localSkin.getFont("default-font");
        tfStyle.fontColor = new Color(0x00E5FFFF);
        tfStyle.messageFontColor = new Color(0x888888FF);
        tfStyle.background = localSkin.getDrawable("button");

        nicknameField = new TextField("", tfStyle);
        nicknameField.setMessageText("Enter Nation Name...");
        rightColumn.add(nicknameField).width(480).height(50).padBottom(20).row();

        Table nationalDataBox = buildNationalDataBox();
        rightColumn.add(nationalDataBox).width(480).padBottom(20).row();

        // ALT BUTONLAR
        Table bottomButtons = new Table();
        backBtn = new AnimatedMenuButton("EXIT TO MENU", localSkin);
        initGovernanceBtn = new AnimatedMenuButton("INITILIZE GOVERNANCE", localSkin);
        bottomButtons.add(backBtn).size(220, 60).padRight(20);
        bottomButtons.add(initGovernanceBtn).size(340, 60);

        // ROOT
        root.add(leftColumn).expandX().fillX().top().left().padRight(60);
        root.add(rightColumn).width(500).top().right();
        root.row();
        root.add(bottomButtons).colspan(2).center().padTop(30);
    }

    private Table buildNationalDataBox() {
        Table box = new Table();
        box.pad(24);
        box.setBackground(makeBorderDrawable(0x00E5FF55, 0x0A1A2FCC));

        Label title = makeLabel("NATIONAL DATA", 0x00E5FFFF, 1.6f);
        box.add(title).left().padBottom(20).row();

        oreBar       = addResourceRow(box, "ORE",              0.55f);
        fossilBar    = addResourceRow(box, "FOSSIL FUELS",     0.70f);
        agriBar      = addResourceRow(box, "AGRICULTURE",      0.60f);
        forestBar    = addResourceRow(box, "FOREST",           0.20f);
        waterBar     = addResourceRow(box, "WATER",            0.80f);
        renewableBar = addResourceRow(box, "RENEWABLE ENERGY", 0.40f);

        return box;
    }

    private ProgressBar addResourceRow(Table parent, String name, float value) {
        Label lbl = makeLabel(name, 0xCCCCCCFF, 1.0f);
        ProgressBar bar = new ProgressBar(0f, 1f, 0.01f, false, makeProgressBarStyle());
        bar.setValue(value);

        parent.add(lbl).left().width(180).padBottom(12);
        parent.add(bar).width(180).height(26).padBottom(12).row();

        return bar;
    }

    private ProgressBar.ProgressBarStyle makeProgressBarStyle() {
        Pixmap bgPix = new Pixmap(1, 26, Pixmap.Format.RGBA8888);
        bgPix.setColor(new Color(0.15f, 0.25f, 0.2f, 1f));
        bgPix.fill();
        TextureRegionDrawable bg = new TextureRegionDrawable(new TextureRegion(new Texture(bgPix)));
        bgPix.dispose();

        Pixmap fillPix = new Pixmap(1, 26, Pixmap.Format.RGBA8888);
        fillPix.setColor(new Color(0.2f, 0.85f, 0.3f, 1f));
        fillPix.fill();
        TextureRegionDrawable fill = new TextureRegionDrawable(new TextureRegion(new Texture(fillPix)));
        fillPix.dispose();

        ProgressBar.ProgressBarStyle style = new ProgressBar.ProgressBarStyle();
        style.background = bg;
        style.knobBefore = fill;
        return style;
    }

    private TextureRegionDrawable makeBorderDrawable(int borderColorHex, int bgColorHex) {
        int w = 480, h = 480;
        Pixmap pix = new Pixmap(w, h, Pixmap.Format.RGBA8888);

        pix.setColor(new Color(bgColorHex));
        pix.fill();

        pix.setColor(new Color(borderColorHex));
        pix.drawRectangle(0, 0, w, h);
        pix.drawRectangle(1, 1, w - 2, h - 2);

        TextureRegionDrawable d = new TextureRegionDrawable(new TextureRegion(new Texture(pix)));
        pix.dispose();
        return d;
    }

    private Label makeLabel(String text, int rgbaHex, float fontScale) {
        Label.LabelStyle style = new Label.LabelStyle();
        style.font = localSkin.getFont("default-font");
        style.fontColor = new Color(rgbaHex);
        Label lbl = new Label(text, style);
        lbl.setFontScale(fontScale);
        return lbl;
    }

    @Override
    public void addListeners() {
        backBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onBackClicked();
            }
        });

        initGovernanceBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onStartClicked();
            }
        });
    }

    public void updatePreview() {}
    public void syncRegionalData() {}

    public boolean validatePresidentName() {
        return nicknameField.getText() != null && nicknameField.getText().length() > 0;
    }

    public void onStartClicked() {
    Gdx.app.log("DEBUG", "Clicked! Name: " + nicknameField.getText());
    Gdx.app.log("DEBUG", "Valid: " + validatePresidentName());
    
    if (validatePresidentName()) {
        GameMap map = new GameMap("map1");
        Gdx.app.log("DEBUG", "Switching to GameScreen...");
        game.setScreen(new GameScreen(game, nicknameField.getText(), map));
    } else {
        Gdx.app.error("ERROR", "Please input a valid name.");
    }
}

    public void onBackClicked() {
        game.setScreen(new MainMenuScreen(game));
    }

    @Override
    public void dispose() {
        super.dispose();
        if (localSkin != null) localSkin.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
        if (mapPreviewTexture != null) mapPreviewTexture.dispose();
    }
}