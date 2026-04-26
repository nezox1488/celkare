package com.sun.javafx.font.freetype;

// Декомпилировано с демаппингом из: com/sun/javafx/font/freetype/FTGlyph.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FTGlyph implements com.sun.javafx.font.Glyph {

    // ========== ПОЛЯ ==========
    com.sun.javafx.font.freetype.FTFontStrike strike;
    int glyphCode;
    byte[] buffer;
    com.sun.javafx.font.freetype.FT_Bitmap bitmap;
    int bitmap_left;
    int bitmap_top;
    float advanceX;
    float advanceY;
    float userAdvance;
    boolean lcd;

    // ========== МЕТОДЫ ==========

    FTGlyph(com.sun.javafx.font.freetype.FTFontStrike arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.strike, com.sun.javafx.font.freetype.FTGlyph.glyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGlyphCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.glyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void init() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.freetype.FTFontStrike.initGlyph
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.bitmap, com.sun.javafx.font.freetype.FTGlyph.strike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getBBox() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.font.freetype.FTFontStrike.getFontResource, com.sun.javafx.font.freetype.FTFontStrike.getSize, com.sun.javafx.font.freetype.FTFontFile.getGlyphBoundingBox, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.strike, com.sun.javafx.font.freetype.FTGlyph.glyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAdvance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.userAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.freetype.FTFontStrike.createGlyphOutline
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.strike, com.sun.javafx.font.freetype.FTGlyph.glyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getPixelData() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getPixelData(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getPixelXAdvance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.advanceX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelYAdvance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.advanceY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getWidth() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.bitmap, com.sun.javafx.font.freetype.FT_Bitmap.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.bitmap, com.sun.javafx.font.freetype.FT_Bitmap.rows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginX() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.bitmap_left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginY() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.freetype.FTGlyph.init
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.bitmap_top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isLCDGlyph() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.freetype.FTGlyph.lcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
