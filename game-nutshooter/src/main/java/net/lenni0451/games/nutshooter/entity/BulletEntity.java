package net.lenni0451.games.nutshooter.entity;

import net.lenni0451.commons.color.Color;
import net.lenni0451.rivet.backend.render.Renderer;

public class BulletEntity {

    public static final float RADIUS = 5;
    private static final float SPEED = 275;

    private float x;
    private float y;
    private final double angle;

    public BulletEntity(final float x, final float y, final double angle) {
        this.x = x;
        this.y = y;
        this.angle = angle;

        this.move(1 / SPEED * PlayerEntity.RADIUS); // Move the bullet into the barrel
    }

    public float x() {
        return this.x;
    }

    public float y() {
        return this.y;
    }

    public void move(final float frameDelta) {
        this.x = (float) (this.x + Math.cos(this.angle) * SPEED * frameDelta);
        this.y = (float) (this.y + Math.sin(this.angle) * SPEED * frameDelta);
    }

    public void render(final Renderer renderer) {
        renderer.fillCircle(this.x, this.y, RADIUS, Color.YELLOW);
    }

}
