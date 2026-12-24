package io.studentlaptop.monsters;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import io.studentlaptop.monsters.save.SaveScratch;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture image;
    /*private FileHandle saveFile;
    private Json json;
    private Player player;*/

    @Override
    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");

        try {
            SaveScratch.main(); //TODO: fix StackOverflowError that occurs upon json serialization (writeString call in SaveScratch.java)

        } catch (StackOverflowError e) {
            e.printStackTrace();
        }
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        batch.begin();
        batch.draw(image, 140, 210);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
    }
}
