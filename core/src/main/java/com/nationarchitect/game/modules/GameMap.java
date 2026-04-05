package com.nationarchitect.game.modules;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

/**
 * GameMap is the core data and logic model for the game maps.
 * It handles asset loading, rendering, and state management.
 */
public class GameMap {
    protected String mapName;
    protected Texture previewTexture;
    protected Texture backgroundTexture;
    protected boolean isBlurred;
    protected Texture lastSnapshot;
    protected Camera mapCamera;
    
    // Future expansion for regional gameplay
    // protected Array<Region> regions; 

    public GameMap(String mapName) {
        this.mapName = mapName;
        this.isBlurred = false;
        // Pre-emptive loading or logic initialization
        loadMapData();
    }

    public void prewatch() {
        // Prepare the preview texture if it doesn't exist
        if (previewTexture == null) {
            String path = "maps/previews/" + mapName.toLowerCase() + "_preview.png";
            if (Gdx.files.internal(path).exists()) {
                previewTexture = new Texture(Gdx.files.internal(path));
            }
        }
        System.out.println("Preview prepared for: " + mapName);
    }

    public void loadMapData() {
        // Load the actual background texture for the gameplay
        String bgPath = "maps/backgrounds/" + mapName.toLowerCase() + "_bg.png";
        if (Gdx.files.internal(bgPath).exists()) {
            backgroundTexture = new Texture(Gdx.files.internal(bgPath));
        }
        System.out.println("Map data loaded for: " + mapName);
    }

    public void renderMap(SpriteBatch batch) {
        if (backgroundTexture != null) {
            // Draw the background at the origin
            batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        }
    }

    public void setBlur(boolean status) {
        this.isBlurred = status;
        // In a real scenario, you'd apply a shader here to the batch
        System.out.println("Blur status for " + mapName + ": " + status);
    }

    public Texture captureSnapshot() {
        // Logic to capture the current frame buffer would go here
        return lastSnapshot;
    }

    public void onRegionClick(int id) {
        System.out.println("Region " + id + " clicked on map: " + mapName);
    }

    public void addMapListeners() {
        // Input processing for map interactions (pan, zoom, click)
    }

    public void saveCurrentState() {
        // Serialize map progress to a save file
        System.out.println("Saving state for: " + mapName);
    }

    // Standard Getters
    public String getMapName() {
        return mapName;
    }

    public String getName() {
        return mapName; 
    }

    public Texture getPreviewTexture() {
        return previewTexture;
    }
}