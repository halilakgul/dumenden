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
import com.nationarchitect.game.modules.MapModes;
import com.nationarchitect.game.modules.Region;
import com.nationarchitect.game.ui.AnimatedMenuButton;
import com.nationarchitect.game.ui.MetricsPanel;
import com.nationarchitect.game.ui.PoliciesPanel;
import com.nationarchitect.game.ui.RegionalDataPanel;

public class GameScreen extends BaseScreen {

    private String nationName;
    private GameMap gameMap;
    private Skin localSkin;
    private Texture bgTexture;
    private Texture mapTexture;
    private Image mapImage;
    private Image mapOverlay;
    private Texture overlayTexture;
    private MapModes currentMapMode = MapModes.DEFAULT;
    private Region selectedRegion;
    private PoliciesPanel policiesPanel;

    private RegionalDataPanel regionalDataPanel;
    private MetricsPanel metricsPanel;

    private static final float MAP_X      = 0f;
    private static final float MAP_Y      = 0f;
    private static final float MAP_WIDTH  = WIDTH;
    private static final float MAP_HEIGHT = HEIGHT;

    public GameScreen(Main game, String nationName, GameMap gameMap) {
        super(game);
        this.nationName = nationName;
        this.gameMap = gameMap;
        localSkin = new Skin(Gdx.files.internal("button1.json"),
                new com.badlogic.gdx.graphics.g2d.TextureAtlas(Gdx.files.internal("button1.atlas")));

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

        mapOverlay = new Image();
        mapOverlay.setBounds(MAP_X, MAP_Y, MAP_WIDTH, MAP_HEIGHT);
        mapOverlay.setVisible(false);
        mapOverlay.setTouchable(com.badlogic.gdx.scenes.scene2d.Touchable.disabled);
        stage.addActor(mapOverlay);

        buildRegionLabels();
        buildTopLeftBar();
        buildTopRightBar();
        buildBottomRightBar();
        buildTimeWidget();

        regionalDataPanel = new RegionalDataPanel(this);
        regionalDataPanel.buildLayout();
        regionalDataPanel.setPosition(WIDTH - 460f, HEIGHT / 2f - 290f);
        stage.addActor(regionalDataPanel);

        metricsPanel = new MetricsPanel(this);
        metricsPanel.buildLayout();
        float mpW = 800f, mpH = 980f;
        metricsPanel.setSize(mpW, mpH);
        metricsPanel.setPosition(WIDTH / 2f - mpW / 2f, HEIGHT / 2f - mpH / 2f);
        stage.addActor(metricsPanel);
        policiesPanel = new PoliciesPanel(this);
        policiesPanel.buildLayout();
        policiesPanel.setSize(500f, 600f); // Görseldeki orana göre boyut
        policiesPanel.setPosition(WIDTH / 2f - 250f, HEIGHT / 2f - 300f);
        stage.addActor(policiesPanel);
    }

    // --- MAP MODE MANTIĞI ---

    private void onMapModeClicked(MapModes mode) {
        if (mode == currentMapMode && mode != MapModes.DEFAULT) {
            mode = MapModes.DEFAULT;
        }
        currentMapMode = mode;

        mapOverlay.setVisible(false);
        if (overlayTexture != null) { 
            overlayTexture.dispose(); 
            overlayTexture = null; 
        }

        if (mode == MapModes.DEFAULT) return;

        if (!mode.isDynamic()) {
            String path = mode.getTexturePath();
            if (path != null && Gdx.files.internal(path).exists()) {
                overlayTexture = new Texture(Gdx.files.internal(path));
                mapOverlay.setDrawable(new TextureRegionDrawable(new TextureRegion(overlayTexture)));
                mapOverlay.setVisible(true);
            }
        } else {
            generateDynamicOverlay(mode);
        }
    }

