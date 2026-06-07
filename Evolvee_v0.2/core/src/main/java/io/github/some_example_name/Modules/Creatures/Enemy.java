package io.github.some_example_name.Modules.Creatures;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Enemy implements Creature {
    private final String name;
    private int health; 
    private final int attack;
    private final int maxHealth;
    private final Texture sprite;
    private final ShapeRenderer shapeRenderer;
    private final float edgeMargin = 40f;
    private final float spriteWidth = 200f;
    private final float spriteHeight = 200f;
    private final float spriteY = 140f;
    private final float barWidth = 240f;
    private final float barHeight = 18f;

    public Enemy(String name, int health, int attack) {
        this(name, health, health, attack);
    }

    public Enemy(String name, int maxHealth, int currentHealth, int attack) {
        this.name = name;
        this.health = Math.max(0, Math.min(currentHealth, maxHealth));
        this.attack = attack;
        this.maxHealth = maxHealth;
        this.sprite = new Texture(Gdx.files.internal(name + ".png"));
        this.shapeRenderer = new ShapeRenderer();
    }

    @Override
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }

    @Override
    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    @Override
    public void show(Batch batch) {
        float x = Gdx.graphics.getWidth() - spriteWidth - edgeMargin;
        batch.begin();
        batch.draw(sprite, x, spriteY, spriteWidth, spriteHeight);
        batch.end();
        drawHealthBar();
    }

    @Override
    public void drawHealthBar() {
        // disegna una barra della salute sopra il nemico
        float healthPercentage = (float) health / maxHealth;
        float x = Gdx.graphics.getWidth() - barWidth - edgeMargin;
        float y = spriteY + spriteHeight + 18f;
        // disegna il bordo della barra
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(x - 2, y - 2, barWidth + 4, barHeight + 4);
        // disegna la barra della salute
        shapeRenderer.setColor(Color.ORANGE);
        shapeRenderer.rect(x, y, barWidth * healthPercentage, barHeight);
        shapeRenderer.end();
    }

    @Override
    public void dispose() {
        sprite.dispose();
        shapeRenderer.dispose();
    }


    // getters
    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public int getAttack() {
        return attack;
    }

    @Override
    public int getMaxHealth() {
        return maxHealth;
    }
}