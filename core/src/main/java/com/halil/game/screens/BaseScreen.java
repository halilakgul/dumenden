
public abstract class BaseScreen implements Screen {

    protected static final float WIDTH  = 1920f;
    protected static final float HEIGHT = 1080f;

    protected GameManager game;

    protected Stage stage;

    protected Skin skin;

    protected OrthographicCamera camera;
   
    protected Viewport viewport;

    protected Array<UIPanel> panels;
    

}
