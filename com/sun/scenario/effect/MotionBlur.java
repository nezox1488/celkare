package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/MotionBlur.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class MotionBlur extends com.sun.scenario.effect.LinearConvolveCoreEffect {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.impl.state.MotionBlurState state;

    // ========== МЕТОДЫ ==========

    public MotionBlur() {
        // Байткод инструкций: 6
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.scenario.effect.MotionBlur.<init>
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MotionBlur(float arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.MotionBlur.<init>
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MotionBlur(float arg0, float arg1, com.sun.scenario.effect.Effect arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.effect.LinearConvolveCoreEffect.<init>, com.sun.scenario.effect.impl.state.MotionBlurState.<init>, com.sun.scenario.effect.MotionBlur.setRadius, com.sun.scenario.effect.MotionBlur.setAngle
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.impl.state.LinearConvolveKernel getState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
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
        // Вызовы методов: com.sun.scenario.effect.MotionBlur.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.MotionBlur.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.MotionBlurState.getRadius
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.state.MotionBlurState.setRadius
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.MotionBlurState.getAngle
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.state.MotionBlurState.setAngle
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.scenario.effect.LinearConvolveCoreEffect.getBounds, com.sun.scenario.effect.impl.state.MotionBlurState.getHPad, com.sun.scenario.effect.impl.state.MotionBlurState.getVPad, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.scenario.effect.LinearConvolveCoreEffect.getResultBounds, com.sun.scenario.effect.impl.state.MotionBlurState.getHPad, com.sun.scenario.effect.impl.state.MotionBlurState.getVPad, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.grow
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.scenario.effect.impl.state.MotionBlurState.isNop, com.sun.scenario.effect.MotionBlur.getInput, com.sun.scenario.effect.Effect.reducesOpaquePixels
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.scenario.effect.MotionBlur.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.scenario.effect.impl.state.MotionBlurState.getHPad, com.sun.scenario.effect.impl.state.MotionBlurState.getVPad, com.sun.javafx.geom.DirtyRegionContainer.grow
        // Доступ к полям: com.sun.scenario.effect.MotionBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.MotionBlur.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
