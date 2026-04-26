package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/AndroidFontFinder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class AndroidFontFinder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SYSTEM_FONT_NAME = "sans serif";
    private static final float SYSTEM_FONT_SIZE = 16.0;
    static final java.lang.String fontDescriptor_2_X_Path = "/com/sun/javafx/font/android_system_fonts.xml";
    static final java.lang.String fontDescriptor_4_X_Path = "/system/etc/system_fonts.xml";
    static final java.lang.String systemFontsDir = "/system/fonts";

    // ========== МЕТОДЫ ==========

    AndroidFontFinder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getSystemFont() {
        // Байткод инструкций: 2
        // Строковые константы: "sans serif"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float getSystemFontSize() {
        // Байткод инструкций: 2
        // Числовые константы: 16.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static java.lang.String getSystemFontsDir() {
        // Байткод инструкций: 2
        // Строковые константы: "/system/fonts"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean parse_2_X_SystemDefaultFonts(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "/com/sun/javafx/font/android_s...", "Resource not found: /com/sun/j..."
        // Вызовы методов: java.lang.Class.getResourceAsStream, java.io.PrintStream.println, com.sun.javafx.font.AndroidFontFinder.parseSystemDefaultFonts
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean parse_4_X_SystemDefaultFonts(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "/system/etc/system_fonts.xml", "File not found: /system/etc/sy..."
        // Вызовы методов: java.io.File.<init>, java.io.FileInputStream.<init>, com.sun.javafx.font.AndroidFontFinder.parseSystemDefaultFonts, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean parseSystemDefaultFonts(java.io.InputStream arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.HashMap arg3) {
        // Байткод инструкций: 36
        // Строковые константы: "Failed to load default fonts d...", "Failed parsing default fonts d..."
        // Вызовы методов: javax.xml.parsers.SAXParserFactory.newInstance, javax.xml.parsers.SAXParserFactory.newSAXParser, com.sun.javafx.font.AndroidFontFinder$1.<init>, javax.xml.parsers.SAXParser.parse, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void populateFontFileNameMap(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.Locale arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.font.AndroidFontFinder.parse_4_X_SystemDefaultFonts, com.sun.javafx.font.AndroidFontFinder.parse_2_X_SystemDefaultFonts
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_font"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
