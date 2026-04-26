package com.viaversion.viaversion.update;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/update/UpdateUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class UpdateUtil {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PREFIX = "§a§l[ViaVersion] §a";
    private static final java.lang.String URL = "https://api.spiget.org/v2/resources/";
    private static final int PLUGIN = 19254;
    private static final java.lang.String LATEST_VERSION = "/versions/latest";

    // ========== МЕТОДЫ ==========

    public UpdateUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void sendUpdateMessage(java.util.UUID arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.runAsync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void sendUpdateMessage() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.runAsync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getUpdateMessage(boolean arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "${version}", "You are using a debug/custom v...", "Could not check for updates, c..." и еще 7
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getPluginVersion, java.lang.String.equals, com.viaversion.viaversion.update.UpdateUtil.getNewestVersion, com.viaversion.viaversion.update.Version.<init> и другие...
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getNewestVersion() {
        // Байткод инструкций: 99
        // Строковые константы: "https://api.spiget.org/v2/reso...", "User-Agent", "ViaVersion " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.System.currentTimeMillis, java.lang.StringBuilder.toString, java.net.URL.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$sendUpdateMessage$3() {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.update.UpdateUtil.getUpdateMessage, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.runSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$null$2(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.warning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$sendUpdateMessage$1(java.util.UUID arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.update.UpdateUtil.getUpdateMessage, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.runSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$null$0(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "§a§l[ViaVersion] §a"
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.api.platform.ViaPlatform.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
