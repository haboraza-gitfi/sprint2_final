package com.mygdx.game.screens;

import static com.mygdx.game.MyGdxGame.SCR_HEIGHT;
import static com.mygdx.game.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.game.MyGdxGame;
import com.mygdx.game.components.MovingBackground;
import com.mygdx.game.components.PointCounter;
import com.mygdx.game.components.TextButton;

public class ScreenRestart implements Screen {

    private final MyGdxGame myGdxGame;
    private final TextButton buttonRestart;
    private final TextButton buttonMenu;
    private MovingBackground background;
    private PointCounter pointCounter;
    public int gamePoints;

    private BitmapFont bestScoreFont;
    private int bestScore;

    public ScreenRestart(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        buttonRestart = new TextButton(SCR_WIDTH / 2 - 235, SCR_HEIGHT / 2 + 70, "Restart");
        buttonMenu = new TextButton(SCR_WIDTH / 2 - 235, SCR_HEIGHT / 2 - 240, "Menu");
        background = new MovingBackground("backgrounds/restart_bg.png");

        pointCounter = new PointCounter(200, SCR_HEIGHT / 2 + 85);

        bestScoreFont = new BitmapFont();
        bestScoreFont.getData().setScale(2.5f);
        bestScoreFont.setColor(Color.YELLOW);
    }

    @Override
    public void show() {
        bestScore = myGdxGame.getBestScore();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        buttonMenu.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);

        bestScoreFont.draw(myGdxGame.batch, "Best: " + bestScore, 200, SCR_HEIGHT / 2 + 30);

        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (buttonRestart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }

            if (buttonMenu.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            }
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
        pointCounter.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        background.dispose();
        bestScoreFont.dispose();
    }
}
