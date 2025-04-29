package com.mygdx.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.game.screens.ScreenGame;
import com.mygdx.game.screens.ScreenMenu;
import com.mygdx.game.screens.ScreenRestart;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */
public class MyGdxGame extends Game {

    public static final int SCR_WIDTH = 2100;
    public static final int SCR_HEIGHT = 1080;

    public SpriteBatch batch;
    public OrthographicCamera camera;
    public ScreenRestart screenRestart;
    public ScreenGame screenGame;
    public ScreenMenu screenMenu;


    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

        screenRestart = new ScreenRestart(this);
        screenGame = new ScreenGame(this);
        screenMenu = new ScreenMenu(this);

        setScreen(screenMenu);
    }


    @Override
    public void dispose() {
        batch.dispose();
    }
}
