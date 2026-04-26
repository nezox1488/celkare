package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Platform.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Platform {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MAC = "Mac";
    public static final java.lang.String WINDOWS = "Win";
    public static final java.lang.String GTK = "Gtk";
    public static final java.lang.String IOS = "Ios";
    public static final java.lang.String UNKNOWN = "unknown";
    private static java.lang.String type;

    // ========== МЕТОДЫ ==========

    Platform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized java.lang.String determinePlatform() {
        // Байткод инструкций: 99
        // Строковые константы: "macosx", "Mac", "windows" и еще 17
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.String.equals, java.lang.System.getProperty, java.lang.String.toLowerCase, java.lang.String.startsWith и другие...
        // Доступ к полям: com.sun.glass.ui.Platform.type, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$determinePlatform$0() {
        // Байткод инструкций: 3
        // Строковые константы: "glass.platform"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
