package com.mygdx.game.screens;

import static com.mygdx.game.MyGdxGame.SCR_HEIGHT;
import static com.mygdx.game.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.Array;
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
    private boolean gameOverHandled;
    private int gamePoints;
    private PointCounter pointCounter;
    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;
    private MovingBackground background;


    private BitmapFont bestScoreFont;
    private int bestScore;


    private Array<FloatingText> floatingTexts;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        this.bird = new Bird(birdX, birdY, birdSpeed);

        initTubes();
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
        background = new MovingBackground("backgrounds/game_bg.png");

        bestScoreFont = new BitmapFont();
        bestScoreFont.getData().setScale(2.5f);
        bestScoreFont.setColor(Color.YELLOW);

        floatingTexts = new Array<>();
    }

    @Override
    public void show() {
        isGameOver = false;
        gameOverHandled = false;
        gamePoints = 0;
        bird.setY(SCR_HEIGHT / 2);
        floatingTexts.clear();
        initTubes();
        bestScore = myGdxGame.getBestScore();
    }

    private void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched() && !isGameOver) {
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
            if (tube.isHit(bird)) {
                isGameOver = true;
            } else if (tube.needAddPoint(bird)) {
                gamePoints += 1;
                tube.setPointReceived();

                floatingTexts.add(new FloatingText(
                    bird.getX() + bird.getBirdWidth() / 2f,
                    bird.getY() + bird.getBirdHeight() / 2f,
                    "+1"
                ));
            }
        }

        if (!bird.isInField()) {
            isGameOver = true;
        }

        for (int i = floatingTexts.size - 1; i >= 0; i--) {
            FloatingText ft = floatingTexts.get(i);
            ft.update(delta);
            ft.draw(myGdxGame.batch);
            if (ft.isExpired()) {
                floatingTexts.removeIndex(i);
            }
        }

        pointCounter.draw(myGdxGame.batch, gamePoints);

        // Отрисовка лучшего счёта
        bestScoreFont.draw(myGdxGame.batch, "Best: " + bestScore, 20, SCR_HEIGHT - 20);

        if (isGameOver && !gameOverHandled) {
            gameOverHandled = true;
            myGdxGame.updateBestScore(gamePoints);
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
        }

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        bird.dispose();
        for (Tube tube : tubes) {
            tube.dispose();
        }
        pointCounter.dispose();
        background.dispose();
        bestScoreFont.dispose();
        for (FloatingText ft : floatingTexts) {
            ft.dispose();
        }
    }

    private static class FloatingText {
        private float x, y;
        private String text;
        private float lifeTime;
        private BitmapFont font;

        public FloatingText(float x, float y, String text) {
            this.x = x;
            this.y = y;
            this.text = text;
            this.lifeTime = 0.8f; // секунд
            font = new BitmapFont();
            font.getData().setScale(2f);
            font.setColor(Color.GREEN);
        }

        public void update(float delta) {
            lifeTime -= delta;
            y += delta * 50; // поднимается вверх
        }

        public void draw(com.badlogic.gdx.graphics.g2d.Batch batch) {
            font.draw(batch, text, x, y);
        }

        public boolean isExpired() {
            return lifeTime <= 0;
        }

        public void dispose() {
            font.dispose();
        }
    }
}
