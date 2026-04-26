package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/MacFontFinder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class MacFontFinder {

    // ========== ПОЛЯ ==========
    private static final int SystemFontType = 2;
    private static final int MonospacedFontType = 1;

    // ========== МЕТОДЫ ==========

    MacFontFinder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native java.lang.String getFont(int arg0);

    public static java.lang.String getSystemFont() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.MacFontFinder.getFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getMonospacedFont() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.MacFontFinder.getFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static native float getSystemFontSize();

    public static boolean populateFontFileNameMap(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.Locale arg3) {
        // Байткод инструкций: 110
        // Вызовы методов: com.sun.javafx.font.MacFontFinder.getFontData, java.io.PrintStream.println, java.lang.String.toLowerCase, java.util.HashMap.put, java.util.HashMap.get и другие...
        // Доступ к полям: java.util.Locale.ENGLISH, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static native java.lang.String[] getFontData();

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_font"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
