package com.sun.javafx.font.directwrite;

// Декомпилировано с демаппингом из: com/sun/javafx/font/directwrite/DWFontStrike.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class DWFontStrike extends com.sun.javafx.font.PrismFontStrike {

    // ========== ПОЛЯ ==========
    com.sun.javafx.font.directwrite.DWRITE_MATRIX matrix;
    static final boolean SUBPIXEL_ON;
    static final boolean SUBPIXEL_Y;
    static final boolean SUBPIXEL_NATIVE;

    // ========== МЕТОДЫ ==========

    DWFontStrike(com.sun.javafx.font.directwrite.DWFontFile arg0, float arg1, com.sun.javafx.geom.transform.BaseTransform arg2, int arg3, com.sun.javafx.font.FontStrikeDesc arg4) {
        // Байткод инструкций: 99
        // Вызовы методов: com.sun.javafx.font.PrismFontStrike.<init>, com.sun.javafx.font.PrismFontFactory.getFontSizeLimit, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.font.directwrite.DWFontStrike.getTransform, com.sun.javafx.font.directwrite.DWRITE_MATRIX.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontStrike.drawShapes, com.sun.javafx.font.directwrite.DWFontStrike.matrix, com.sun.javafx.font.directwrite.DWRITE_MATRIX.m11, com.sun.javafx.font.directwrite.DWRITE_MATRIX.m12, com.sun.javafx.font.directwrite.DWRITE_MATRIX.m21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.font.DisposerRecord createDisposer(com.sun.javafx.font.FontStrikeDesc arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getQuantizedPosition(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 89
        // Числовые константы: 0.66, 0.33, 0.66, 0.33
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getAAMode, java.lang.Math.round, com.sun.javafx.font.PrismFontStrike.getQuantizedPosition и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontStrike.SUBPIXEL_ON, com.sun.javafx.font.directwrite.DWFontStrike.matrix, com.sun.javafx.font.directwrite.DWFontStrike.SUBPIXEL_NATIVE, com.sun.javafx.geom.Point2D.x, com.sun.javafx.font.directwrite.DWFontStrike.SUBPIXEL_Y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.sun.javafx.font.directwrite.IDWriteFontFace getFontFace() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getFontResource, com.sun.javafx.font.directwrite.DWFontFile.getFontFace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.RectBounds getBBox(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getFontResource, com.sun.javafx.font.directwrite.DWFontStrike.getSize, com.sun.javafx.font.directwrite.DWFontFile.getBBox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getUpem() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getFontResource, com.sun.javafx.font.directwrite.DWFontFile.getUnitsPerEm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.sun.javafx.geom.Path2D createGlyphOutline(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getFontResource, com.sun.javafx.font.directwrite.DWFontStrike.getSize, com.sun.javafx.font.directwrite.DWFontFile.getGlyphOutline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.font.Glyph createGlyph(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.DWFontStrike.drawShapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
