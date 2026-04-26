package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontConfigManager.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FontConfigManager {

    // ========== ПОЛЯ ==========
    static boolean debugFonts;
    static boolean useFontConfig;
    static boolean fontConfigFailed;
    static boolean useEmbeddedFontSupport;
    private static final java.lang.String[] fontConfigNames;
    private static com.sun.javafx.font.FontConfigManager$FcCompFont[] fontConfigFonts;
    private static java.lang.String defaultFontFile;

    // ========== МЕТОДЫ ==========

    private FontConfigManager() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String[] getFontConfigNames() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.font.FontConfigManager.fontConfigNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getFCLocaleStr() {
        // Байткод инструкций: 19
        // Строковые константы: ""
        // Вызовы методов: java.util.Locale.getDefault, java.util.Locale.getLanguage, java.util.Locale.getCountry, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native boolean getFontConfig(java.lang.String arg0, com.sun.javafx.font.FontConfigManager$FcCompFont[] arg1, boolean arg2);

    private static synchronized void initFontConfigLogFonts() {
        // Байткод инструкций: 238
        // Строковые константы: "Not using FontConfig", "Error: JavaFX detected no font..."
        // Числовые константы: 1000000
        // Вызовы методов: java.lang.System.nanoTime, com.sun.javafx.font.FontConfigManager.getFontConfigNames, com.sun.javafx.font.FontConfigManager$FcCompFont.<init>, java.lang.String.indexOf, java.lang.String.substring и другие...
        // Доступ к полям: com.sun.javafx.font.FontConfigManager.fontConfigFonts, com.sun.javafx.font.FontConfigManager.fontConfigFailed, com.sun.javafx.font.FontConfigManager.debugFonts, com.sun.javafx.font.FontConfigManager$FcCompFont.fcName, com.sun.javafx.font.FontConfigManager$FcCompFont.fcFamily
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native boolean populateMapsNative(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.Locale arg3);

    public static void populateMaps(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.Locale arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.font.FontConfigManager.populateMapsNative, com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.populateMaps
        // Доступ к полям: com.sun.javafx.font.FontConfigManager.useFontConfig, com.sun.javafx.font.FontConfigManager.fontConfigFailed, com.sun.javafx.font.FontConfigManager.useEmbeddedFontSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String mapFxToFcLogicalFamilyName(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "serif", "serif", "monospaced" и еще 2
        // Вызовы методов: java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.font.FontConfigManager$FcCompFont getFontConfigFont(java.lang.String arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.javafx.font.FontConfigManager.initFontConfigLogFonts, java.lang.String.toLowerCase, com.sun.javafx.font.FontConfigManager.mapFxToFcLogicalFamilyName, java.lang.String.equals, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.javafx.font.FontConfigManager.fontConfigFonts, com.sun.javafx.font.FontConfigManager$FcCompFont.fcFamily, com.sun.javafx.font.FontConfigManager$FcCompFont.style, com.sun.javafx.font.FontConfigManager.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDefaultFontPath() {
        // Байткод инструкций: 12
        // Строковые константы: "System"
        // Вызовы методов: com.sun.javafx.font.FontConfigManager.getFontConfigFont
        // Доступ к полям: com.sun.javafx.font.FontConfigManager.fontConfigFonts, com.sun.javafx.font.FontConfigManager.fontConfigFailed, com.sun.javafx.font.FontConfigManager.defaultFontFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ArrayList getFileNames(com.sun.javafx.font.FontConfigManager$FcCompFont arg0, boolean arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.ArrayList.<init>, java.util.ArrayList.add
        // Доступ к полям: com.sun.javafx.font.FontConfigManager$FcCompFont.allFonts, com.sun.javafx.font.FontConfigManager$FontConfigFont.fontFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ArrayList getFontNames(com.sun.javafx.font.FontConfigManager$FcCompFont arg0, boolean arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.ArrayList.<init>, java.util.ArrayList.add
        // Доступ к полям: com.sun.javafx.font.FontConfigManager$FcCompFont.allFonts, com.sun.javafx.font.FontConfigManager$FontConfigFont.fullName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 26
        // Строковые константы: "prism.debugfonts", "", "true" и еще 6
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.equals
        // Доступ к полям: com.sun.javafx.font.FontConfigManager.debugFonts, com.sun.javafx.font.FontConfigManager.useFontConfig, com.sun.javafx.font.FontConfigManager.useEmbeddedFontSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
