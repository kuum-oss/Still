import java.awt.*;
import java.awt.event.KeyEvent;

public class GhostService {
    private final Robot robot;
    private static final int TYPING_DELAY = 70;

    public GhostService() throws AWTException {
        this.robot = new Robot();
    }

    public void switchWindow() {
        robot.keyPress(KeyEvent.VK_ALT);
        robot.keyPress(KeyEvent.VK_TAB);
        robot.delay(100);
        robot.keyRelease(KeyEvent.VK_TAB);
        robot.keyRelease(KeyEvent.VK_ALT);
        robot.delay(600);
    }

    public void typeLine(String text) {
        for (char c : text.toCharArray()) {
            typeChar(c);
        }
        pressEnter();
    }

    public void closeTab() {
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_W);
        robot.keyRelease(KeyEvent.VK_W);
        robot.keyRelease(KeyEvent.VK_CONTROL);
    }

    private void typeChar(char c) {
        int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
        if (keyCode != KeyEvent.VK_UNDEFINED) {
            if (Character.isUpperCase(c)) robot.keyPress(KeyEvent.VK_SHIFT);
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
            if (Character.isUpperCase(c)) robot.keyRelease(KeyEvent.VK_SHIFT);
            robot.delay(TYPING_DELAY);
        }
    }

    private void pressEnter() {
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }
}