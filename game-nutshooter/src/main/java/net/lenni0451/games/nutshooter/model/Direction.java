package net.lenni0451.games.nutshooter.model;

import net.lenni0451.rivet.input.keyboard.Key;

public enum Direction {

    UP, DOWN, LEFT, RIGHT;

    public static Direction map(final Key key) {
        return switch (key) {
            case W, UP -> UP;
            case S, DOWN -> DOWN;
            case A, LEFT -> LEFT;
            case D, RIGHT -> RIGHT;
            default -> null;
        };
    }

}
