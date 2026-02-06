import java.awt.*;
import java.awt.event.KeyEvent;

public class InputAutomationService {
    private final Robot robot;
    private final int typingDelay;

    public InputAutomationService(int typingDelay) throws AWTException {
        this.robot = new Robot();
        this.typingDelay = typingDelay;
        this.robot.setAutoWaitForIdle(true);
    }

    public void switchWindow() {
        try {
            // macOS: Command (Meta) + Tab для перемикання між програмами
            robot.keyPress(KeyEvent.VK_META); // Command
            robot.keyPress(KeyEvent.VK_TAB);
            robot.delay(200);
            robot.keyRelease(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_META); // Відпускаємо Command

            robot.delay(800); // macOS анімації довші, даємо час
        } catch (Exception e) {
            resetAllModifiers();
        }
    }

    public void typeTextSafe(String text) {
        if (text == null || text.isEmpty()) return;

        for (char c : text.toCharArray()) {
            try {
                typeChar(c);
            } catch (IllegalArgumentException e) {
                // Тихий пропуск
            }
        }
        pressKey(KeyEvent.VK_ENTER);
    }

    private void typeChar(char c) {
        int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
        if (keyCode == KeyEvent.VK_UNDEFINED) return;

        boolean isUpper = Character.isUpperCase(c);

        if (isUpper) {
            robot.keyPress(KeyEvent.VK_SHIFT);
            robot.delay(20);
        }

        try {
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
        } catch (IllegalArgumentException e) {
            // Ігноруємо
        }

        if (isUpper) {
            robot.keyRelease(KeyEvent.VK_SHIFT);
        }

        robot.delay(typingDelay);
    }

    private void pressKey(int keyCode) {
        robot.keyPress(keyCode);
        robot.keyRelease(keyCode);
        robot.delay(typingDelay * 2);
    }

    public void resetAllModifiers() {
        // Скидання macOS специфічних клавіш
        robot.keyRelease(KeyEvent.VK_META);
        robot.keyRelease(KeyEvent.VK_SHIFT);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyRelease(KeyEvent.VK_ALT);
    }
}