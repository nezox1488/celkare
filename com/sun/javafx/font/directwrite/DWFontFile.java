package com.sun.javafx.font.directwrite;

// Декомпилировано с демаппингом из: com/sun/javafx/font/directwrite/DWFontFile.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class DWFontFile extends com.sun.javafx.font.PrismFontFile {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.directwrite.IDWriteFontFace fontFace;
    private com.sun.javafx.font.directwrite.DWDisposer disposer;

    // ========== МЕТОДЫ ==========

    DWFontFile(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) throws java.lang.Exception {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.<init>, com.sun.javafx.font.directwrite.DWFontFile.createFontFace, java.io.PrintStream.println, com.sun.javafx.font.directwrite.DWDisposer.<init>, com.sun.javafx.font.Disposer.addRecord
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontFile.fontFace, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err, com.sun.javafx.font.directwrite.DWFontFile.disposer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.font.directwrite.IDWriteFontFace createEmbeddedFontFace() {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getDWriteFactory, com.sun.javafx.font.directwrite.DWFontFile.getFileName, com.sun.javafx.font.directwrite.IDWriteFactory.CreateFontFileReference, com.sun.javafx.font.directwrite.IDWriteFontFile.Analyze, com.sun.javafx.font.directwrite.DWFontFile.getFontIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.directwrite.IDWriteFontFace createFontFace() {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontFile.isEmbeddedFont, com.sun.javafx.font.directwrite.DWFontFile.createEmbeddedFontFace, com.sun.javafx.font.directwrite.DWFactory.getFontCollection, com.sun.javafx.font.directwrite.DWFontFile.getFamilyName, com.sun.javafx.font.directwrite.IDWriteFontCollection.FindFamilyName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteFontFace getFontFace() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontFile.fontFace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.Path2D getGlyphOutline(int arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.font.directwrite.IDWriteFontFace.GetGlyphRunOutline
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontFile.fontFace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.RectBounds getBBox(int arg0, float arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontFile.getGlyphBoundingBox, com.sun.javafx.geom.RectBounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int[] createGlyphBoundingBox(int arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.javafx.font.directwrite.IDWriteFontFace.GetDesignGlyphMetrics и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontFile.fontFace, com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS.leftSideBearing, com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS.verticalOriginY, com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS.advanceHeight, com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS.bottomSideBearing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.font.PrismFontStrike createStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2, com.sun.javafx.font.FontStrikeDesc arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected synchronized void disposeOnShutdown() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.font.directwrite.DWDisposer.dispose, com.sun.javafx.font.directwrite.IDWriteFontFace.Release, java.io.PrintStream.println, com.sun.javafx.font.PrismFontFile.disposeOnShutdown
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontFile.fontFace, com.sun.javafx.font.directwrite.DWFontFile.disposer, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
