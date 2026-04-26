package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WindowUtils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String TRANSPARENT_OLD_BG = "transparent-old-bg";
    private static final java.lang.String TRANSPARENT_OLD_OPAQUE = "transparent-old-opaque";
    private static final java.lang.String TRANSPARENT_ALPHA = "transparent-alpha";
    public static final java.awt.Shape MASK_NONE;

    // ========== МЕТОДЫ ==========

    public WindowUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.jna.platform.WindowUtils$NativeWindowUtils getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.jna.platform.WindowUtils$Holder.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setWindowMask(java.awt.Window arg0, java.awt.Shape arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils.getInstance, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setComponentMask(java.awt.Component arg0, java.awt.Shape arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils.getInstance, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setWindowMask(java.awt.Window arg0, javax.swing.Icon arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils.getInstance, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isWindowAlphaSupported() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils.getInstance, com.sun.jna.platform.WindowUtils$NativeWindowUtils.isWindowAlphaSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.awt.GraphicsConfiguration getAlphaCompatibleGraphicsConfiguration() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils.getInstance, com.sun.jna.platform.WindowUtils$NativeWindowUtils.getAlphaCompatibleGraphicsConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setWindowAlpha(java.awt.Window arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.platform.WindowUtils.getInstance, java.lang.Math.min, java.lang.Math.max, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setWindowTransparent(java.awt.Window arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils.getInstance, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowTransparent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
