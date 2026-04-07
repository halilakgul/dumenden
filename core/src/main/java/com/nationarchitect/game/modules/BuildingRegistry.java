package com.nationarchitect.game.modules;

import com.badlogic.gdx.utils.Array;

public class BuildingRegistry {

    private static Array<Building> educationBuildings;

    public static Array<Building> getEducationBuildings() {
        if (educationBuildings == null) {
            educationBuildings = new Array<>();
            educationBuildings.add(new Building(
                "Primary School",
                "buildings/educationbuildings/primary sc.png",
                50_000, 2_000,
                Building.Category.EDUCATION,
                +8f, 0f, +3f, 0f, 0f
            ));
            educationBuildings.add(new Building(
                "Middle School",
                "buildings/educationbuildings/middleschool.png",
                80_000, 3_500,
                Building.Category.EDUCATION,
                +12f, 0f, +4f, 0f, +2f
            ));
            educationBuildings.add(new Building(
                "High School",
                "buildings/educationbuildings/highschool.png",
                120_000, 5_000,
                Building.Category.EDUCATION,
                +16f, 0f, +5f, +2f, +4f
            ));
            educationBuildings.add(new Building(
                "Research Institute",
                "buildings/educationbuildings/research.jpeg",
                250_000, 12_000,
                Building.Category.EDUCATION,
                +20f, +3f, +6f, 0f, +10f
            ));
            educationBuildings.add(new Building(
                "University",
                "buildings/educationbuildings/universitty.jpeg",
                400_000, 18_000,
                Building.Category.EDUCATION,
                +25f, +5f, +10f, +3f, +15f
            ));
        }
        return educationBuildings;
    }
}