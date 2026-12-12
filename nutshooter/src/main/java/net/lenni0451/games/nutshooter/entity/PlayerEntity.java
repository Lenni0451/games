package net.lenni0451.games.nutshooter.entity;

import net.lenni0451.commons.color.Color;
import net.lenni0451.rivet.backend.render.Renderer;

public class PlayerEntity {

    public static final float RADIUS = 20;
    private static final float SPEED = 200;

    private float x;
    private float y;
    private float angle;

    public PlayerEntity(final float x, final float y) {
        this.x = x;
        this.y = y;
    }

    public float x() {
        return this.x;
    }

    public float y() {
        return this.y;
    }

    public void move(final float x, final float y, final float frameDelta) {
        double angle = Math.atan2(y, x);
        if (x != 0) {
            this.x = (float) (this.x + SPEED * Math.cos(angle) * frameDelta);
        }
        if (y != 0) {
            this.y = (float) (this.y + SPEED * Math.sin(angle) * frameDelta);
        }
    }

    public void rotate(final float mouseX, final float mouseY) {
        this.angle = (float) Math.toDegrees(Math.atan2(mouseY - this.y, mouseX - this.x));
    }

    public void render(final Renderer renderer) {
        renderer.translate(this.x, this.y, () -> {
            renderer.rotate(this.angle, () -> {
                renderer.fillRect(0, -RADIUS / 2, RADIUS * 2, RADIUS, Color.GREEN);
                renderer.fillCircle(0, 0, RADIUS, Color.BLUE);
            });
        });
    }

}
