import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class RainOverlay extends JWindow {
    private final List<RainDrop> drops = new ArrayList<>();
    private final Color rainColor;
    private final int screenHeight;
    private final int screenWidth;

    public RainOverlay(Color rainColor) {
        this.rainColor = rainColor;

        setBackground(new Color(0, 0, 0, 0)); // Прозорий фон
        setAlwaysOnTop(true);
        setFocusableWindowState(false);
        setFocusable(false);

        Rectangle bounds = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        this.screenWidth = bounds.width;
        this.screenHeight = bounds.height;
        setBounds(bounds);

        // 500 крапель для густого дощу
        for (int i = 0; i < 500; i++) {
            drops.add(new RainDrop(
                    ThreadLocalRandom.current().nextInt(screenWidth),
                    ThreadLocalRandom.current().nextInt(screenHeight)
            ));
        }

        // Таймер: 10 мс = дуже плавна анімація
        new Timer(10, e -> {
            updatePhysics();
            repaint();
        }).start();
    }

    private void updatePhysics() {
        for (RainDrop drop : drops) {
            drop.fall(screenHeight, screenWidth);
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(rainColor);
        g2d.setStroke(new BasicStroke(1.0f));

        for (RainDrop drop : drops) {
            g2d.draw(new Line2D.Float(drop.x, drop.y, drop.x, drop.y + drop.length));
        }
    }

    private static class RainDrop {
        float x, y, speed, length;

        RainDrop(float x, float y) {
            reset(x, y);
        }

        void fall(int screenLimitY, int screenLimitX) {
            y += speed;
            if (y > screenLimitY) {
                // Коли крапля долетіла до низу, перекидаємо її нагору
                reset(ThreadLocalRandom.current().nextInt(screenLimitX), -length);
            }
        }

        void reset(float x, float y) {
            this.x = x;
            this.y = y;
            this.speed = ThreadLocalRandom.current().nextFloat(10f, 25f);
            this.length = ThreadLocalRandom.current().nextFloat(15f, 45f);
        }
    }
}