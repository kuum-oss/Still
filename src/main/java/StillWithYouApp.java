import javax.swing.SwingUtilities;

public class StillWithYouApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Thread(() -> {
                var config = AppConfig.createDefault();
                var overlays = new OverlayService(config.visuals());
                var director = new PerformanceDirector(config, overlays);

                director.start();
            }).start();
        });
    }
}