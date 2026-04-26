package com.sun.javafx.font.freetype;

// Декомпилировано с демаппингом из: com/sun/javafx/font/freetype/FTFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class FTFactory extends com.sun.javafx.font.PrismFontFactory {

    // ========== ПОЛЯ ==========
    static boolean LCD_SUPPORT;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.font.PrismFontFactory getFactory() {
        // Байткод инструкций: 88
        // Строковые константы: "Enabled", "Disabled"
        // Вызовы методов: com.sun.javafx.font.freetype.OSFreetype.FT_Init_FreeType, com.sun.javafx.font.freetype.FTFactory.<init>, com.sun.javafx.font.freetype.OSFreetype.FT_Library_Version, com.sun.javafx.font.freetype.OSFreetype.FT_Library_SetLcdFilter, com.sun.javafx.font.freetype.OSFreetype.FT_Done_FreeType и другие...
        // Доступ к полям: com.sun.javafx.font.freetype.FTFactory.LCD_SUPPORT, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private FTFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.font.PrismFontFile createFontFile(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.font.freetype.FTFontFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.text.GlyphLayout createGlyphLayout() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.font.freetype.OSFreetype.isPangoEnabled, com.sun.javafx.font.freetype.PangoGlyphLayout.<init>, com.sun.javafx.font.freetype.OSFreetype.isHarfbuzzEnabled, com.sun.javafx.font.freetype.HBGlyphLayout.<init>, com.sun.javafx.font.freetype.FTFactory$StubGlyphLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLCDTextSupported() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.isLCDTextSupported
        // Доступ к полям: com.sun.javafx.font.freetype.FTFactory.LCD_SUPPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean registerEmbeddedFont(java.lang.String arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.javafx.font.freetype.OSFreetype.FT_Init_FreeType, java.lang.String.getBytes, com.sun.javafx.font.freetype.OSFreetype.FT_New_Face, com.sun.javafx.font.freetype.OSFreetype.FT_Done_Face, com.sun.javafx.font.freetype.OSFreetype.FT_Done_FreeType и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
