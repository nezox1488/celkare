package com.sun.javafx.font.directwrite;

// Декомпилировано с демаппингом из: com/sun/javafx/font/directwrite/DWGlyph.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DWGlyph implements com.sun.javafx.font.Glyph {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.directwrite.DWFontStrike strike;
    private com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS metrics;
    private com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN run;
    private float pixelXAdvance;
    private float pixelYAdvance;
    private com.sun.javafx.font.directwrite.RECT rect;
    private boolean drawShapes;
    private byte[][] pixelData;
    private com.sun.javafx.font.directwrite.RECT[] rects;
    private static final boolean CACHE_TARGET = 1;
    private static com.sun.javafx.font.directwrite.IWICBitmap cachedBitmap;
    private static com.sun.javafx.font.directwrite.ID2D1RenderTarget cachedTarget;
    private static final int BITMAP_WIDTH = 256;
    private static final int BITMAP_HEIGHT = 256;
    private static final int BITMAP_PIXEL_FORMAT = 8;
    private static com.sun.javafx.font.directwrite.D2D1_COLOR_F BLACK;
    private static com.sun.javafx.font.directwrite.D2D1_COLOR_F WHITE;
    private static com.sun.javafx.font.directwrite.D2D1_MATRIX_3X2_F D2D2_MATRIX_IDENTITY;
    public static final int SHORTMASK = 65535;

    // ========== МЕТОДЫ ==========

    DWGlyph(com.sun.javafx.font.directwrite.DWFontStrike arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.font.directwrite.DWFontStrike.getFontFace, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN.<init>, com.sun.javafx.font.directwrite.DWFontStrike.getSize и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.strike, com.sun.javafx.font.directwrite.DWGlyph.drawShapes, com.sun.javafx.font.directwrite.DWFontStrike.SUBPIXEL_Y, com.sun.javafx.font.directwrite.DWGlyph.pixelData, com.sun.javafx.font.directwrite.DWGlyph.rects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkMetrics() {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getFontFace, com.sun.javafx.font.directwrite.IDWriteFontFace.GetDesignGlyphMetrics, com.sun.javafx.font.directwrite.DWFontStrike.getUpem, com.sun.javafx.font.directwrite.DWFontStrike.getSize, com.sun.javafx.geom.Point2D.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.metrics, com.sun.javafx.font.directwrite.DWGlyph.strike, com.sun.javafx.font.directwrite.DWGlyph.run, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN.glyphIndices, com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS.advanceWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkBounds() {
        // Байткод инструкций: 89
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.createAnalysis, com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis.GetAlphaTextureBounds, com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis.Release, com.sun.javafx.font.directwrite.RECT.<init> и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.rect, com.sun.javafx.font.directwrite.RECT.right, com.sun.javafx.font.directwrite.RECT.left, com.sun.javafx.font.directwrite.RECT.bottom, com.sun.javafx.font.directwrite.RECT.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getLCDMask(float arg0, float arg1) {
        // Байткод инструкций: 91
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.createAnalysis, com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis.GetAlphaTextureBounds, com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis.CreateAlphaTexture, com.sun.javafx.font.directwrite.DWGlyph.getD2DMask, com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis.Release и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.rect, com.sun.javafx.font.directwrite.RECT.right, com.sun.javafx.font.directwrite.RECT.left, com.sun.javafx.font.directwrite.RECT.bottom, com.sun.javafx.font.directwrite.RECT.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] getD2DMask(float arg0, float arg1, boolean arg2) {
        // Байткод инструкций: 356
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkBounds, com.sun.javafx.font.directwrite.DWGlyph.getWidth, com.sun.javafx.font.directwrite.DWGlyph.getHeight, com.sun.javafx.font.directwrite.DWGlyph.getCachedBitmap, com.sun.javafx.font.directwrite.DWGlyph.getCachedRenderingTarget и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.run, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN.fontFace, com.sun.javafx.font.directwrite.DWGlyph.rect, com.sun.javafx.font.directwrite.RECT.left, com.sun.javafx.font.directwrite.RECT.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis createAnalysis(float arg0, float arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getDWriteFactory, com.sun.javafx.font.directwrite.IDWriteFactory.CreateGlyphRunAnalysis
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.run, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN.fontFace, com.sun.javafx.font.directwrite.DWFontStrike.SUBPIXEL_Y, com.sun.javafx.font.directwrite.DWGlyph.strike, com.sun.javafx.font.directwrite.DWFontStrike.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IWICBitmap getCachedBitmap() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.createBitmap
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.cachedBitmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.ID2D1RenderTarget getCachedRenderingTarget() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.getCachedBitmap, com.sun.javafx.font.directwrite.DWGlyph.createRenderingTarget
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.cachedTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IWICBitmap createBitmap(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFactory.getWICFactory, com.sun.javafx.font.directwrite.IWICImagingFactory.CreateBitmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.ID2D1RenderTarget createRenderingTarget(com.sun.javafx.font.directwrite.IWICBitmap arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.font.directwrite.D2D1_RENDER_TARGET_PROPERTIES.<init>, com.sun.javafx.font.directwrite.DWFactory.getD2DFactory, com.sun.javafx.font.directwrite.ID2D1Factory.CreateWicBitmapRenderTarget
        // Доступ к полям: com.sun.javafx.font.directwrite.D2D1_RENDER_TARGET_PROPERTIES.type, com.sun.javafx.font.directwrite.D2D1_RENDER_TARGET_PROPERTIES.pixelFormat, com.sun.javafx.font.directwrite.D2D1_PIXEL_FORMAT.format, com.sun.javafx.font.directwrite.D2D1_PIXEL_FORMAT.alphaMode, com.sun.javafx.font.directwrite.D2D1_RENDER_TARGET_PROPERTIES.dpiX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getGlyphCode() {
        // Байткод инструкций: 6
        // Числовые константы: 65535
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.run, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN.glyphIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.RectBounds getBBox() {
        // Байткод инструкций: 9
        // Числовые константы: 65535
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getBBox
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.strike, com.sun.javafx.font.directwrite.DWGlyph.run, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN.glyphIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAdvance() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkMetrics, com.sun.javafx.font.directwrite.DWFontStrike.getUpem, com.sun.javafx.font.directwrite.DWFontStrike.getSize
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.metrics, com.sun.javafx.font.directwrite.DWGlyph.strike, com.sun.javafx.font.directwrite.DWRITE_GLYPH_METRICS.advanceWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 9
        // Числовые константы: 65535
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.createGlyphOutline
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.strike, com.sun.javafx.font.directwrite.DWGlyph.run, com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN.glyphIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getPixelData() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.getPixelData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getPixelData(int arg0) {
        // Байткод инструкций: 78
        // Числовые константы: 0.66, 0.33, 0.33, 0.66
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.isLCDGlyph, com.sun.javafx.font.directwrite.DWGlyph.getLCDMask, com.sun.javafx.font.directwrite.DWGlyph.getD2DMask и другие...
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.pixelData, com.sun.javafx.font.directwrite.DWGlyph.rects, com.sun.javafx.font.directwrite.DWGlyph.rect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getPixelXAdvance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkMetrics
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.pixelXAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelYAdvance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkMetrics
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.pixelYAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getWidth() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkBounds, com.sun.javafx.font.directwrite.DWGlyph.isLCDGlyph
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.rect, com.sun.javafx.font.directwrite.RECT.right, com.sun.javafx.font.directwrite.RECT.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.rect, com.sun.javafx.font.directwrite.RECT.bottom, com.sun.javafx.font.directwrite.RECT.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginX() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.rect, com.sun.javafx.font.directwrite.RECT.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginY() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.directwrite.DWGlyph.checkBounds
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.rect, com.sun.javafx.font.directwrite.RECT.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isLCDGlyph() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.font.directwrite.DWFontStrike.getAAMode
        // Доступ к полям: com.sun.javafx.font.directwrite.DWGlyph.strike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
