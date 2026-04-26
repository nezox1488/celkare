package com.sun.prism.impl.ps;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ps/CachingShapeRepState$MaskCache.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CachingShapeRepState$MaskCache {

    // ========== ПОЛЯ ==========
    private static final int MAX_MASK_DIM = 512;
    private static final int MAX_SIZE_IN_PIXELS = 4194304;
    private static java.util.Comparator comparator;
    private com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry[] entries;
    private int entriesSize;
    private int totalPixels;
    private com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry tmpKey;

    // ========== МЕТОДЫ ==========

    private CachingShapeRepState$MaskCache() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.<init>, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entries, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entriesSize, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.tmpKey, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.xformBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureSize(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addEntry(com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.ensureSize, java.util.Arrays.binarySearch, java.lang.System.arraycopy
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entriesSize, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entries, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeEntry(com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry arg0) {
        // Байткод инструкций: 134
        // Строковые константы: "Trying to remove a cached item...", "Trying to remove a cached item..."
        // Числовые константы: -Infinity, Infinity
        // Вызовы методов: java.util.Arrays.binarySearch, java.lang.IllegalStateException.<init>, com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight, java.lang.Math.nextAfter и другие...
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entries, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entriesSize, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.comparator, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.tmpKey, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.xformBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasRoom(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 34
        // Числовые константы: 0.5, 0.5, 4194304
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.totalPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean entryMatches(com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry arg0, com.sun.javafx.geom.Shape arg1, com.sun.prism.BasicStroke arg2, com.sun.javafx.geom.transform.BaseTransform arg3, boolean arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRepState.equalsIgnoreTranslation, java.lang.Object.equals, com.sun.prism.BasicStroke.equals
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.antialiasedShape, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.xform, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.shape, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void get(com.sun.prism.impl.ps.BaseShaderContext arg0, com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData arg1, com.sun.javafx.geom.Shape arg2, com.sun.prism.BasicStroke arg3, com.sun.javafx.geom.transform.BaseTransform arg4, com.sun.javafx.geom.RectBounds arg5, boolean arg6, boolean arg7) {
        // Байткод инструкций: 236
        // Строковые константы: "MaskTexData must be non-null", "CacheEntry should already be n..."
        // Числовые константы: -Infinity, Infinity
        // Вызовы методов: java.lang.InternalError.<init>, com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight, java.lang.Math.nextAfter, com.sun.javafx.geom.RectBounds.deriveWithNewBounds и другие...
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData.cacheEntry, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.tmpKey, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.xformBounds, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entries, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.entriesSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void unref(com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "MaskTexData must be non-null"
        // Вызовы методов: java.lang.InternalError.<init>, com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.removeEntry, com.sun.prism.Texture.dispose и другие...
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData.cacheEntry, com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData.maskTex, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.refCount, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.shape, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$static$0(com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry arg0, com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getWidth, java.lang.Float.compare, com.sun.javafx.geom.RectBounds.getHeight
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState$CacheEntry.xformBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
