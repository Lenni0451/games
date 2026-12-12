package net.lenni0451.games.nutshooter.component;

import net.lenni0451.commons.color.Color;
import net.lenni0451.rivet.backend.render.Renderer;
import net.lenni0451.rivet.backend.text.Font;
import net.lenni0451.rivet.backend.text.ShapedText;
import net.lenni0451.rivet.component.Component;
import net.lenni0451.rivet.input.mouse.MouseButton;
import net.lenni0451.rivet.input.mouse.MouseButtonEvent;
import net.lenni0451.rivet.math.Rectangle;
import net.lenni0451.rivet.math.Size;
import net.lenni0451.rivet.text.model.TextFormat;
import net.lenni0451.rivet.text.model.TextOrigin;
import net.lenni0451.rivet.text.model.TextSection;

public class Button extends Component {

    private static final TextFormat FORMAT = TextFormat.DEFAULT.withColor(Color.WHITE).withShadow(true);
    private static final TextFormat HOVER_FORMAT = FORMAT.withBold(true);
    private static final float SCALE = 2;

    private final String text;
    private final Runnable onClick;
    private ShapedText shapedText;
    private ShapedText shapedTextHover;

    public Button(final String text, final Runnable onClick) {
        this.text = text;
        this.onClick = onClick;
    }

    @Override
    protected boolean onMouseUpInternal(final MouseButtonEvent event, final Size size) {
        if (this.hovered() && event.button().equals(MouseButton.LEFT)) {
            this.onClick.run();
        }
        return true;
    }

    @Override
    protected void renderInternal(final Renderer renderer, final Size size, final Rectangle visibleArea) {
        renderer.translate(size.width() / 2F, size.height() / 2F, () -> {
            renderer.scale(SCALE, () -> {
                ShapedText text = this.hovered() ? this.shapedTextHover : this.shapedText;
                renderer.text(text, 0, 0, TextOrigin.Horizontal.VISUAL_CENTER, TextOrigin.Vertical.VISUAL_CENTER);
            });
        });
    }

    @Override
    protected Size idealSizeInternal(final Size constraints) {
        Font font = this.rivet().backend().font();
        this.shapedText = font.shapeText(new TextSection(this.text, FORMAT));
        this.shapedTextHover = font.shapeText(new TextSection("> " + this.text + " <", HOVER_FORMAT));

        return new Size(
                this.shapedTextHover.visualBounds().size().width() * SCALE,
                this.shapedTextHover.visualBounds().size().height() * SCALE
        );
    }

}
