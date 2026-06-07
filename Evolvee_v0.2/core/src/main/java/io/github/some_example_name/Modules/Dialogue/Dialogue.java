package io.github.some_example_name.Modules.Dialogue;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Dialogue {
    private final BitmapFont font;
    private int visible_characters = 0;
    private float time_offset = 0.1f; 
    private ShapeRenderer shapeRenderer;
    public Dialogue() {
        this.font = new BitmapFont();
        font.getData().setScale(2f);
        this.shapeRenderer = new ShapeRenderer();
    }
    
    public void draw(String text, SpriteBatch batch, Texture background) {
        if (text.contains("!!!")){
            text = text.replace("!!!", "");
            time_offset = 0.2f;
        }else {
            time_offset = 0.1f;
        }
        String visible_text = text.substring(0, Math.min(visible_characters, text.length()));
        drawTextBox();
        batch.begin();

        batch.draw(background, 0, 100, Gdx.graphics.getWidth(), Gdx.graphics.getHeight() - 100);
        
        font.draw(batch, visible_text, 10, 90);
        batch.end();
        // uso Thread.sleep che come time.sleep blocca il programma per (x millisecondi)
        try {  
            Thread.sleep((long)(time_offset * 1000)); 
        } catch (InterruptedException e) {
        }
        visible_characters++;
    }

    public void draw(String text, SpriteBatch batch) {
        if (text.contains("!!!")){
            text = text.replace("!!!", "");
            time_offset = 0.2f;
        }else {
            time_offset = 0.1f;
        }
        String visible_text = text.substring(0, Math.min(visible_characters, text.length()));
        drawTextBox();
        batch.begin();
        font.draw(batch, visible_text, 10, 90);
        batch.end();
        // uso Thread.sleep che come time.sleep blocca il programma per (x millisecondi)
        try {  
            Thread.sleep((long)(time_offset * 1000)); 
        } catch (InterruptedException e) {
        }
        visible_characters++;
    }

    public void drawTextBox() {
        // disegna un rettangolo nero in basso allo schermo
        // con un bordo bianco
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.rect(0, 0, Gdx.graphics.getWidth(), 100);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(0, 0, Gdx.graphics.getWidth(), 5);
        shapeRenderer.rect(0, 95, Gdx.graphics.getWidth(), 5);
        shapeRenderer.rect(0, 0, 5, 100);
        shapeRenderer.rect(Gdx.graphics.getWidth() - 5, 0, 5, 100);
        shapeRenderer.end();
    }

    public void reset() {
        visible_characters = 0;
        time_offset = 0.1f;
    }
    public void dispose() {
        font.dispose();
        shapeRenderer.dispose();
    }
}
