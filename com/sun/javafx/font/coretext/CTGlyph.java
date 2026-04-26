package com.sun.javafx.font.coretext;

// Декомпилировано с демаппингом из: com/sun/javafx/font/coretext/CTGlyph.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CTGlyph implements com.sun.javafx.font.Glyph {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.coretext.CTFontStrike strike;
    private int glyphCode;
    private com.sun.javafx.font.coretext.CGRect bounds;
    private double xAdvance;
    private double yAdvance;
    private boolean drawShapes;
    private static boolean LCD_CONTEXT;
    private static boolean CACHE_CONTEXT;
    private static long cachedContextRef;
    private static final int BITMAP_WIDTH = 256;
    private static final int BITMAP_HEIGHT = 256;
    private static final int MAX_SIZE = 320;
    private static final long GRAY_COLORSPACE;
    private static final long RGB_COLORSPACE;

    // ========== МЕТОДЫ ==========

    CTGlyph(com.sun.javafx.font.coretext.CTFontStrike arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.strike, com.sun.javafx.font.coretext.CTGlyph.glyphCode, com.sun.javafx.font.coretext.CTGlyph.drawShapes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGlyphCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.glyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.RectBounds getBBox() {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getBBox, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.strike, com.sun.javafx.font.coretext.CTGlyph.glyphCode, com.sun.javafx.font.coretext.CGRect.origin, com.sun.javafx.font.coretext.CGPoint.x, com.sun.javafx.font.coretext.CGPoint.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkBounds() {
        // Байткод инструкций: 238
        // Числовые константы: 320.0, 320.0
        // Вызовы методов: com.sun.javafx.font.coretext.CGRect.<init>, com.sun.javafx.font.coretext.CTFontStrike.getSize, com.sun.javafx.font.coretext.CTFontStrike.getFontRef, com.sun.javafx.font.coretext.CGSize.<init>, com.sun.javafx.font.coretext.OS.CTFontGetAdvancesForGlyphs и другие...
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.bounds, com.sun.javafx.font.coretext.CTGlyph.strike, com.sun.javafx.font.coretext.CTGlyph.glyphCode, com.sun.javafx.font.coretext.CGSize.width, com.sun.javafx.font.coretext.CTGlyph.xAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.createGlyphOutline
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.strike, com.sun.javafx.font.coretext.CTGlyph.glyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long createContext(boolean arg0, int arg1, int arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.font.coretext.OS.CGBitmapContextCreate, com.sun.javafx.font.coretext.CTFontStrike.isSubPixelGlyph, com.sun.javafx.font.coretext.OS.CGContextSetAllowsFontSmoothing, com.sun.javafx.font.coretext.OS.CGContextSetAllowsAntialiasing, com.sun.javafx.font.coretext.OS.CGContextSetAllowsFontSubpixelPositioning и другие...
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.RGB_COLORSPACE, com.sun.javafx.font.coretext.OS.kCGBitmapByteOrder32Host, com.sun.javafx.font.coretext.CTGlyph.GRAY_COLORSPACE, com.sun.javafx.font.coretext.CTGlyph.strike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long getCachedContext(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.createContext
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.cachedContextRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private synchronized byte[] getImage(double arg0, double arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 179
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getFontRef, com.sun.javafx.font.coretext.CTGlyph.isLCDGlyph, com.sun.javafx.font.coretext.CTGlyph.getCachedContext, com.sun.javafx.font.coretext.CTGlyph.createContext, com.sun.javafx.font.coretext.OS.CGContextSetRGBFillColor и другие...
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.strike, com.sun.javafx.font.coretext.CTGlyph.LCD_CONTEXT, com.sun.javafx.font.coretext.CTFontStrike.matrix, com.sun.javafx.font.coretext.CTGlyph.CACHE_CONTEXT, com.sun.javafx.font.coretext.CGRect.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getPixelData() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.getPixelData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getPixelData(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds, com.sun.javafx.font.coretext.CTGlyph.getImage
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.bounds, com.sun.javafx.font.coretext.CGRect.origin, com.sun.javafx.font.coretext.CGPoint.x, com.sun.javafx.font.coretext.CGPoint.y, com.sun.javafx.font.coretext.CGRect.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAdvance() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.xAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelXAdvance() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.xAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelYAdvance() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.yAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getWidth() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds, com.sun.javafx.font.coretext.CTGlyph.isLCDGlyph
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.bounds, com.sun.javafx.font.coretext.CGRect.size, com.sun.javafx.font.coretext.CGSize.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.bounds, com.sun.javafx.font.coretext.CGRect.size, com.sun.javafx.font.coretext.CGSize.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginX() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.bounds, com.sun.javafx.font.coretext.CGRect.origin, com.sun.javafx.font.coretext.CGPoint.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginY() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.font.coretext.CTGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.bounds, com.sun.javafx.font.coretext.CGRect.size, com.sun.javafx.font.coretext.CGSize.height, com.sun.javafx.font.coretext.CGRect.origin, com.sun.javafx.font.coretext.CGPoint.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isLCDGlyph() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.font.coretext.CTFontStrike.getAAMode
        // Доступ к полям: com.sun.javafx.font.coretext.CTGlyph.strike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
