import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

public class SettingsPanel extends UIPanel {
    private Slider volumeSlider;
    private SelectBox<String> resolutionSelect;
    private CheckBox musicToggle;
    private CheckBox sfxToggle;
    private AnimatedMenuButton closeBtn;
    private AnimatedMenuButton applyBtn;
    private boolean isVisible = false;
    private NinePatchDrawable backgroundStyle;

    SettingsPanel(BaseScreen rootScreen) {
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

       

    }

    public void show() {
        super.show();
        isVisible = true;
    }

    public void hide() {
        super.hide();
        isVisible = false;
    }

    public void updateVolume(float val) {
        volumeSlider.setValue(val);
    }

    public void applySettings() {
        float vol = volumeSlider.getValue();
        boolean music = musicToggle.isChecked();
        boolean sfx = sfxToggle.isChecked();
    }

    public void onBackClicked() {
        hide();
    }

}
