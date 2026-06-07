package io.github.some_example_name.Modules.MiniGames;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import io.github.some_example_name.Modules.Creatures.Player;

public class DodgeGame extends MiniGame {
	private final ShapeRenderer shapeRenderer;

	private float x01 = 0f;
	private boolean right = true;
	private float speed = 1.4f;
	private int missDmg = 10;

	private boolean done = false;
	private boolean success = false;

	public DodgeGame() {
		shapeRenderer = new ShapeRenderer();
	}

	public void play(Player player) {
		if (done) {
			return;
		}

		float dt = Gdx.graphics.getDeltaTime();
		update(dt);

		if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
			success = isInTheMiddle(x01);
			if (!success) {
				player.takeDamage(missDmg);
			}
			done = true;
			return;
		}

		DrawField();
	}

	private void update(float dt) {
		// Aggiorna la posizione in base al delta time e rimbalza ai bordi 0..1.
		if (dt <= 0f) {
			return;
		}
		if (speed < 0.05f) {
			speed = 0.05f;
		}

		float move = speed * dt;
		if (right) {
			x01 += move;
		} else {
			x01 -= move;
		}

		// Se raggiunge un bordo, blocca il valore al limite e inverte direzione.
		if (x01 >= 1f) {
			x01 = 1f;
			right = false;
		} else if (x01 <= 0f) {
			x01 = 0f;
			right = true;
		}
	}

	private boolean isInTheMiddle(float indicator) {
		return indicator >= 0.45f && indicator <= 0.55f;
	}

	@Override
	public void DrawField() {
		float boxW = Gdx.graphics.getWidth() - 10f;
		float boxH = 110f;
		float x = 5f;
		float y = 5f;
		float border = 3f;

		shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
		shapeRenderer.setColor(Color.BLACK);
		shapeRenderer.rect(x, y, boxW, boxH);
		shapeRenderer.setColor(Color.WHITE);
		shapeRenderer.rect(x, y, boxW, border);
		shapeRenderer.rect(x, y + boxH - border, boxW, border);
		shapeRenderer.rect(x, y, border, boxH);
		shapeRenderer.rect(x + boxW - border, y, border, boxH);

		float trackMargin = 28f;
		float trackX = x + trackMargin;
		float trackY = y + boxH / 2f - 6f;
		float trackW = boxW - trackMargin * 2f;
		float trackH = 12f;

		float safeLeft = trackX + trackW * 0.45f;
		float safeRight = trackX + trackW * 0.55f;

		shapeRenderer.setColor(Color.WHITE);
		shapeRenderer.rect(trackX, trackY, trackW, border);
		shapeRenderer.rect(trackX, trackY + trackH - border, trackW, border);
		shapeRenderer.rect(trackX, trackY, border, trackH);
		shapeRenderer.rect(trackX + trackW - border, trackY, border, trackH);
		shapeRenderer.rect(safeLeft - 1f, trackY - 8f, 2f, trackH + 16f);
		shapeRenderer.rect(safeRight - 1f, trackY - 8f, 2f, trackH + 16f);
		shapeRenderer.end();


		float indicatorX = trackX + trackW * x01;
		float indicatorW = 10f;
		float indicatorH = trackH + 14f;
		float indicatorY = trackY - 7f;

		shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
		shapeRenderer.setColor(Color.WHITE);
		shapeRenderer.rect(indicatorX - indicatorW / 2f, indicatorY, indicatorW, indicatorH);
		shapeRenderer.end();
	}

	public void setDamageOnMiss(int damageOnMiss) {
		this.missDmg = damageOnMiss;
	}

	public boolean isDone() {
		return done;
	}

	public boolean isHit() {
		return !success;
	}

	public void reset() {
        
		x01 = 0f;
		right = true;
		done = false;
		success = false;
	}

	public void dispose() {
		shapeRenderer.dispose();
	}
}
