package net.lenni0451.games;

import net.lenni0451.games.nutshooter.GameMenu;
import net.lenni0451.games.nutshooter.GameOverMenu;
import net.lenni0451.games.nutshooter.MainMenu;
import net.lenni0451.rivet.Rivet;
import net.lenni0451.rivet.backend.AssetLoader;
import net.lenni0451.rivet.backend.awt.AWTApplication;
import net.lenni0451.rivet.backend.awt.text.AWTFont;
import net.lenni0451.rivet.backend.text.Font;

public class Main extends AWTApplication {

    public static void main(String[] args) {
        new Main().run();
    }


    public Main() {
        super("Games", 600, 700);
    }

    @Override
    public Font createFont(final AssetLoader assetLoader) {
        return new AWTFont(new java.awt.Font(null));
    }

    @Override
    public void init(final Rivet rivet) {
        this.openMainMenu();
    }

    private void openMainMenu() {
        this.rivet().root().clear();
        this.rivet().root().add(new MainMenu(this::openGameMenu));
    }

    private void openGameMenu() {
        this.rivet().root().clear();
        this.rivet().root().add(new GameMenu(this::openGameOverMenu));
    }

    private void openGameOverMenu(final int score) {
        this.rivet().root().clear();
        this.rivet().root().add(new GameOverMenu(score, this::openGameMenu, this::openMainMenu));
    }

}
