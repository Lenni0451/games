package net.lenni0451.games.nutshooter.component;

import net.lenni0451.commons.color.Color;
import net.lenni0451.rivet.component.impl.Label;
import net.lenni0451.rivet.text.model.TextFormat;

public class SubHeaderLabel extends Label {

    public SubHeaderLabel(final String text) {
        super(text, TextFormat.DEFAULT.withColor(Color.WHITE).withShadow(true));
        this.scale(2);
    }

}
