package com.mygdx.game.screens;

import static com.mygdx.game.MyGdxGame.SCR_HEIGHT;
import static com.mygdx.game.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.game.MyGdxGame;
import com.mygdx.game.characters.Bird;
import com.mygdx.game.characters.Tube;
import com.mygdx.game.components.MovingBackground;
import com.mygdx.game.components.PointCounter;

public class ScreenGame implements Screen {

    private final MyGdxGame myGdxGame;
    private final int tubeCount = 3;
    private Bird bird;
    private int birdX = 0;
    private int birdY = 500;
    private int birdSpeed = 5;
    private Tube[] tubes;
    private boolean isGameOver;
    private int gamePoints;
    private PointCounter pointCounter;
    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;
    private MovingBackground background;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        this.bird = new Bird(birdX, birdY, birdSpeed);

        initTubes();

        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
        background = new MovingBackground("backgrounds/game_bg.png");
    }


    @Override
    public void show() {
        isGameOver = false;
        gamePoints = 0;
        bird.setY(SCR_HEIGHT / 2);
        initTubes();
    }

    private void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {
            bird.onClick();
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);

        bird.draw(myGdxGame.batch);


        for (Tube tube : tubes) {
            tube.move();
        }
        for (Tube tube : tubes) {
            tube.draw(myGdxGame.batch);
        }
        for (Tube tube : tubes) {
            tube.move();
            if (tube.isHit(bird)) {
                System.out.println("hit");
                isGameOver = true;
                System.out.println("tube.isPointReceived" + tube.isPointReceived());
            } else if (tube.needAddPoint(bird)) {
                gamePoints += 1;
                tube.setPointReceived();
                System.out.println("gamePoints: " + gamePoints);
                System.out.println("tube.isPointReceived" + tube.isPointReceived());
            }
        }
        if (!bird.isInField()) {
            System.out.println("not in field");
            isGameOver = true;
        }

        pointCounter.draw(myGdxGame.batch, gamePoints);

        if (isGameOver) {
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
        }

        myGdxGame.batch.end();

    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        bird.dispose();
        for (Tube tube : tubes) {
            tube.dispose();
        }
        pointCounter.dispose();
        background.dispose();
    }
}
