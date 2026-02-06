import java.awt.Color;
import java.awt.Font;
import java.util.List;

public record AppConfig(
        String songUrl,
        List<String> lyrics,
        Timing timing,
        Visuals visuals
) {
    public record Timing(
            int startupDelayMs,
            int bridgePauseMs,
            int finalPauseMs,
            int messageLifeTimeMs
    ) {}

    public record Visuals(
            Color messageColor,
            Font messageFont,
            Color rainColor,
            String cornerImageFileName,
            float gifScale // Новый параметр: масштаб картинки (0.5 = 50% размера)
    ) {}

    public static AppConfig createDefault() {
        return new AppConfig(
                "https://music.youtube.com/watch?v=BksBNbTIoPE",
                List.of(
                        "That light voice of yours that brushes past me",
                        "Please call my name just one more time",
                        "Even though I’m standing still under the frozen glow of the setting sun",
                        "I’ll walk towards you step by step",
                        "Still With You",
                        "",
                        "The dark room without a single light",
                        "I shouldn't get used to it",
                        "But I'm used to it again",
                        "The low-pitched sound of the air conditioner",
                        "Without this, I think I'll handle it",
                        "But we laugh together, we cry together",
                        "These simple feelings seemed like they would be everything to me",
                        "",
                        "When will it be?",
                        "If I see you again",
                        "I’ll look into your eyes and say",
                        "\"I missed you\"",
                        "In a rapturous memory",
                        "Even if I dance alone, it rains",
                        "By the time this mist clears",
                        "I'll run with my feet wet",
                        "So hug me then",
                        "",
                        "That moon looks lonely",
                        "Like it’s crying in the bright night sky",
                        "Even though I know it will fall off one day",
                        "I want to stay by your side in the sky",
                        "",
                        "Even though I know it's going to break soon",
                        "I want to stay in the sky by your side",
                        "Still With You"
                ),
                new Timing(8000, 3500, 8000, 5000),
                new Visuals(
                        new Color(135, 145, 175), // Дымчато-голубой (оригинал)
                        new Font("Serif", Font.ITALIC, 28), // Вернули шрифт, но чуть крупнее
                        new Color(160, 180, 210, 140),
                        "/unnamed.jpg", // Имя файла в resources
                        0.3f // РАЗМЕР: 0.3 означает 30% от оригинала (сделать меньше)
                )
        );
    }
}