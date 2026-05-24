package io.github.ctorressoftware;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import java.awt.*;

public class Ball {
    int x;
    int y;
    int size;
    int xSpeed;
    int ySpeed;

    public Ball(int x, int y, int size, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    public void update() {
        x += xSpeed;
        y += ySpeed;
        if (x < size || x > Gdx.graphics.getWidth() - size) {
            xSpeed = -xSpeed;
        }
        if (y > Gdx.graphics.getHeight() - size) {
            ySpeed = -ySpeed;
        }

        if (y <= size) {
            Gdx.app.log("RESULT", "You lose!");
            Gdx.app.exit();
        }
    }

    public void checkCollision(Paddle paddle) {
        if(collidesWith(paddle)){
            ySpeed = -ySpeed;
        }
    }

    public void checkCollision(Block block) {
        if(collidesWith(block)){
            ySpeed = - ySpeed;
            block.destroyed = true;
        }
    }

    private boolean collidesWith(Paddle paddle) {
        float paddleX1 = paddle.x;
        float paddleX2 = paddle.x + paddle.width;
        float paddleY = paddle.y + paddle.height;
        return x >= paddleX1 && x <= paddleX2 && paddleY == (y - size);
    }

    private boolean collidesWith(Block block) {
        float blockX1 = block.x;
        float blockX2 = block.x + block.width;
        float blockY = block.y - block.height;
        return x >= blockX1 && x <= blockX2 && blockY == (y - size);
    }

    public void draw(ShapeRenderer shape) {
        shape.circle(x, y, size);
    }
}
