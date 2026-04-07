package com.nationarchitect.game.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.nationarchitect.game.screens.BaseScreen;

import java.util.HashMap;

public class PoliciesPanel extends UIPanel {

    private Table infoTooltip;
    private Label infoLabel;
    private HashMap<String, Boolean> policyStates;
    private Texture frameTex;
    private TextureRegionDrawable cellBg;

    public PoliciesPanel(BaseScreen rootScreen) {
        super(rootScreen, "Policies");
        policyStates = new HashMap<>();
        policyStates.put("Free Transportation", false);
        policyStates.put("Government Transparency", false);
        policyStates.put("Freedom of the Press", false);
        policyStates.put("Labor Unions", false);
        
        // Hücre arka planını bir kez oluştur
        cellBg = makeDarkBg(0.02f, 0.08f, 0.15f, 0.6f);
    }

    @Override
    public void buildLayout() {
        Skin skin = rootScreen.getSkin();
        this.clear();

        // 1. Arka Plan Çerçevesi (Mevcut kod)
        if (Gdx.files.internal("backgrounds/pause frame.png").exists()) {
            frameTex = new Texture(Gdx.files.internal("backgrounds/pause frame.png"));
            this.setBackground(new TextureRegionDrawable(new TextureRegion(frameTex)));
        } else {
            // Eğer dosya yoksa düz renk yapalım ki panel görünür olsun
            this.setBackground(makeDarkBg(0.01f, 0.05f, 0.1f, 0.95f));
        }

        // Ana içerik tablosu
        Table content = new Table();
        content.top().left().pad(30); // Paneli kenarlardan biraz açtık

        // --- BAŞLIK BÖLÜMÜ ---
        Table header = new Table();
        Label titleLbl = new Label("POLICIES", skin);
        titleLbl.setFontScale(1.6f); // Başlığı biraz büyüttük
        titleLbl.setColor(new Color(0x00E5FFFF)); // Cyan rengi

        AnimatedMenuButton closeBtn = new AnimatedMenuButton("X", skin);
        closeBtn.addListener(new ClickListener() {
            @Override public void clicked(InputEvent e, float x, float y) { hide(); }
        });

        header.add(titleLbl).expandX().left();
        header.add(closeBtn).size(45); // Kapatma butonunu büyüttük
        content.add(header).fillX().padBottom(30).row(); // Alt boşluğu artırdık


        // --- POLİTİKALAR LİSTESİ ---
        
        // Kafana göre ikon path'leri ve etkiler
        addPolicyRow(content, "Free Transportation", "icons/policies/icon_transport.png", 
            "[green]+ Public Happiness (+15%)\n[green]+ Economy Movement (+5%)\n[red]- Monthly Budget (-2000$)", skin);
            
        addPolicyRow(content, "Government Transparency", "icons/policies/icon_transparency.png", 
            "[green]- Corruption (-25%)\n[green]+ International Trust (+10%)\n[red]- State Security (-10%)", skin);
            
        addPolicyRow(content, "Freedom of the Press", "icons/policies/icon_press.png", 
            "[green]+ Education Level (+10%)\n[green]+ Public Awareness (+15%)\n[red]- Government Control (-20%)", skin);
            
        addPolicyRow(content, "Labor Unions", "icons/policies/icon_unions.png", 
            "[green]+ Worker Happiness (+20%)\n[green]+ Minimum Wage Satisfaction\n[red]- Industrial Production (-10%)", skin);

        this.add(content).fill().expand();


        // --- BÜYÜTÜLMÜŞ TOOLTIP (EFEKT PANELİ) ---
        infoTooltip = new Table();
        // Daha belirgin bir arka plan
        infoTooltip.setBackground(makeDarkBg(0.0f, 0.02f, 0.05f, 0.95f)); 
        infoTooltip.pad(25); // İç boşluğu artırdık
        
        infoLabel = new Label("", skin);
        infoLabel.setFontScale(1.2f); // Yazıyı ciddi oranda büyüttük (1.2x)
        infoLabel.setWrap(false); // Yazıların alt alta düzgün görünmesi için wrap kapalı
        
        infoTooltip.add(infoLabel).left();
        infoTooltip.setVisible(false);
        
        // Tooltip'i panele ekle (en üst katman olarak)
        this.addActor(infoTooltip);
    }

