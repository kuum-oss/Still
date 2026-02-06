import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.concurrent.ThreadLocalRandom;

public class OverlayService {
    private final AppConfig.Visuals config;
    private RainLayer rainLayer; // Зберігаємо посилання на шар

    public OverlayService(AppConfig.Visuals config) {
        this.config = config;
    }

    public void enableRainLayer() {
        SwingUtilities.invokeLater(() -> {
            if (rainLayer == null) {
                rainLayer = new RainLayer(config.rainColor());
                rainLayer.setVisible(true);
            }
        });
    }

    public void showCornerImage() {
        SwingUtilities.invokeLater(() -> {
            try {
                new StaticCornerImageWindow(config.cornerImageFileName(), config.gifScale()).setVisible(true);
            } catch (Exception e) {
                System.err.println("Error loading image: " + e.getMessage());
            }
        });
    }

    public void showFloatingMessage(String text, int lifeTimeMs) {
        if (text == null || text.isBlank()) return;
        SwingUtilities.invokeLater(() -> {
            FloatingMessageWindow window = new FloatingMessageWindow(text, config, lifeTimeMs);
            window.setVisible(true);
        });
    }

    // ... (Нижче йдуть класи FloatingMessageWindow та StaticCornerImageWindow без змін) ...
    // Скопіюйте їх з попереднього коду, вони не змінюються.

    // FloatingMessageWindow...
    // StaticCornerImageWindow...

    // (Але RainOverlayWindow звідси треба видалити, бо ми винесли його в RainLayer.java)

    private static class FloatingMessageWindow extends JWindow {
        public FloatingMessageWindow(String text, AppConfig.Visuals config, int lifeTimeMs) {
            JLabel label = new JLabel(text, SwingConstants.CENTER);
            label.setFont(config.messageFont());
            label.setForeground(config.messageColor());

            label.setUI(new javax.swing.plaf.basic.BasicLabelUI() {
                @Override
                public void paint(Graphics g, JComponent c) {
                    ((Graphics2D)g).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g.setColor(Color.BLACK);
                    g.drawString(text, 2, label.getHeight() - 4);
                    g.setColor(config.messageColor());
                    g.drawString(text, 0, label.getHeight() - 6);
                }
            });

            add(label);
            setBackground(new Color(0, 0, 0, 0));
            setAlwaysOnTop(true);
            setFocusableWindowState(false);
            setFocusable(false);

            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            int windowWidth = 900;
            int windowHeight = 100;
            int padding = 100;

            int minX = padding;
            int maxX = screenSize.width - windowWidth - padding;
            int minY = padding;
            int maxY = screenSize.height - windowHeight - padding;

            if (maxX < minX) maxX = minX;
            if (maxY < minY) maxY = minY;

            int x = ThreadLocalRandom.current().nextInt(minX, maxX + 1);
            int y = ThreadLocalRandom.current().nextInt(minY, maxY + 1);

            setBounds(x, y, windowWidth, windowHeight);

            Timer disposalTimer = new Timer(lifeTimeMs, e -> dispose());
            disposalTimer.setRepeats(false);
            disposalTimer.start();
        }
    }

    private static class StaticCornerImageWindow extends JWindow {
        private final Image image;
        private final int width;
        private final int height;

        public StaticCornerImageWindow(String resourcePath, float scale) {
            URL imgUrl = getClass().getResource(resourcePath);
            if (imgUrl == null) throw new IllegalArgumentException("Resource not found: " + resourcePath);

            ImageIcon icon = new ImageIcon(imgUrl);
            this.image = icon.getImage();

            this.width = (int) (icon.getIconWidth() * scale);
            this.height = (int) (icon.getIconHeight() * scale);

            setBackground(new Color(0, 0, 0, 0));
            setAlwaysOnTop(true);
            setFocusableWindowState(false);
            setFocusable(false);

            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            Insets scnMax = Toolkit.getDefaultToolkit().getScreenInsets(getGraphicsConfiguration());
            int taskBarHeight = scnMax.bottom;

            int x = screenSize.width - width - 40;
            int y = screenSize.height - height - taskBarHeight - 40;

            setBounds(x, y, width, height);
        }

        @Override
        public void paint(Graphics g) {
            super.paint(g);
            g.drawImage(image, 0, 0, width, height, this);
        }
    }
}