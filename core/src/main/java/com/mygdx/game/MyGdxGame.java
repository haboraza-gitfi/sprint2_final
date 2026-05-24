package com.mygdx.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.game.screens.ScreenGame;
import com.mygdx.game.screens.ScreenMenu;
import com.mygdx.game.screens.ScreenRestart;

public class MyGdxGame extends Game {

    public static int SCR_WIDTH;
    public static int SCR_HEIGHT;

    public SpriteBatch batch;
    public OrthographicCamera camera;
    public ScreenRestart screenRestart;
    public ScreenGame screenGame;
    public ScreenMenu screenMenu;

    private Preferences prefs;
    private static final String BEST_SCORE_KEY = "bestScore";

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        SCR_WIDTH = Gdx.graphics.getWidth();
        SCR_HEIGHT = Gdx.graphics.getHeight();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

        prefs = Gdx.app.getPreferences("mygame_settings");

        screenRestart = new ScreenRestart(this);
        screenGame = new ScreenGame(this);
        screenMenu = new ScreenMenu(this);

        setScreen(screenMenu);
    }

    public int getBestScore() {
        return prefs.getInteger(BEST_SCORE_KEY, 0);
    }

    public void updateBestScore(int currentScore) {
        int best = getBestScore();
        if (currentScore > best) {
            prefs.putInteger(BEST_SCORE_KEY, currentScore);
            prefs.flush();
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
