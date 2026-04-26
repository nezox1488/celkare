package com.sun.scenario.effect.impl;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/Renderer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Renderer {

    // ========== ПОЛЯ ==========
    public static final java.lang.String rootPkg = "com.sun.scenario.effect";
    private static final java.util.Map rendererMap;
    private java.util.Map peerCache;
    private final com.sun.scenario.effect.impl.ImagePool imagePool;
    protected static final boolean verbose;

    // ========== МЕТОДЫ ==========

    protected Renderer() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.Collections.synchronizedMap, com.sun.scenario.effect.impl.ImagePool.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer.peerCache, com.sun.scenario.effect.impl.Renderer.imagePool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.scenario.effect.Effect$AccelType getAccelType();

    public abstract int getCompatibleWidth(int arg0);

    public abstract int getCompatibleHeight(int arg0);

    public abstract com.sun.scenario.effect.impl.PoolFilterable createCompatibleImage(int arg0, int arg1);

    public com.sun.scenario.effect.impl.PoolFilterable getCompatibleImage(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.impl.ImagePool.checkOut
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer.imagePool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseCompatibleImage(com.sun.scenario.effect.Filterable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.scenario.effect.impl.PoolFilterable.getImagePool, com.sun.scenario.effect.impl.ImagePool.checkIn, com.sun.scenario.effect.Filterable.unlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releasePurgatory() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.ImagePool.releasePurgatory
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer.imagePool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void clearImage(com.sun.scenario.effect.Filterable arg0);

    public abstract com.sun.scenario.effect.ImageData createImageData(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Filterable arg1);

    public com.sun.scenario.effect.ImageData transform(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.ImageData arg1, int arg2, int arg3) {
        // Байткод инструкций: 132
        // Строковые константы: "transform by powers of 2 requi..."
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: com.sun.scenario.effect.ImageData.getTransform, com.sun.javafx.geom.transform.BaseTransform.isIdentity, java.lang.InternalError.<init>, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.scenario.effect.ImageData.getUntransformedBounds и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.scenario.effect.Filterable transform(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Filterable arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.javafx.geom.Rectangle arg4);

    public abstract com.sun.scenario.effect.ImageData transform(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.ImageData arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.javafx.geom.Rectangle arg4);

    public com.sun.scenario.effect.LockableResource createFloatTexture(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateFloatTexture(com.sun.scenario.effect.LockableResource arg0, com.sun.scenario.effect.FloatMap arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized com.sun.scenario.effect.impl.EffectPeer getPeerInstance(com.sun.scenario.effect.FilterContext arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Map.get, com.sun.scenario.effect.impl.Renderer.createPeer, java.lang.RuntimeException.<init>, com.sun.scenario.effect.impl.EffectPeer.getUniqueName, java.util.Map.put и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer.peerCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.scenario.effect.impl.Renderer$RendererState getRendererState();

    protected abstract com.sun.scenario.effect.impl.EffectPeer createPeer(com.sun.scenario.effect.FilterContext arg0, java.lang.String arg1, int arg2);

    protected java.util.Collection getPeers() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.values
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer.peerCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static com.sun.scenario.effect.impl.Renderer getSoftwareRenderer() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.scenario.effect.impl.RendererFactory.getSoftwareRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.scenario.effect.impl.Renderer getBackupRenderer();

    protected com.sun.scenario.effect.impl.Renderer getRendererForSize(com.sun.scenario.effect.Effect arg0, int arg1, int arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized com.sun.scenario.effect.impl.Renderer getRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 116
        // Строковые константы: "FilterContext must be non-null", "Error creating a Renderer", "."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Map.get, com.sun.scenario.effect.impl.Renderer.getRendererState, com.sun.scenario.effect.impl.Renderer.getBackupRenderer, java.util.Map.values и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer.rendererMap, com.sun.scenario.effect.impl.Renderer$RendererState.NOTREADY, com.sun.scenario.effect.impl.Renderer$RendererState.OK, com.sun.scenario.effect.impl.Renderer$RendererState.LOST, com.sun.scenario.effect.impl.Renderer$RendererState.DISPOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.scenario.effect.impl.Renderer getRenderer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Effect arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.getRendererForSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean isImageDataCompatible(com.sun.scenario.effect.ImageData arg0);

    private static java.lang.Boolean lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "decora.verbose"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
