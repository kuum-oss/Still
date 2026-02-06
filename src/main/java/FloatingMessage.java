import javax.swing.*;
import java.awt.*;

public class FloatingMessage extends JWindow {
    public FloatingMessage(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Serif", Font.ITALIC, 22));
        label.setForeground(new Color(135, 145, 175)); // Дымчато-голубой

        add(label);
        setBackground(new Color(0, 0, 0, 0));
        setAlwaysOnTop(true);

        // Случайное положение
        int x = (int) (Math.random() * 500) + 100;
        int y = (int) (Math.random() * 500) + 100;
        setBounds(x, y, 600, 50);

        setVisible(true);

        // Поток для самоликвидации окна
        new Thread(() -> {
            try { Thread.sleep(4000); } catch (InterruptedException e) {}
            dispose();
        }).start();
    }
}