package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontConfigManager$EmbeddedFontSupport.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FontConfigManager$EmbeddedFontSupport {

    // ========== ПОЛЯ ==========
    private static java.lang.String fontDirProp;
    private static java.lang.String fontDir;
    private static boolean fontDirFromJRE;
    static java.lang.String[] jreFontsProperties;

    // ========== МЕТОДЫ ==========

    private FontConfigManager$EmbeddedFontSupport() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void initEmbeddedFonts() {
        // Байткод инструкций: 53
        // Строковые константы: "prism.fontdir", "java.home", "lib/fonts" и еще 1
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>, java.io.File.exists, java.io.File.getPath, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.fontDirProp, com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.fontDir, com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.fontDirFromJRE, com.sun.javafx.font.FontConfigManager.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getStyleStr(int arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "regular", "bold", "italic" и еще 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean exists(java.io.File arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void initLogicalFonts(com.sun.javafx.font.FontConfigManager$FcCompFont[] arg0) {
        // Байткод инструкций: 184
        // Строковые константы: "logicalfonts.properties", "Using fallback implied logical..."
        // Вызовы методов: java.util.Properties.<init>, java.io.File.<init>, java.io.File.exists, java.io.FileInputStream.<init>, java.util.Properties.load и другие...
        // Доступ к полям: com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.fontDir, com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.fontDirFromJRE, com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.jreFontsProperties, com.sun.javafx.font.FontConfigManager.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void populateMaps(java.util.HashMap arg0, java.util.HashMap arg1, java.util.HashMap arg2, java.util.Locale arg3) {
        // Байткод инструкций: 119
        // Строковые константы: "maxFont", ""
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.util.Properties.<init>, java.security.AccessController.doPrivileged, java.util.Properties.isEmpty, java.util.Properties.getProperty, java.lang.Integer.parseInt и другие...
        // Доступ к полям: com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.fontDir, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$populateMaps$2(java.util.Properties arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Fall back to opening the files"
        // Вызовы методов: java.io.FileInputStream.<init>, java.util.Properties.load, java.io.FileInputStream.close, java.util.Properties.clear, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.fontDir, com.sun.javafx.font.FontConfigManager.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$exists$1(java.io.File arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.File.exists, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FontConfigManager$EmbeddedFontSupport.initEmbeddedFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
