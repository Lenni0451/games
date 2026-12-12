package net.lenni0451.games.nutshooter.entity;

import net.lenni0451.commons.color.Color;
import net.lenni0451.rivet.backend.render.Renderer;

import java.util.Random;

public class EnemyEntity {

    private static final Random RND = new Random();
    private static final float MIN_SIZE = 10;
    private static final float MAX_SIZE = 20;
    private static final float MIN_SPEED = 150;
    private static final float MAX_SPEED = 225;

    private float x;
    private float y;
    private final float radius = RND.nextFloat() * (MAX_SIZE - MIN_SIZE) + MIN_SIZE;

    public EnemyEntity(final float areaWidth, final float areaHeight) {
        if (RND.nextBoolean()) {
            this.x = RND.nextFloat() * (areaWidth + this.radius);
            this.y = RND.nextBoolean() ? -this.radius : (areaHeight + this.radius);
        } else {
            this.x = RND.nextBoolean() ? -this.radius : (areaWidth + this.radius);
            this.y = RND.nextFloat() * (areaHeight + this.radius);
        }
    }

    public float x() {
        return this.x;
    }

    public float y() {
        return this.y;
    }

    public float radius() {
        return this.radius;
    }

    public void move(final float targetX, final float targetY, final float frameDelta) {
        float speed = (MAX_SPEED - MIN_SPEED) * (this.radius - MIN_SIZE) / (MAX_SIZE - MIN_SIZE) + MIN_SPEED;
        double angle = Math.atan2(targetY - this.y, targetX - this.x);
        this.x = (float) (this.x + Math.cos(angle) * speed * frameDelta);
        this.y = (float) (this.y + Math.sin(angle) * speed * frameDelta);
    }

    public void render(final Renderer renderer) {
        renderer.fillCircle(this.x, this.y, this.radius, Color.RED);
    }

}
