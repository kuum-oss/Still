import java.awt.Desktop;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class PerformanceDirector {
    private final AppConfig config;
    private final OverlayService overlays;

    public PerformanceDirector(AppConfig config, OverlayService overlays) {
        this.config = config;
        this.overlays = overlays;
    }

    public void start() {
        try {
            System.out.println("Activating Rain Layer...");

            // 1. Вмикаємо шар дощу. Він буде працювати вічно.
            overlays.enableRainLayer();
            overlays.showCornerImage();

            // 2. Вмикаємо музику
            openMusicInBrowser();

            // Пауза перед текстом
            sleep(config.timing().startupDelayMs());

            // 3. Запускаємо текст пісні
            executeLyricsSequence();

            System.out.println("Lyrics finished. Rain layer remains active.");

            // 4. БЛОКУВАННЯ ВИХОДУ
            // Це змушує програму не завершуватися.
            // Дощ продовжить йти, поки ви не натиснете "Stop" в IDE.
            new CountDownLatch(1).await();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ... методи openMusicInBrowser, executeLyricsSequence, sleep (без змін) ...
    private void openMusicInBrowser() {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(config.songUrl()));
            }
        } catch (Exception e) {
            System.err.println("Warning: Could not open browser.");
        }
    }

    private void executeLyricsSequence() throws InterruptedException {
        List<String> lyrics = config.lyrics();

        for (int i = 0; i < lyrics.size(); i++) {
            String line = lyrics.get(i);
            overlays.showFloatingMessage(line, config.timing().messageLifeTimeMs());

            boolean isLastLine = (i == lyrics.size() - 1);
            int pause = line.isBlank() ? config.timing().bridgePauseMs() :
                    (isLastLine ? config.timing().finalPauseMs() : 3000);

            sleep(pause);
        }
    }

    private void sleep(int ms) throws InterruptedException {
        Thread.sleep(ms);
    }
}