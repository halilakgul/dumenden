package com.nationarchitect.game.modules;

import com.badlogic.gdx.math.Rectangle;

public class Region {
    private int id;
    private String name;
    private Rectangle bounds; // harita üzerindeki tıklanabilir alan

    // Regional data değerleri (0-100)
    private float population;
    private float security;
    private float industry;
    private float health;
    private float education;
    private float happiness;

    public Region(int id, String name, float x, float y, float width, float height) {
        this.id = id;
        this.name = name;
        this.bounds = new Rectangle(x, y, width, height);
        // Başlangıç değerleri
        this.population = 50f;
        this.security   = 50f;
        this.industry   = 50f;
        this.health     = 50f;
        this.education  = 50f;
        this.happiness  = 50f;
    }

    public boolean contains(float x, float y) {
        return bounds.contains(x, y);
    }

    // Getters & Setters
    public int getId()           { return id; }
    public String getName()      { return name; }
    public Rectangle getBounds() { return bounds; }
    public float getPopulation() { return population; }
    public float getSecurity()   { return security; }
    public float getIndustry()   { return industry; }
    public float getHealth()     { return health; }
    public float getEducation()  { return education; }
    public float getHappiness()  { return happiness; }

    public void setPopulation(float v) { population = v; }
    public void setSecurity(float v)   { security = v; }
    public void setIndustry(float v)   { industry = v; }
    public void setHealth(float v)     { health = v; }
    public void setEducation(float v)  { education = v; }
    public void setHappiness(float v)  { happiness = v; }
}
