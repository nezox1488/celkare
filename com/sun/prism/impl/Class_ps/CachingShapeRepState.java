package com.sun.prism.impl.ps;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ps/CachingShapeRepState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CachingShapeRepState {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.geom.transform.BaseTransform IDENT;
    private static final com.sun.prism.impl.ps.CachingShapeRepState$MaskCache maskCache;
    private static final int CACHE_THRESHOLD = 2;
    private int renderCount;
    private java.lang.Boolean tryCache;
    private com.sun.javafx.geom.transform.BaseTransform lastXform;
    private final com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData texData;
    private float[] bbox;
    private final java.lang.Object disposerReferent;
    private final com.sun.prism.impl.Disposer$Record disposerRecord;

    // ========== МЕТОДЫ ==========

    private static boolean equalsIgnoreTranslation(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMyy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    CachingShapeRepState() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData.<init>, com.sun.prism.impl.ps.CachingShapeRepState$CSRDisposerRecord.<init>, com.sun.prism.impl.Disposer.addRecord
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState.disposerReferent, com.sun.prism.impl.ps.CachingShapeRepState.texData, com.sun.prism.impl.ps.CachingShapeRepState.disposerRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fillNoCache(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Graphics.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void drawNoCache(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Graphics.draw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void invalidate() {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState.renderCount, com.sun.prism.impl.ps.CachingShapeRepState.tryCache, com.sun.prism.impl.ps.CachingShapeRepState.lastXform, com.sun.prism.impl.ps.CachingShapeRepState.bbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invalidateMaskTexData() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRepState$MaskCache.unref
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState.tryCache, com.sun.prism.impl.ps.CachingShapeRepState.lastXform, com.sun.prism.impl.ps.CachingShapeRepState.maskCache, com.sun.prism.impl.ps.CachingShapeRepState.texData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void render(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.RectBounds arg2, com.sun.prism.BasicStroke arg3) {
        // Байткод инструкций: 431
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.prism.impl.ps.CachingShapeRepState.equalsIgnoreTranslation, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.prism.impl.ps.CachingShapeRepState.invalidateMaskTexData и другие...
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRepState.lastXform, com.sun.prism.impl.ps.CachingShapeRepState.renderCount, com.sun.prism.impl.ps.CachingShapeRepState.texData, com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData.cacheEntry, com.sun.prism.impl.ps.CachingShapeRepState$MaskTexData.maskTex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispose() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRepState.invalidate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
