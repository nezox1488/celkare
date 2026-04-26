package discord;

// Декомпилировано с демаппингом из: discord/DiscordEventHandlers.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class DiscordEventHandlers extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public discord.callbacks.DisconnectedCallback disconnected;
    public discord.callbacks.JoinRequestCallback joinRequest;
    public discord.callbacks.SpectateGameCallback spectateGame;
    public discord.callbacks.ReadyCallback ready;
    public discord.callbacks.ErroredCallback errored;
    public discord.callbacks.JoinGameCallback joinGame;

    // ========== МЕТОДЫ ==========

    public DiscordEventHandlers() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.List getFieldOrder() {
        // Байткод инструкций: 28
        // Строковые константы: "ready", "disconnected", "errored" и еще 3
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
