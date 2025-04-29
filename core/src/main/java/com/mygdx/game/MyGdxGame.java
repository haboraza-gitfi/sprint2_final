package com.mygdx.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Logger;
import com.mygdx.game.screens.ScreenGame;
import com.mygdx.game.screens.ScreenMenu;
import com.mygdx.game.screens.ScreenRestart;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */
public class MyGdxGame extends Game {

    public static int SCR_WIDTH;
    public static int SCR_HEIGHT;

    public SpriteBatch batch;
    public OrthographicCamera camera;
    public ScreenRestart screenRestart;
    public ScreenGame screenGame;
    public ScreenMenu screenMenu;


    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        SCR_WIDTH = Gdx.graphics.getWidth();
        SCR_HEIGHT = Gdx.graphics.getHeight();
        System.out.println("SCR_WIDTH: " + SCR_WIDTH);
        System.out.println("SCR_HEIGHT: " + SCR_HEIGHT);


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
