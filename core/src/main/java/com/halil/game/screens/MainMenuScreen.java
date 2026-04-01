public class MainMenuScreen extends BaseScreen {
    private AnimatedMenuButton newGameBtn;
    private AnimatedMenuButton loadGameBtn;
    private AnimatedMenuButton settingsBtn;
    private AnimatedMenuButton creditsBtn;
    private AnimatedMenuButton quitBtn;

    public MainMenuScreen(GameManager game) {
        super(game);
        Gdx.input.setInputProcessor(stage);
    }

    public void buildLayout() {

    }

    public void addListeners() {
        newGameBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                game.navigateTo(ScreenTypes.NEW_GAME);
            }
        });

        loadGameBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                game.navigateTo(ScreenTypes.LOAD_GAME);
            }
        });

        settingsBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                settingsPanel.toggle();
            }
        });

        settingsPanel.getApplyBtn().addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                settingsPanel.applySettings();
                settingsPanel.hide();
            }
        });

        settingsPanel.getCloseBtn().addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                settingsPanel.onBackClicked();
            }
        });

        creditsBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                game.navigateTo(ScreenTypes.CREDITS);
            }
        });

        exitBtn.addListener(new ClickListener() {
            public void clicked(InputEvent e, float x, float y) {
                Gdx.app.exit();
            }
        });
    }

}
