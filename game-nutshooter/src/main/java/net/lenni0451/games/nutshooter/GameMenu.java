package net.lenni0451.games.nutshooter;

import net.lenni0451.commons.color.Color;
import net.lenni0451.commons.math.Distance;
import net.lenni0451.commons.time.Timer;
import net.lenni0451.games.nutshooter.entity.BulletEntity;
import net.lenni0451.games.nutshooter.entity.EnemyEntity;
import net.lenni0451.games.nutshooter.entity.PlayerEntity;
import net.lenni0451.games.nutshooter.model.Direction;
import net.lenni0451.rivet.backend.render.Renderer;
import net.lenni0451.rivet.backend.text.ShapedText;
import net.lenni0451.rivet.component.Component;
import net.lenni0451.rivet.input.keyboard.KeyEvent;
import net.lenni0451.rivet.input.mouse.MouseButton;
import net.lenni0451.rivet.input.mouse.MouseButtonEvent;
import net.lenni0451.rivet.input.mouse.MouseMoveEvent;
import net.lenni0451.rivet.math.Point;
import net.lenni0451.rivet.math.Rectangle;
import net.lenni0451.rivet.math.Size;
import net.lenni0451.rivet.text.model.TextOrigin;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntConsumer;

public class GameMenu extends Component {

    private final IntConsumer onGameOver;
    private PlayerEntity player;
    private final List<EnemyEntity> enemies = new ArrayList<>();
    private final List<BulletEntity> bullets = new ArrayList<>();
    private final Timer enemySpawnTimer = new Timer(750);
    private long lastFrame = System.nanoTime();
    private final Set<Direction> pressedDirections = EnumSet.noneOf(Direction.class);
    private int score;

    public GameMenu(final IntConsumer onGameOver) {
        this.onGameOver = onGameOver;
    }

    @Override
    protected void onAddedInternal() {
        this.rivet().focusedComponent(this);
    }

    @Override
    protected boolean onKeyDownInternal(final KeyEvent event) {
        Direction direction = Direction.map(event.key());
        if (direction != null) this.pressedDirections.add(direction);
        return true;
    }

    @Override
    protected boolean onKeyUpInternal(final KeyEvent event) {
        Direction direction = Direction.map(event.key());
        if (direction != null) this.pressedDirections.remove(direction);
        return true;
    }

    @Override
    protected boolean onMouseMoveInternal(final MouseMoveEvent event, final Size size) {
        this.player.rotate(event.x(), event.y());
        return true;
    }

    @Override
    protected boolean onMouseDownInternal(final MouseButtonEvent event, final Size size) {
        if (event.button().equals(MouseButton.LEFT)) {
            double angle = Math.atan2(event.y() - this.player.y(), event.x() - this.player.x());
            synchronized (this.bullets) {
                this.bullets.add(new BulletEntity(this.player.x(), this.player.y(), angle));
            }
        }
        return true;
    }

    @Override
    protected void renderInternal(final Renderer renderer, final Size size, final Rectangle visibleArea) {
        long now = System.nanoTime();
        float frameDelta = (now - this.lastFrame) / 1_000_000_000F;
        this.lastFrame = now;

        renderer.scale(1.5F, () -> {
            ShapedText scoreText = this.rivet().backend().font().shapeText("Score: %,d".formatted(this.score), Color.WHITE.withAlphaF(0.5F));
            renderer.text(scoreText, 10, 10, TextOrigin.Horizontal.VISUAL_LEFT, TextOrigin.Vertical.LOGICAL_TOP);
        });

        this.tickBullets(renderer, frameDelta);
        this.tickPlayer(renderer, size, frameDelta);
        this.tickEnemies(renderer, size, frameDelta);
        this.checkCollisions(size);
    }

    private void tickBullets(final Renderer renderer, final float frameDelta) {
        synchronized (this.bullets) {
            for (BulletEntity bullet : this.bullets) {
                bullet.move(frameDelta);
                bullet.render(renderer);
            }
        }
    }

    private void tickPlayer(final Renderer renderer, final Size size, final float frameDelta) {
        float moveX = 0;
        float moveY = 0;
        if (this.pressedDirections.contains(Direction.UP)) moveY -= 1;
        if (this.pressedDirections.contains(Direction.DOWN)) moveY += 1;
        if (this.pressedDirections.contains(Direction.LEFT)) moveX -= 1;
        if (this.pressedDirections.contains(Direction.RIGHT)) moveX += 1;
        this.player.move(moveX, moveY, frameDelta);
        this.player.render(renderer);

        if (this.player.x() < 0) {
            this.player.x(size.width());
        } else if (this.player.x() > size.width()) {
            this.player.x(0);
        }
        if (this.player.y() < 0) {
            this.player.y(size.height());
        } else if (this.player.y() > size.height()) {
            this.player.y(0);
        }

        List<Point> fakePlayers = new ArrayList<>();
        if (this.player.x() < PlayerEntity.RADIUS + PlayerEntity.BARREL_LENGTH) {
            fakePlayers.add(new Point(size.width() + this.player.x(), this.player.y()));
        }
        if (this.player.x() > size.width() - PlayerEntity.RADIUS - PlayerEntity.BARREL_LENGTH) {
            fakePlayers.add(new Point(this.player.x() - size.width(), this.player.y()));
        }
        if (this.player.y() < PlayerEntity.RADIUS + PlayerEntity.BARREL_LENGTH) {
            fakePlayers.add(new Point(this.player.x(), size.height() + this.player.y()));
        }
        if (this.player.y() > size.height() - PlayerEntity.RADIUS - PlayerEntity.BARREL_LENGTH) {
            fakePlayers.add(new Point(this.player.x(), this.player.y() - size.height()));
        }
        for (Point fakePlayerPosition : fakePlayers) {
            PlayerEntity fakePlayer = new PlayerEntity(fakePlayerPosition.x(), fakePlayerPosition.y());
            fakePlayer.rotate(this.player.angle());
            fakePlayer.render(renderer);
        }
    }

    private void tickEnemies(final Renderer renderer, final Size size, final float frameDelta) {
        if (this.enemySpawnTimer.hasPassed()) {
            this.enemies.add(new EnemyEntity(size.width(), size.height()));
        }
        for (EnemyEntity enemy : this.enemies) {
            enemy.move(this.player.x(), this.player.y(), frameDelta);
            enemy.render(renderer);
        }
    }

    private void checkCollisions(final Size size) {
        synchronized (this.bullets) {
            this.bullets.removeIf(bullet -> {
                if (bullet.x() < BulletEntity.RADIUS || bullet.x() > size.width() + BulletEntity.RADIUS || bullet.y() < BulletEntity.RADIUS || bullet.y() > size.height() + BulletEntity.RADIUS) {
                    return true;
                }
                return this.enemies.removeIf(enemy -> {
                    float distance = Distance.between(bullet.x(), bullet.y(), enemy.x(), enemy.y());
                    if (distance < BulletEntity.RADIUS + enemy.radius()) {
                        this.score++;
                        return true;
                    }
                    return false;
                });
            });
        }
        for (EnemyEntity enemy : this.enemies) {
            float distance = Distance.between(this.player.x(), this.player.y(), enemy.x(), enemy.y());
            if (distance < PlayerEntity.RADIUS + enemy.radius()) {
                this.onGameOver.accept(this.score);
                return;
            }
        }
    }

    @Override
    protected Size idealSizeInternal(final Size constraints) {
        return Size.EMPTY;
    }

    @Override
    protected void layoutInternal(final Size size) {
        if (this.player == null) {
            this.player = new PlayerEntity(size.width() / 2, size.height() / 2);
        }
    }

}
