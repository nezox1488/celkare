package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Effect.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Effect {

    // ========== ПОЛЯ ==========
    public static final com.sun.scenario.effect.Effect DefaultInput;
    private final java.util.List inputs;
    private final java.util.List unmodifiableInputs;
    private final int maxInputs;

    // ========== МЕТОДЫ ==========

    protected Effect() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyList
        // Доступ к полям: com.sun.scenario.effect.Effect.inputs, com.sun.scenario.effect.Effect.unmodifiableInputs, com.sun.scenario.effect.Effect.maxInputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Effect(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.Collections.unmodifiableList, com.sun.scenario.effect.Effect.setInput
        // Доступ к полям: com.sun.scenario.effect.Effect.inputs, com.sun.scenario.effect.Effect.unmodifiableInputs, com.sun.scenario.effect.Effect.maxInputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Effect(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.Collections.unmodifiableList, com.sun.scenario.effect.Effect.setInput
        // Доступ к полям: com.sun.scenario.effect.Effect.inputs, com.sun.scenario.effect.Effect.unmodifiableInputs, com.sun.scenario.effect.Effect.maxInputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object getState() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumInputs() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.sun.scenario.effect.Effect.inputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.util.List getInputs() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Effect.unmodifiableInputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setInput(int arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "Index must be within allowable..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.List.size, java.util.List.set, java.util.List.add
        // Доступ к полям: com.sun.scenario.effect.Effect.maxInputs, com.sun.scenario.effect.Effect.inputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.geom.BaseBounds combineBounds(com.sun.javafx.geom.BaseBounds[] arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.BaseBounds.deriveWithUnion и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.Rectangle combineBounds(com.sun.javafx.geom.Rectangle[] arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.javafx.geom.Rectangle.isEmpty, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.scenario.effect.ImageData.getTransformedBounds, com.sun.scenario.effect.Effect.combineBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4);

    public static com.sun.javafx.geom.BaseBounds transformBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.transform.BaseTransform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.scenario.effect.ImageData ensureTransform(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.ImageData arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.scenario.effect.ImageData.validate, com.sun.scenario.effect.ImageData.unref, com.sun.javafx.geom.Rectangle.<init>, com.sun.scenario.effect.ImageData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.List.size, com.sun.scenario.effect.Effect.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.merge, com.sun.javafx.geom.DirtyRegionPool.checkIn
        // Доступ к полям: com.sun.scenario.effect.Effect.inputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect getDefaultedInput(int arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.List.get, com.sun.scenario.effect.Effect.getDefaultedInput
        // Доступ к полям: com.sun.scenario.effect.Effect.inputs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.scenario.effect.Effect getDefaultedInput(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1);

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.scenario.effect.Filterable createCompatibleImage(com.sun.scenario.effect.FilterContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.createCompatibleImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.scenario.effect.Filterable getCompatibleImage(com.sun.scenario.effect.FilterContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.getCompatibleImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void releaseCompatibleImage(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Filterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.releaseCompatibleImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean reducesOpaquePixels();

    public abstract com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0);

    private static java.lang.Object lambda$static$0(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.Effect.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
