package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/NotificationHelper.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class NotificationHelper {

    // ========== ПОЛЯ ==========
    private static java.awt.TrayIcon trayIcon;

    // ========== МЕТОДЫ ==========

    private static void windows(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "", "Celestial", "Celestial" и еще 2
        // Вызовы методов: java.awt.SystemTray.isSupported, java.awt.SystemTray.getSystemTray, java.awt.Toolkit.getDefaultToolkit, java.awt.Toolkit.createImage, java.awt.TrayIcon.<init> и другие...
        // Доступ к полям: baritone.api.utils.NotificationHelper.trayIcon, java.awt.TrayIcon$MessageType.ERROR, java.awt.TrayIcon$MessageType.INFO, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void notify(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: baritone.api.utils.NotificationHelper.windows, baritone.api.utils.NotificationHelper.mac, baritone.api.utils.NotificationHelper.linux
        // Доступ к полям: org.apache.commons.lang3.SystemUtils.IS_OS_WINDOWS, org.apache.commons.lang3.SystemUtils.IS_OS_MAC_OSX, org.apache.commons.lang3.SystemUtils.IS_OS_LINUX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NotificationHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void mac(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "osascript", "-e"
        // Вызовы методов: java.lang.ProcessBuilder.<init>, java.lang.ProcessBuilder.command, java.lang.ProcessBuilder.start, java.io.IOException.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void linux(java.lang.String arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "notify-send", "-a", "Celestial"
        // Вызовы методов: java.lang.ProcessBuilder.<init>, java.lang.ProcessBuilder.command, java.lang.ProcessBuilder.start, java.io.IOException.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
