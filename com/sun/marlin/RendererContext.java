package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/RendererContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class RendererContext extends com.sun.util.reentrant.ReentrantContext implements com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicInteger CTX_COUNT;
    private final java.lang.Object cleanerObj;
    public boolean dirty;
    public final float[] float6;
    final com.sun.marlin.Curve curve;
    public final com.sun.marlin.TransformingPathConsumer2D transformerPC2D;
    private java.lang.ref.WeakReference refPath2D;
    public final com.sun.marlin.Renderer renderer;
    public final com.sun.marlin.Stroker stroker;
    public final com.sun.marlin.CollinearSimplifier simplifier;
    public final com.sun.marlin.PathSimplifier pathSimplifier;
    public final com.sun.marlin.Dasher dasher;
    int stroking;
    public boolean doClip;
    boolean closedPath;
    public final double[] clipRect;
    public double clipInvScale;
    public final com.sun.marlin.TransformingPathConsumer2D$CurveBasicMonotonizer monotonizer;
    final com.sun.marlin.TransformingPathConsumer2D$CurveClipSplitter curveClipSplitter;
    final com.sun.marlin.RendererContext$RendererSharedMemory rdrMem;
    private com.sun.marlin.RendererNoAA rendererNoAA;
    public final com.sun.javafx.geom.Rectangle clip;
    public com.sun.marlin.MaskMarlinAlphaConsumer consumer;
    private final com.sun.marlin.IntArrayCache cleanIntCache;
    private final com.sun.marlin.IntArrayCache dirtyIntCache;
    private final com.sun.marlin.DoubleArrayCache dirtyDoubleCache;
    private final com.sun.marlin.ByteArrayCache dirtyByteCache;
    final com.sun.marlin.RendererStats stats;

    // ========== МЕТОДЫ ==========

    public static com.sun.marlin.RendererContext createContext() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.getAndIncrement, java.lang.Integer.toString, com.sun.marlin.RendererContext.<init>
        // Доступ к полям: com.sun.marlin.RendererContext.CTX_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    RendererContext(java.lang.String arg0) {
        // Байткод инструкций: 181
        // Вызовы методов: com.sun.util.reentrant.ReentrantContext.<init>, com.sun.marlin.Curve.<init>, com.sun.marlin.CollinearSimplifier.<init>, com.sun.marlin.PathSimplifier.<init>, com.sun.javafx.geom.Rectangle.<init> и другие...
        // Доступ к полям: com.sun.marlin.RendererContext.dirty, com.sun.marlin.RendererContext.float6, com.sun.marlin.RendererContext.curve, com.sun.marlin.RendererContext.refPath2D, com.sun.marlin.RendererContext.simplifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.marlin.Dasher.dispose, com.sun.marlin.Stroker.dispose
        // Доступ к полям: com.sun.marlin.RendererContext.DO_STATS, com.sun.marlin.RendererContext.stats, com.sun.marlin.RendererStats.totalOffHeap, com.sun.marlin.RendererStats.totalOffHeapMax, com.sun.marlin.RendererContext.stroking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Path2D getPath2D() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.ref.WeakReference.get, com.sun.javafx.geom.Path2D.<init>, java.lang.ref.WeakReference.<init>, com.sun.javafx.geom.Path2D.reset
        // Доступ к полям: com.sun.marlin.RendererContext.refPath2D, com.sun.marlin.RendererContext.INITIAL_EDGES_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.marlin.RendererNoAA getRendererNoAA() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.marlin.RendererNoAA.<init>
        // Доступ к полям: com.sun.marlin.RendererContext.rendererNoAA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.OffHeapArray newOffHeapArray(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.marlin.OffHeapArray.<init>
        // Доступ к полям: com.sun.marlin.RendererContext.DO_STATS, com.sun.marlin.RendererContext.stats, com.sun.marlin.RendererStats.totalOffHeapInitial, com.sun.marlin.RendererContext.cleanerObj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.IntArrayCache$Reference newCleanIntArrayRef(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.IntArrayCache.createRef
        // Доступ к полям: com.sun.marlin.RendererContext.cleanIntCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.IntArrayCache$Reference newDirtyIntArrayRef(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.IntArrayCache.createRef
        // Доступ к полям: com.sun.marlin.RendererContext.dirtyIntCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.DoubleArrayCache$Reference newDirtyDoubleArrayRef(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.DoubleArrayCache.createRef
        // Доступ к полям: com.sun.marlin.RendererContext.dirtyDoubleCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.ByteArrayCache$Reference newDirtyByteArrayRef(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.ByteArrayCache.createRef
        // Доступ к полям: com.sun.marlin.RendererContext.dirtyByteCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