    private void generateDynamicOverlay(MapModes mode) {
        Pixmap pixmap = new Pixmap((int)MAP_WIDTH, (int)MAP_HEIGHT, Pixmap.Format.RGBA8888);
        
        for (Region r : gameMap.getRegions()) {
            float value = 0;
            
            // Region.java içerisindeki güncel metot isimleri kullanıldı
            switch (mode) {
                case SECURITY:   value = r.getSecurity(); break;
                case HAPPINESS:  value = r.getHappiness(); break;
                case POPULATION: value = r.getPopulation(); break; 
                case EDUCATION:  value = r.getEducation(); break;
                case INDUSTRY:   value = r.getIndustry(); break;
                default: break;
            }

            // Değerleri 0-100 aralığından 0.0-1.0 aralığına normalize et
            float normValue = value / 100f;

            // Kırmızı (Kötü) -> Yeşil (İyi) geçişi
            Color regionColor = new Color(1f - normValue, normValue, 0.2f, 0.5f); 
            pixmap.setColor(regionColor);
            
            // Bölge koordinatlarına (merkezine) çizim yap
            float centerX = r.getBounds().x + (r.getBounds().width / 2f);
            float centerY = r.getBounds().y + (r.getBounds().height / 2f);
            
            // libGDX Pixmap koordinatları (Y-down) olduğu için HEIGHT - Y kullanılır
            pixmap.fillCircle((int)centerX, (int)(MAP_HEIGHT - centerY), 100); 
        }

        overlayTexture = new Texture(pixmap);
        mapOverlay.setDrawable(new TextureRegionDrawable(new TextureRegion(overlayTexture)));
        mapOverlay.setVisible(true);
        pixmap.dispose(); 
    }

