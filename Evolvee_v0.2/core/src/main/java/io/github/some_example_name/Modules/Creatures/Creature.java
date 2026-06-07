package io.github.some_example_name.Modules.Creatures;

import com.badlogic.gdx.graphics.g2d.Batch;

public interface Creature {

    void takeDamage(int damage);

    void heal(int amount);

    void show(Batch batch);
    
    void drawHealthBar();

    void dispose();


    // getters
    String getName();
    int getHealth();
    int getAttack();
    int getMaxHealth();


}