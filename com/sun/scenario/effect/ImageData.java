package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/ImageData.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ImageData {

    // ========== ПОЛЯ ==========
    private static java.util.HashSet alldatas;
    private com.sun.scenario.effect.ImageData sharedOwner;
    private com.sun.scenario.effect.FilterContext fctx;
    private int refcount;
    private com.sun.scenario.effect.Filterable image;
    private final com.sun.javafx.geom.Rectangle bounds;
    private com.sun.javafx.geom.transform.BaseTransform transform;
    private java.lang.Throwable fromwhere;
    private boolean reusable;

    // ========== МЕТОДЫ ==========

    public ImageData(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Filterable arg1, com.sun.javafx.geom.Rectangle arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.ImageData.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageData(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Filterable arg1, com.sun.javafx.geom.Rectangle arg2, com.sun.javafx.geom.transform.BaseTransform arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.add, java.lang.Throwable.<init>
        // Доступ к полям: com.sun.scenario.effect.ImageData.fctx, com.sun.scenario.effect.ImageData.refcount, com.sun.scenario.effect.ImageData.image, com.sun.scenario.effect.ImageData.bounds, com.sun.scenario.effect.ImageData.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData transform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.javafx.geom.transform.BaseTransform.deriveWithConcatenation, com.sun.scenario.effect.ImageData.<init>
        // Доступ к полям: com.sun.scenario.effect.ImageData.transform, com.sun.scenario.effect.ImageData.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ImageData(com.sun.scenario.effect.ImageData arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.scenario.effect.ImageData.<init>
        // Доступ к полям: com.sun.scenario.effect.ImageData.fctx, com.sun.scenario.effect.ImageData.image, com.sun.scenario.effect.ImageData.sharedOwner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReusable(boolean arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "cannot make a shared ImageData..."
        // Вызовы методов: java.lang.InternalError.<init>
        // Доступ к полям: com.sun.scenario.effect.ImageData.sharedOwner, com.sun.scenario.effect.ImageData.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.FilterContext getFilterContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ImageData.fctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Filterable getUntransformedImage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ImageData.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getUntransformedBounds() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ImageData.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform getTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ImageData.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Filterable getTransformedImage(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.scenario.effect.ImageData.getTransformedBounds, com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.transform
        // Доступ к полям: com.sun.scenario.effect.ImageData.image, com.sun.scenario.effect.ImageData.fctx, com.sun.scenario.effect.ImageData.transform, com.sun.scenario.effect.ImageData.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseTransformedImage(com.sun.scenario.effect.Filterable arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.effect.Effect.releaseCompatibleImage
        // Доступ к полям: com.sun.scenario.effect.ImageData.fctx, com.sun.scenario.effect.ImageData.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Rectangle getTransformedBounds(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.Rectangle.intersectWith
        // Доступ к полям: com.sun.scenario.effect.ImageData.transform, com.sun.scenario.effect.ImageData.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReferenceCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ImageData.refcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean addref() {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.scenario.effect.Filterable.lock, com.sun.scenario.effect.Filterable.isLost
        // Доступ к полям: com.sun.scenario.effect.ImageData.reusable, com.sun.scenario.effect.ImageData.refcount, com.sun.scenario.effect.ImageData.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void unref() {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.scenario.effect.ImageData.unref, com.sun.scenario.effect.Filterable.unlock, com.sun.scenario.effect.Effect.releaseCompatibleImage, java.util.HashSet.remove и другие...
        // Доступ к полям: com.sun.scenario.effect.ImageData.refcount, com.sun.scenario.effect.ImageData.sharedOwner, com.sun.scenario.effect.ImageData.fctx, com.sun.scenario.effect.ImageData.image, com.sun.scenario.effect.ImageData.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean validate(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.isImageDataCompatible
        // Доступ к полям: com.sun.scenario.effect.ImageData.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Доступ к полям: com.sun.scenario.effect.ImageData.sharedOwner, com.sun.scenario.effect.ImageData.fctx, com.sun.scenario.effect.ImageData.refcount, com.sun.scenario.effect.ImageData.image, com.sun.scenario.effect.ImageData.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 15
        // Строковые константы: "decora.showleaks"
        // Вызовы методов: java.lang.System.getProperty, java.util.HashSet.<init>, java.lang.Runtime.getRuntime, com.sun.scenario.effect.ImageData$1.<init>, java.lang.Runtime.addShutdownHook
        // Доступ к полям: com.sun.scenario.effect.ImageData.alldatas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
