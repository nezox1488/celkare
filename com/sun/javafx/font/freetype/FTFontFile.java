package com.sun.javafx.font.freetype;

// Декомпилировано с демаппингом из: com/sun/javafx/font/freetype/FTFontFile.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FTFontFile extends com.sun.javafx.font.PrismFontFile {

    // ========== ПОЛЯ ==========
    private long library;
    private long face;
    private com.sun.javafx.font.freetype.FTDisposer disposer;

    // ========== МЕТОДЫ ==========

    FTFontFile(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.<init>, com.sun.javafx.font.freetype.FTFontFile.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void init() throws java.lang.Exception {
        // Байткод инструкций: 81
        // Вызовы методов: com.sun.javafx.font.freetype.OSFreetype.FT_Init_FreeType, java.lang.Exception.<init>, com.sun.javafx.font.freetype.OSFreetype.FT_Library_SetLcdFilter, com.sun.javafx.font.freetype.FTFontFile.getFileName, com.sun.javafx.font.freetype.FTFontFile.getFontIndex и другие...
        // Доступ к полям: com.sun.javafx.font.freetype.FTFontFile.library, com.sun.javafx.font.freetype.FTFactory.LCD_SUPPORT, com.sun.javafx.font.freetype.FTFontFile.face, com.sun.javafx.font.freetype.FTFontFile.disposer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.font.PrismFontStrike createStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2, com.sun.javafx.font.FontStrikeDesc arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.freetype.FTFontStrike.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected synchronized int[] createGlyphBoundingBox(int arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.font.freetype.OSFreetype.FT_Load_Glyph, com.sun.javafx.font.freetype.OSFreetype.getGlyphSlot и другие...
        // Доступ к полям: com.sun.javafx.font.freetype.FTFontFile.face, com.sun.javafx.font.freetype.FT_GlyphSlotRec.metrics, com.sun.javafx.font.freetype.FT_Glyph_Metrics.horiBearingX, com.sun.javafx.font.freetype.FT_Glyph_Metrics.horiBearingY, com.sun.javafx.font.freetype.FT_Glyph_Metrics.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized com.sun.javafx.geom.Path2D createGlyphOutline(int arg0, float arg1) {
        // Байткод инструкций: 26
        // Числовые константы: 64.0
        // Вызовы методов: com.sun.javafx.font.freetype.OSFreetype.FT_Set_Char_Size, com.sun.javafx.font.freetype.OSFreetype.FT_Load_Glyph, com.sun.javafx.font.freetype.OSFreetype.FT_Outline_Decompose
        // Доступ к полям: com.sun.javafx.font.freetype.FTFontFile.face
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized void initGlyph(com.sun.javafx.font.freetype.FTGlyph arg0, com.sun.javafx.font.freetype.FTFontStrike arg1) {
        // Байткод инструкций: 248
        // Числовые константы: 64.0, 196608, 64.0, 64.0, 65536.0
        // Вызовы методов: com.sun.javafx.font.freetype.FTFontStrike.getSize, com.sun.javafx.font.freetype.FT_Bitmap.<init>, com.sun.javafx.font.freetype.OSFreetype.FT_Set_Char_Size, com.sun.javafx.font.freetype.FTFontStrike.getAAMode, com.sun.javafx.font.freetype.OSFreetype.FT_Set_Transform и другие...
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.buffer, com.sun.javafx.font.freetype.FTGlyph.bitmap, com.sun.javafx.font.freetype.FTFontFile.face, com.sun.javafx.font.freetype.FTFactory.LCD_SUPPORT, com.sun.javafx.font.freetype.FTFontStrike.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
