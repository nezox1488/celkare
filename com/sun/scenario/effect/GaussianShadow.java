package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/GaussianShadow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GaussianShadow extends com.sun.scenario.effect.AbstractShadow {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.impl.state.GaussianShadowState state;

    // ========== МЕТОДЫ ==========

    public GaussianShadow() {
        // Байткод инструкций: 4
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianShadow(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.<init>
        // Доступ к полям: com.sun.scenario.effect.Color4f.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianShadow(float arg0, com.sun.scenario.effect.Color4f arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.<init>
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianShadow(float arg0, com.sun.scenario.effect.Color4f arg1, com.sun.scenario.effect.Effect arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.<init>, com.sun.scenario.effect.impl.state.GaussianShadowState.<init>, com.sun.scenario.effect.impl.state.GaussianShadowState.setRadius, com.sun.scenario.effect.impl.state.GaussianShadowState.setShadowColor
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.impl.state.LinearConvolveKernel getState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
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
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getRadius, com.sun.scenario.effect.impl.state.GaussianShadowState.setRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getHRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setHRadius(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getHRadius, com.sun.scenario.effect.impl.state.GaussianShadowState.setHRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getVRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getVRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setVRadius(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getVRadius, com.sun.scenario.effect.impl.state.GaussianShadowState.setVRadius
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpread() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getSpread
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpread(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getSpread, com.sun.scenario.effect.impl.state.GaussianShadowState.setSpread
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Color4f getColor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getShadowColor
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setColor(com.sun.scenario.effect.Color4f arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianShadowState.getShadowColor, com.sun.scenario.effect.impl.state.GaussianShadowState.setShadowColor
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGaussianRadius() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.getRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getGaussianWidth() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.getHRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getGaussianHeight() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.getVRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGaussianRadius(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGaussianWidth(float arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.setHRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGaussianHeight(float arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.setVRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.AbstractShadow$ShadowMode getMode() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.AbstractShadow$ShadowMode.GAUSSIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.AbstractShadow implFor(com.sun.scenario.effect.AbstractShadow$ShadowMode arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow$ShadowMode.ordinal, com.sun.scenario.effect.BoxShadow.<init>, com.sun.scenario.effect.GaussianShadow.getInput, com.sun.scenario.effect.BoxShadow.setInput, com.sun.scenario.effect.GaussianShadow.getGaussianWidth и другие...
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow$1.$SwitchMap$com$sun$scenario$effect$AbstractShadow$ShadowMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getBounds, com.sun.scenario.effect.impl.state.GaussianShadowState.getPad, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMaxX
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getResultBounds, com.sun.scenario.effect.impl.state.GaussianShadowState.getPad, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.grow
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.scenario.effect.impl.state.GaussianShadowState.getPad, com.sun.javafx.geom.DirtyRegionContainer.grow
        // Доступ к полям: com.sun.scenario.effect.GaussianShadow.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
