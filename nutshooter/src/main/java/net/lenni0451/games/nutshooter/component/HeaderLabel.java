package net.lenni0451.games.nutshooter.component;

import net.lenni0451.commons.color.Color;
import net.lenni0451.rivet.component.impl.Label;
import net.lenni0451.rivet.text.model.TextFormat;

public class HeaderLabel extends Label {

    public HeaderLabel(final String text) {
        super(text, TextFormat.DEFAULT.withBold(true).withColor(Color.WHITE).withUnderlined(true).withShadow(true));
        this.scale(3);
    }

}
