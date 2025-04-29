package com.mygdx.game.characters;

import static com.mygdx.game.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {
    private int x, y;
    private int speed;
    private Texture texture;
    private int jumpHeight;
    private final int maxHeightOfJump = 200;
    private boolean jump;
    private int frameCounter;
    private int birdWidth, birdHeight;
    private final Texture[] framesArray = new Texture[]{
        new Texture("birdTiles/bird0.png"),
        new Texture("birdTiles/bird1.png"),
        new Texture("birdTiles/bird2.png"),
        new Texture("birdTiles/bird1.png"),
    };
    ;

    public Bird(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.frameCounter = 0;
        this.texture = framesArray[0];
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getBirdWidth() {
        return birdWidth;
    }

    public int getBirdHeight() {
        return birdHeight;
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }

    public void setY(int y) {
        this.y = y;
    }

    private void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    public boolean isInField() {
        if (y + birdHeight < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }

    public void draw(Batch batch) {
        fly();
        int frameMultiplier = 10;
        birdWidth = framesArray[frameCounter / frameMultiplier].getWidth();
        birdHeight = framesArray[frameCounter / frameMultiplier].getHeight();
        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, birdWidth, birdHeight);
        if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;
    }

    public void dispose() {
        texture.dispose();
    }
}
