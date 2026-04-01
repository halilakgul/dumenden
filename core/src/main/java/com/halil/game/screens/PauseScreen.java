public class PauseScreen extends BaseScreen {

    private AnimatedMenuButton returnToGameBtn;
    private AnimatedMenuButton saveGameBtn;
    private AnimatedMenuButton loadGameBtn;
    private AnimatedMenuButton mainMenuBtn;
    private AnimatedMenuButton exitToDesktop;

    private SettingsPanel settingsPanel;

    private boolean isBlurred = true;

    private Table menuTable;

    PauseScreen(GameManager game) {
        super(game);
        Gdx.input.setInputProcessor(stage);
        
    }

    public void buildLayout() {

    }

    public void addListeners() {
        returnToGameBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                game.navigateTo(ScreenTypes.MAIN_GAME);
            }
        });

        saveGameBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                game.triggerManualSave();
            }
        });

        settingsBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                settingsPanel.toggle();
            }
        });


        mainMenuBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                game.navigateTo(ScreenTypes.MAIN_MENU);
            }
        });
    }

    public void onReturnClicked() {

    }

    public void onSettingsClicked() {

    }

    public void applyBlurEffect() {

    }

}
