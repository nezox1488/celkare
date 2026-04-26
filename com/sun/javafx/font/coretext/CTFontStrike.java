package com.sun.javafx.font.coretext;

// Декомпилировано с демаппингом из: com/sun/javafx/font/coretext/CTFontStrike.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CTFontStrike extends com.sun.javafx.font.PrismFontStrike {

    // ========== ПОЛЯ ==========
    private long fontRef;
    com.sun.javafx.font.coretext.CGAffineTransform matrix;
    static final float SUBPIXEL4_SIZE = 12.0;
    static final float SUBPIXEL3_SIZE = 18.0;
    static final float SUBPIXEL2_SIZE = 34.0;
    private static final boolean SUBPIXEL;

    // ========== МЕТОДЫ ==========

    CTFontStrike(com.sun.javafx.font.coretext.CTFontFile arg0, float arg1, com.sun.javafx.geom.transform.BaseTransform arg2, int arg3, com.sun.javafx.font.FontStrikeDesc arg4) {
        // Байткод инструкций: 158
        // Вызовы методов: com.sun.javafx.font.PrismFontStrike.<init>, com.sun.javafx.font.PrismFontFactory.getFontSizeLimit, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.font.coretext.CTFontStrike.getTransform, com.sun.javafx.font.coretext.CGAffineTransform.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontStrike.drawShapes, com.sun.javafx.font.coretext.CTFontStrike.matrix, com.sun.javafx.font.coretext.CGAffineTransform.a, com.sun.javafx.font.coretext.CGAffineTransform.b, com.sun.javafx.font.coretext.CGAffineTransform.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getFontRef() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontStrike.fontRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected com.sun.javafx.font.DisposerRecord createDisposer(com.sun.javafx.font.FontStrikeDesc arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getFontResource, com.sun.javafx.font.coretext.CTStrikeDisposer.<init>
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontStrike.fontRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.font.Glyph createGlyph(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.<init>
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontStrike.drawShapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getQuantizedPosition(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 138
        // Числовые константы: 12.0, 0.75, 0.5, 0.25, 18.0 и еще 4
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getSize, java.lang.Math.round, com.sun.javafx.font.coretext.CTFontStrike.getAAMode, com.sun.javafx.font.PrismFontStrike.getQuantizedPosition и другие...
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontStrike.SUBPIXEL, com.sun.javafx.font.coretext.CTFontStrike.matrix, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    float getSubPixelPosition(int arg0) {
        // Байткод инструкций: 71
        // Числовые константы: 12.0, 0.75, 0.5, 0.25, 18.0 и еще 4
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getSize, com.sun.javafx.font.coretext.CTFontStrike.getAAMode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    boolean isSubPixelGlyph() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.font.coretext.CTFontStrike.SUBPIXEL, com.sun.javafx.font.coretext.CTFontStrike.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.Path2D createGlyphOutline(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getFontResource, com.sun.javafx.font.coretext.CTFontStrike.getSize, com.sun.javafx.font.coretext.CTFontFile.getGlyphOutline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.coretext.CGRect getBBox(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getFontResource, com.sun.javafx.font.coretext.CTFontStrike.getSize, com.sun.javafx.font.coretext.CTFontFile.getBBox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
