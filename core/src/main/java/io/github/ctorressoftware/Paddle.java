package io.github.ctorressoftware;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Paddle {
    float x;
    float y;
    int width;
    int height;

    public Paddle(float y, int width, int height) {
        this.y = y;
        this.width = width;
        this.height = height;
    }

    void update() {
        if (Gdx.input.getX() > Gdx.graphics.getWidth() - width) {
            x = Gdx.graphics.getWidth() - width;
        } else if (Gdx.input.getX() < 0) {
            x = 0;
        } else {
            x = Gdx.input.getX();
        }
    }

    public void draw(ShapeRenderer shape) {
        shape.rect(x, y, 100, 10);
    }
}
