package net.lenni0451.games.nutshooter;

import net.lenni0451.games.nutshooter.component.Button;
import net.lenni0451.games.nutshooter.component.HeaderLabel;
import net.lenni0451.games.nutshooter.component.SubHeaderLabel;
import net.lenni0451.rivet.component.container.Container;
import net.lenni0451.rivet.layout.anchor.AnchorLayout;
import net.lenni0451.rivet.layout.anchor.AnchorOptions;
import net.lenni0451.rivet.layout.list.VerticalListLayout;

public class GameOverMenu extends Container {

    public GameOverMenu(final int score, final Runnable restartGame, final Runnable mainMenu) {
        super(AnchorLayout.INSTANCE);
        this.add(new HeaderLabel("Game Over!").layoutOptions(AnchorOptions.EMPTY.point(0.5F, 0.1F).pivot(0.5F, 0.5F)));
        this.add(new SubHeaderLabel("Score: %,d".formatted(score)).layoutOptions(AnchorOptions.EMPTY.point(0.5F, 0.25F).pivot(0.5F, 0.5F)));
        this.add(new Container(new VerticalListLayout(10, true)), buttons -> {
            buttons.layoutOptions(AnchorOptions.EMPTY.point(0.5F, 0.5F).withPivotX(0.5F));
            buttons.add(new Button("Try Again", restartGame));
            buttons.add(new Button("Main Menu", mainMenu));
        });
    }

}