    private void addPolicyRow(Table parent, final String name, String iconPath, final String effects, Skin skin) {
        Table row = new Table();
        row.setBackground(cellBg);
        row.pad(15); // Satır içi boşluğu artırdık

        // 1. İkon Bölümü (Sabit genişlik)
        Table iconCell = new Table();
        if (Gdx.files.internal(iconPath).exists()) {
            Image icon = new Image(new Texture(Gdx.files.internal(iconPath)));
            iconCell.add(icon).size(45, 45); // İkonları büyüttük
        } else {
            // İkon yoksa boşluk bırak ki yazılar hizalı kalsın
            iconCell.add().size(45, 45);
        }
        row.add(iconCell).padRight(20);

        // 2. Politika Adı (Sola hizalı, genişleyen)
        Label nameLbl = new Label(name, skin);
        nameLbl.setFontScale(1.1f); // Politika isimlerini biraz büyüttük
        row.add(nameLbl).expandX().left();

        // 3. Buton Bölümü (Sağa hizalı, sabit genişlik)
        final TextButton actionBtn = new TextButton(policyStates.get(name) ? "Cancel" : "Apply", skin);
        // Buton stilini metne göre renklendir (isteğe bağlı)
        updateButtonStyle(actionBtn, policyStates.get(name));
        
        actionBtn.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                boolean active = !policyStates.get(name);
                policyStates.put(name, active);
                actionBtn.setText(active ? "Cancel" : "Apply");
                updateButtonStyle(actionBtn, active);
                applyPolicyEffects(name, active);
            }

            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
                // Mouse koordinatlarını al
                showTooltip(effects, event.getStageX(), event.getStageY());
            }

            @Override
            public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
                infoTooltip.setVisible(false);
            }
        });

        row.add(actionBtn).size(130, 45).padLeft(20); // Butonu büyüttük

        parent.add(row).fillX().padBottom(12).row(); // Satırlar arası boşluğu artırdık
    }

    private void updateButtonStyle(TextButton btn, boolean isActive) {
        if (isActive) {
            btn.setColor(Color.RED); // İptal butonu kırmızımsı
        } else {
            btn.setColor(Color.GREEN); // Uygula butonu yeşilimsi
        }
    }

    private void showTooltip(String text, float stageX, float stageY) {
        infoLabel.setText(text);
        infoTooltip.pack(); // Boyutu içeriğe göre güncelle
        
        // Konumlandırma: Mouse imlecinin sağ alt çaprazına, 
        // imleci kapatmayacak şekilde daha uzağa koyuyoruz.
        float offsetX = 30f; 
        float offsetY = -20f; 
        
        // Stage koordinatlarını panel içi koordinatlara çevir
        float localX = stageX - this.getX() + offsetX;
        float localY = stageY - this.getY() + offsetY;
        
        // Tooltip'in panel dışına taşmasını engelle (basit kontrol)
        if (localX + infoTooltip.getWidth() > this.getWidth()) {
            localX = stageX - this.getX() - infoTooltip.getWidth() - offsetX; // Sola al
        }
        
        infoTooltip.setPosition(localX, localY);
        infoTooltip.setVisible(true);
        infoTooltip.toFront(); // En üste getir
    }

    private void applyPolicyEffects(String name, boolean active) {
        Gdx.app.log("Policy", name + " is now " + (active ? "Active" : "Inactive"));
        // rootScreen.refreshData(); // Gerekirse GameScreen'i güncelle
    }

    private TextureRegionDrawable makeDarkBg(float r, float g, float b, float a) {
        Pixmap pix = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pix.setColor(r, g, b, a);
        pix.fill();
        TextureRegionDrawable d = new TextureRegionDrawable(new TextureRegion(new Texture(pix)));
        pix.dispose();
        return d;
    }

    @Override
    public void refreshData() { }

    @Override
    public void dispose() { 
        if (frameTex != null) frameTex.dispose(); 
        // cellBg içindeki texture'ı dispose etmeye gerek yok, Pixmap'i ettik.
    }
}