    private void buildBottomRightBar() {
        Table bar = new Table();
        bar.setBackground(makeBarBg());
        bar.pad(6);

        Table defaultCell = makeMapModeCell(MapModes.DEFAULT);
        defaultCell.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) {
                onMapModeClicked(MapModes.DEFAULT);
            }
        });
        bar.add(defaultCell).size(110, 70).padRight(4);

        MapModes[] modes = {
            MapModes.TERRAIN, MapModes.SECURITY, MapModes.INDUSTRY,
            MapModes.POPULATION, MapModes.EDUCATION, MapModes.HAPPINESS
        };

        for (MapModes mode : modes) {
            Table cell = makeMapModeCell(mode);
            final MapModes m = mode;
            cell.addListener(new ClickListener() {
                @Override public void clicked(InputEvent e, float x, float y) {
                    onMapModeClicked(m);
                }
            });
            bar.add(cell).size(110, 70).padRight(4);
        }

        bar.pack();
        bar.setPosition(WIDTH - bar.getWidth() - 10f, 10f);
        stage.addActor(bar);
    }

    private Table makeMapModeCell(MapModes mode) {
        Table cell = new Table();
        cell.setBackground(makeBarBg());
        cell.pad(4);

        String iconPath = mode.getIconPath();
        if (iconPath != null && Gdx.files.internal(iconPath).exists()) {
            Image icon = new Image(new Texture(Gdx.files.internal(iconPath)));
            cell.add(icon).size(36, 36).row();
        } else {
            Label.LabelStyle ls = new Label.LabelStyle();
            ls.font = localSkin.getFont("default-font");
            ls.fontColor = new Color(0x00E5FFFF);
            Label arrow = new Label("→", ls);
            arrow.setFontScale(1.4f);
            cell.add(arrow).row();
        }

        Label.LabelStyle ls = new Label.LabelStyle();
        ls.font = localSkin.getFont("default-font");
        ls.fontColor = new Color(0x00E5FFFF);
        Label lbl = new Label(mode.getLabel(), ls);
        lbl.setFontScale(0.45f);
        cell.add(lbl);

        return cell;
    }

    private void buildRegionLabels() {
        Label.LabelStyle ls = new Label.LabelStyle();
        ls.font = localSkin.getFont("default-font");
        ls.fontColor = new Color(0x00E5FFFF);

        float[][] labelPositions = {
            {145f, 820f}, {155f, 390f}, {430f, 200f},
            {680f, 490f}, {750f, 870f}, {1300f, 490f}, {1200f, 210f},
        };

        for (int i = 0; i < gameMap.getRegions().size && i < labelPositions.length; i++) {
            Region r = gameMap.getRegions().get(i);
            Label lbl = new Label(r.getName(), ls);
            lbl.setFontScale(0.7f);
            lbl.setPosition(labelPositions[i][0], labelPositions[i][1]);
            stage.addActor(lbl);
        }
    }

    private Table makeIconCell(String label, String iconPath) {
        Table cell = new Table();
        cell.setBackground(makeBarBg());
        cell.pad(4);

        if (Gdx.files.internal(iconPath).exists()) {
            Image icon = new Image(new Texture(Gdx.files.internal(iconPath)));
            cell.add(icon).size(36, 36).row();
        }

        Label.LabelStyle ls = new Label.LabelStyle();
        ls.font = localSkin.getFont("default-font");
        ls.fontColor = new Color(0x00E5FFFF);
        Label lbl = new Label(label, ls);
        lbl.setFontScale(0.5f);
        cell.add(lbl);
        return cell;
    }

    private void buildTopLeftBar() {
        Table bar = new Table();
        bar.setBackground(makeBarBg());
        bar.pad(6);

        String[][] buttons = {
            {"POLICIES", "icons/policies_logo.png"},
            {"BUDGET",   "icons/budget_logo.png"},
            {"TAX",      "icons/tax_logo.png"},
            {"METRIC",   "icons/metric.jpeg"},
            {"ECONOMY",  "icons/economy_logo.png"}
        };

        for (String[] btn : buttons) {
            Table cell = makeIconCell(btn[0], btn[1]);
            final String lbl = btn[0];
            cell.addListener(new ClickListener() {
                @Override public void clicked(InputEvent e, float x, float y) {
                    onTopLeftClicked(lbl);
                }
            });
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
            {"SECURITY",       "icons/security_logo.png"},
            {"INDUSTRY",       "icons/industry_logo.png"},
            {"HEALTH SERVICES","icons/health_status.png"},
            {"EDUCATION",      "icons/education_logo.png"},
            {"TRANSPORT",      "icons/transport_logo.png"},
            {"INFRASTRUCTURE", "icons/infrastructure_logo.png"}
        };

        for (String[] btn : buttons) {
            Table cell = makeIconCell(btn[0], btn[1]);
            final String lbl = btn[0];
            cell.addListener(new ClickListener() {
                @Override public void clicked(InputEvent e, float x, float y) {
                    Gdx.app.log("GameScreen", lbl + " clicked");
                }
            });
            bar.add(cell).size(110, 70).padRight(4);
        }

        bar.pack();
        bar.setPosition(WIDTH / 2f, HEIGHT - bar.getHeight() - 10f);
        stage.addActor(bar);
    }

    private void onTopLeftClicked(String label) {
        if ("METRIC".equals(label)) {
            if (metricsPanel.isOpen()) metricsPanel.hide();
            else metricsPanel.show();
            } else if ("POLICIES".equals(label)) {
            if (policiesPanel.isOpen()) policiesPanel.hide();
            else policiesPanel.show();
        }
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
                // Tıklama koordinatlarını ölçeklendir
                float regionX = ((x - 60f) / MAP_WIDTH) * 1300f;
                float regionY = (y / MAP_HEIGHT) * 580f;

                Region clicked = gameMap.getRegionAt(regionX, regionY);
                if (clicked != null) {
                    selectedRegion = clicked;
                    regionalDataPanel.loadRegion(clicked);
                    regionalDataPanel.show();
                    if (metricsPanel.isOpen) metricsPanel.loadRegion(clicked);
                }
            }
        });
    }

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
        if (overlayTexture != null) overlayTexture.dispose();
    }

    @Override public void show() { super.show(); Gdx.input.setInputProcessor(stage); }
    @Override public Skin getSkin() { return localSkin; }
}