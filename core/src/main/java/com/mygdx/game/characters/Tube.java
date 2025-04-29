package com.mygdx.game.characters;

import static com.mygdx.game.MyGdxGame.SCR_HEIGHT;
import static com.mygdx.game.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {

    private final Texture textureUpperTube;
    private final Texture textureDownTube;
    private final int distanceBetweenTubes;
    private int gapY;
    private int gapHeight = 600;
    private final int padding = 100;
    private int x;
    private int width, height;
    private Random random;
    private int speed;
    private boolean isPointReceived;


    public Tube(int tubeCount, int tubeIdx) {

        this.textureUpperTube = new Texture("tubes/tube_flipped.png");
        this.textureDownTube = new Texture("tubes/tube.png");
        this.width = textureDownTube.getWidth();
        this.height = textureDownTube.getHeight();
        this.speed = 5;

        random = new Random();
        this.gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;
        isPointReceived = false;
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public boolean isPointReceived() {
        return isPointReceived;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }

    public boolean isHit(Bird bird) {

        // down tube collision
        if (bird.getY() <= gapY - gapHeight / 2 && bird.getX() + bird.getBirdWidth() >= x && bird.getX() <= x)
            return true;
        // upper tube collision
        if (bird.getY() + bird.getBirdHeight() >= gapY + gapHeight / 2 && bird.getX() + bird.getBirdWidth() >= x && bird.getX() <= x)
            return true;

        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return bird.getX() >= x - speed * 2 + width && !isPointReceived;
    }
}
