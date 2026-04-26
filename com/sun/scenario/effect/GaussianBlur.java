package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/GaussianBlur.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GaussianBlur extends com.sun.scenario.effect.LinearConvolveCoreEffect {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.impl.state.GaussianBlurState state;

    // ========== МЕТОДЫ ==========

    public GaussianBlur() {
        // Байткод инструкций: 5
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.scenario.effect.GaussianBlur.<init>
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianBlur(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.GaussianBlur.<init>
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianBlur(float arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.LinearConvolveCoreEffect.<init>, com.sun.scenario.effect.impl.state.GaussianBlurState.<init>, com.sun.scenario.effect.impl.state.GaussianBlurState.setRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.impl.state.LinearConvolveKernel getState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.getAccelType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.GaussianBlur.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.GaussianBlur.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.getRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.getRadius, com.sun.scenario.effect.impl.state.GaussianBlurState.setRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.scenario.effect.LinearConvolveCoreEffect.getBounds, com.sun.scenario.effect.impl.state.GaussianBlurState.getPad, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMaxX
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.scenario.effect.LinearConvolveCoreEffect.getResultBounds, com.sun.scenario.effect.impl.state.GaussianBlurState.getPad, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.grow
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.isNop, com.sun.scenario.effect.GaussianBlur.getInput, com.sun.scenario.effect.Effect.reducesOpaquePixels
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.effect.GaussianBlur.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.scenario.effect.impl.state.GaussianBlurState.getPad, com.sun.javafx.geom.DirtyRegionContainer.grow
        // Доступ к полям: com.sun.scenario.effect.GaussianBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.GaussianBlur.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
