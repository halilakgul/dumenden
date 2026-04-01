package com.nationarchitect.game.modules;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
// import com.halil.game.models.Region; 

public abstract class GameMap {
    protected String mapName;
    protected Texture previewTexture;
    protected Texture backgroundTexture;
    // protected Array<Region> regions; 
    protected boolean isBlurred;
    // protected Region activeRegion;
    protected Texture lastSnapshot;
    protected Camera mapCamera;

    public GameMap(String mapName) {
        this.mapName = mapName;
        // this.regions = new Array<>();
        // this.mapButtons = new Array<>();
    }

    public abstract void prewatch();
    public abstract void loadMapData();


    public void renderMap(SpriteBatch batch) {
    }

    public void setBlur(boolean status) {
        this.isBlurred = status;
    }

    public Texture captureSnapshot() {
        return lastSnapshot;
    }

    public void onRegionClick(int id) {
    }

    public void addMapListeners() {
    }

    public void saveCurrentState() {
    }

    public String getMapName() {
        return mapName;
    }
    public String getName() {
        return mapName; 
}
}