package discord;

// Декомпилировано с демаппингом из: discord/DiscordManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum DiscordManager extends java.lang.Enum implements switch.aAv {

    // ========== ПОЛЯ ==========
    private static final java.lang.String DISCORD_APP_ID = "999325989563801640";
    public static final discord.DiscordManager INSTANCE;
    public boolean isRPCRunning;
    private static final long lastTimeMillis;
    private static final discord.DiscordManager[] $VALUES;

    // ========== МЕТОДЫ ==========

    private DiscordManager(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: discord.DiscordManager.isRPCRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static discord.DiscordManager[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Ldiscord.DiscordManager;.clone
        // Доступ к полям: discord.DiscordManager.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.commons.lang3.tuple.Pair getSmallImageProperties() {
        // Байткод инструкций: 49
        // Строковые константы: "https://smertnix55551.github.i...", "Playing on ReallyWorld", "https://smertnix55551.github.i..." и еще 10
        // Вызовы методов: switch.aHi.float, switch.aHi$class.ordinal, org.apache.commons.lang3.tuple.Pair.of, switch.azq.volatile, switch.aAs.transient
        // Доступ к полям: discord.DiscordManager$1.$SwitchMap$smertnix$utils$impl$misc$ServerUtils$CurrentServer, switch.azq.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$startRPC$1() {
        // Байткод инструкций: 23
        // Числовые константы: 2000
        // Вызовы методов: discord.DiscordRPC.Discord_RunCallbacks, switch.azq.volatile, discord.DiscordManager.updatePresence, java.lang.Thread.sleep
        // Доступ к полям: discord.DiscordManager.isRPCRunning, discord.DiscordRPC.INSTANCE, switch.azq.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stopRPC() {
        // Байткод инструкций: 6
        // Вызовы методов: discord.DiscordRPC.Discord_Shutdown
        // Доступ к полям: discord.DiscordRPC.INSTANCE, discord.DiscordManager.isRPCRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static discord.DiscordManager valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void startRPC() {
        // Байткод инструкций: 20
        // Строковые константы: "999325989563801640", ""
        // Вызовы методов: discord.DiscordEventHandlers$Builder.<init>, discord.DiscordEventHandlers$Builder.ready, discord.DiscordEventHandlers$Builder.build, discord.DiscordRPC.Discord_Initialize, java.lang.Thread.<init>
        // Доступ к полям: discord.DiscordRPC.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static discord.DiscordManager[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: discord.DiscordManager.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updatePresence(switch.aAs arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "Build » 1.01 (1.16.5)", "https://media2.giphy.com/media...", "vk.com/celestialclient" и еще 4
        // Числовые константы: 1000
        // Вызовы методов: discord.DiscordManager.getSmallImageProperties, discord.DiscordRichPresence$Builder.<init>, discord.DiscordRichPresence$Builder.setStartTimestamp, switch.aAs.class, discord.DiscordRichPresence$Builder.setDetails и другие...
        // Доступ к полям: discord.DiscordManager.lastTimeMillis, discord.DiscordRPC.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$startRPC$0(discord.DiscordUser arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "https://cdn.discordapp.com/ava..."
        // Вызовы методов: switch.azq.volatile, switch.aAs.class, switch.aAs.float, switch.aBq.class
        // Доступ к полям: discord.DiscordUser.avatar, discord.DiscordUser.userId, switch.azq.volatile, switch.aBq.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
