package net.lenni0451.games.nutshooter;

import net.lenni0451.games.nutshooter.component.Button;
import net.lenni0451.games.nutshooter.component.HeaderLabel;
import net.lenni0451.rivet.component.container.Container;
import net.lenni0451.rivet.layout.anchor.AnchorLayout;
import net.lenni0451.rivet.layout.anchor.AnchorOptions;

public class MainMenu extends Container {

    public MainMenu(final Runnable startGame) {
        super(AnchorLayout.INSTANCE);
        this.add(new HeaderLabel("Nut Shooter").layoutOptions(AnchorOptions.EMPTY.point(0.5F, 0.1F).pivot(0.5F, 0.5F)));
        this.add(new Button("Start Game", startGame).layoutOptions(AnchorOptions.EMPTY.point(0.5F, 0.5F).withPivotX(0.5F)));
    }

}
