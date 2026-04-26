package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PrismFontLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrismFontLoader extends com.sun.javafx.tk.FontLoader {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.font.PrismFontLoader theInstance;
    private boolean embeddedFontsLoaded;
    com.sun.javafx.font.FontFactory installedFontFactory;

    // ========== МЕТОДЫ ==========

    public PrismFontLoader() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.FontLoader.<init>
        // Доступ к полям: com.sun.javafx.font.PrismFontLoader.embeddedFontsLoaded, com.sun.javafx.font.PrismFontLoader.installedFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.font.PrismFontLoader getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.font.PrismFontLoader.theInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Properties loadEmbeddedFontDefinitions() {
        // Байткод инструкций: 60
        // Строковые константы: "META-INF/fonts.mf"
        // Вызовы методов: java.util.Properties.<init>, java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.ClassLoader.getResource, java.net.URL.openStream и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void loadEmbeddedFonts() {
        // Байткод инструкций: 92
        // Строковые константы: "/"
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, com.sun.javafx.font.FontFactory.hasPermission, com.sun.javafx.font.PrismFontLoader.loadEmbeddedFontDefinitions, java.util.Properties.keys, java.lang.Thread.currentThread и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontLoader.embeddedFontsLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.text.Font[] createFonts(com.sun.javafx.font.PGFont[] arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.createFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.text.Font[] loadFont(java.io.InputStream arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, com.sun.javafx.font.FontFactory.loadEmbeddedFont, com.sun.javafx.font.PrismFontLoader.createFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.text.Font[] loadFont(java.lang.String arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, com.sun.javafx.font.FontFactory.loadEmbeddedFont, com.sun.javafx.font.PrismFontLoader.createFonts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.text.Font createFont(com.sun.javafx.font.PGFont arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.font.PGFont.getName, com.sun.javafx.font.PGFont.getFamilyName, com.sun.javafx.font.PGFont.getStyleName, com.sun.javafx.font.PGFont.getSize, com.sun.javafx.scene.text.FontHelper.nativeFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getFamilies() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.loadEmbeddedFonts, com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, com.sun.javafx.font.FontFactory.getFontFamilyNames, java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getFontNames() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.loadEmbeddedFonts, com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, com.sun.javafx.font.FontFactory.getFontFullNames, java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getFontNames(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.loadEmbeddedFonts, com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, com.sun.javafx.font.FontFactory.getFontFullNames, java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.text.Font font(java.lang.String arg0, javafx.scene.text.FontWeight arg1, javafx.scene.text.FontPosture arg2, float arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, com.sun.javafx.font.FontFactory.isPlatformFont, com.sun.javafx.font.PrismFontLoader.loadEmbeddedFonts, javafx.scene.text.FontWeight.ordinal, com.sun.javafx.font.FontFactory.createFont и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontLoader.embeddedFontsLoaded, javafx.scene.text.FontWeight.BOLD, javafx.scene.text.FontPosture.ITALIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void loadFont(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.getFontFactoryFromPipeline, javafx.scene.text.Font.getName, com.sun.javafx.font.FontFactory.isPlatformFont, com.sun.javafx.font.PrismFontLoader.loadEmbeddedFonts, javafx.scene.text.Font.getSize
        // Доступ к полям: com.sun.javafx.font.PrismFontLoader.embeddedFontsLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.FontMetrics getFontMetrics(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.scene.text.FontHelper.getNativeFont, com.sun.javafx.font.PrismFontUtils.getFontMetrics, com.sun.javafx.font.Metrics.getAscent, com.sun.javafx.font.Metrics.getXHeight, com.sun.javafx.font.Metrics.getDescent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getCharWidth(char arg0, javafx.scene.text.Font arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.scene.text.FontHelper.getNativeFont, com.sun.javafx.font.PrismFontUtils.getCharWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getSystemFontSize() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getSystemFontSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private com.sun.javafx.font.FontFactory getFontFactoryFromPipeline() {
        // Байткод инструкций: 46
        // Строковые константы: "com.sun.prism.GraphicsPipeline", "getPipeline", "getFontFactory"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke
        // Доступ к полям: com.sun.javafx.font.PrismFontLoader.installedFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
