import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * RainLayer - окремий візуальний шар для ефекту дощу.
 * Працює автономно у власному графічному потоці.
 */
public class RainLayer extends JWindow {
    private final List<RainDrop> drops = new ArrayList<>();
    private final Color rainColor;
    private final int screenHeight;
    private final int screenWidth;

    public RainLayer(Color rainColor) {
        this.rainColor = rainColor;

        // 1. Налаштування прозорості та поведінки вікна
        setBackground(new Color(0, 0, 0, 0)); // Повністю прозорий фон
        setAlwaysOnTop(true);                 // Завжди зверху
        setFocusableWindowState(false);       // Не краде фокус (можна клікати крізь нього)
        setFocusable(false);

        // 2. Розтягуємо на весь екран
        Rectangle bounds = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        this.screenWidth = bounds.width;
        this.screenHeight = bounds.height;
        setBounds(bounds);

        // 3. Генерація крапель (500 шт для густоти)
        for (int i = 0; i < 500; i++) {
            drops.add(new RainDrop(
                    ThreadLocalRandom.current().nextInt(screenWidth),
                    ThreadLocalRandom.current().nextInt(screenHeight)
            ));
        }

        // 4. Запуск анімації (10ms = ~100 FPS)
        Timer animationTimer = new Timer(10, e -> {
            updatePhysics();
            repaint(); // Викликає метод paint()
        });
        animationTimer.start();
    }

    private void updatePhysics() {
        for (RainDrop drop : drops) {
            drop.fall(screenHeight, screenWidth);
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g); // Очистка попереднього кадру (важливо для прозорості!)

        Graphics2D g2d = (Graphics2D) g;
        // Вмикаємо згладжування для красивих ліній
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

        g2d.setColor(rainColor);
        g2d.setStroke(new BasicStroke(1.0f)); // Товщина краплі

        for (RainDrop drop : drops) {
            // Малюємо краплю як лінію
            g2d.draw(new Line2D.Float(drop.x, drop.y, drop.x, drop.y + drop.length));
        }
    }

    // Внутрішній клас фізики краплі
    private static class RainDrop {
        float x, y;
        float speed;
        float length;

        RainDrop(float x, float y) {
            reset(x, y);
        }

        void fall(int limitY, int limitX) {
            y += speed;
            // Якщо крапля впала за межі екрану -> телепортуємо її нагору
            if (y > limitY) {
                reset(ThreadLocalRandom.current().nextInt(limitX), -length);
            }
        }

        void reset(float x, float y) {
            this.x = x;
            this.y = y;
            // Параметри випадковості для реалізму
            this.speed = ThreadLocalRandom.current().nextFloat(12f, 25f); // Швидкість
            this.length = ThreadLocalRandom.current().nextFloat(15f, 50f); // Довжина шлейфу
        }
    }
}