package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/GlyphCache.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GlyphCache {

    // ========== ПОЛЯ ==========
    private static final int WIDTH;
    private static final int HEIGHT;
    private static java.nio.ByteBuffer emptyMask;
    private final com.sun.prism.impl.BaseContext context;
    private final com.sun.javafx.font.FontStrike strike;
    private static final int SEGSHIFT = 5;
    private static final int SEGSIZE = 32;
    private static final int SEGMASK = 31;
    java.util.HashMap glyphDataMap;
    private static final int SUBPIXEL_SHIFT = 27;
    private com.sun.prism.impl.packrect.RectanglePacker packer;
    private boolean isLCDCache;
    static java.util.WeakHashMap greyPackerMap;
    static java.util.WeakHashMap lcdPackerMap;

    // ========== МЕТОДЫ ==========

    public GlyphCache(com.sun.prism.impl.BaseContext arg0, com.sun.javafx.font.FontStrike arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.sun.javafx.font.FontStrike.getAAMode, java.util.WeakHashMap.get, com.sun.prism.impl.BaseContext.getResourceFactory и другие...
        // Доступ к полям: com.sun.prism.impl.GlyphCache.glyphDataMap, com.sun.prism.impl.GlyphCache.context, com.sun.prism.impl.GlyphCache.strike, com.sun.prism.impl.GlyphCache.isLCDCache, com.sun.prism.impl.GlyphCache.lcdPackerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void render(com.sun.prism.impl.BaseContext arg0, com.sun.javafx.scene.text.GlyphList arg1, float arg2, float arg3, int arg4, int arg5, com.sun.prism.paint.Color arg6, com.sun.prism.paint.Color arg7, com.sun.javafx.geom.transform.BaseTransform arg8, com.sun.javafx.geom.BaseBounds arg9) {
        // Байткод инструкций: 158
        // Числовые константы: 16777215, 65535
        // Вызовы методов: com.sun.prism.impl.BaseContext.getLCDBuffer, com.sun.prism.RTTexture.getPhysicalWidth, com.sun.prism.RTTexture.getPhysicalHeight, com.sun.prism.impl.GlyphCache.getBackingStore, com.sun.prism.impl.BaseContext.getVertexBuffer и другие...
        // Доступ к полям: com.sun.prism.impl.GlyphCache.isLCDCache, com.sun.prism.impl.GlyphCache.strike, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addDataToQuad(com.sun.prism.impl.GlyphCache$GlyphData arg0, com.sun.prism.impl.VertexBuffer arg1, com.sun.prism.Texture arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 168
        // Числовые константы: 3.0, 3.0, 3.0
        // Вызовы методов: java.lang.Math.round, com.sun.prism.impl.GlyphCache$GlyphData.getRect, com.sun.prism.impl.GlyphCache$GlyphData.getBlankBoundary, com.sun.prism.impl.GlyphCache$GlyphData.getOriginX, com.sun.prism.impl.GlyphCache$GlyphData.getOriginY и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.prism.impl.GlyphCache.isLCDCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getBackingStore() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.packrect.RectanglePacker.getBackingStore
        // Доступ к полям: com.sun.prism.impl.GlyphCache.packer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.clear
        // Доступ к полям: com.sun.prism.impl.GlyphCache.glyphDataMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearAll() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.BaseContext.flushVertexBuffer, com.sun.prism.impl.BaseContext.clearGlyphCaches, com.sun.prism.impl.packrect.RectanglePacker.clear
        // Доступ к полям: com.sun.prism.impl.GlyphCache.context, com.sun.prism.impl.GlyphCache.packer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.impl.GlyphCache$GlyphData getCachedGlyph(int arg0, int arg1) {
        // Байткод инструкций: 237
        // Строковые константы: "Font Glyph Cache Cleared"
        // Вызовы методов: java.lang.Integer.valueOf, java.util.HashMap.get, java.util.HashMap.put, com.sun.javafx.font.FontStrike.getGlyph, com.sun.javafx.font.Glyph.getPixelData и другие...
        // Доступ к полям: com.sun.prism.impl.GlyphCache.glyphDataMap, com.sun.prism.impl.GlyphCache.strike, com.sun.prism.impl.GlyphCache.packer, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.prism.impl.PrismSettings.verbose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void disposePackerForContext(com.sun.prism.impl.BaseContext arg0, java.util.WeakHashMap arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.WeakHashMap.remove, com.sun.prism.impl.packrect.RectanglePacker.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disposeForContext(com.sun.prism.impl.BaseContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.impl.GlyphCache.disposePackerForContext
        // Доступ к полям: com.sun.prism.impl.GlyphCache.greyPackerMap, com.sun.prism.impl.GlyphCache.lcdPackerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
