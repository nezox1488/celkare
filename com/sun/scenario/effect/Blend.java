package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Blend.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Blend extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.Blend$Mode mode;
    private float opacity;

    // ========== МЕТОДЫ ==========

    public Blend(com.sun.scenario.effect.Blend$Mode arg0, com.sun.scenario.effect.Effect arg1, com.sun.scenario.effect.Effect arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.Blend.setMode, com.sun.scenario.effect.Blend.setOpacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getBottomInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.Blend.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBottomInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Blend.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getTopInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.Blend.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTopInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Blend.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Blend$Mode getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Blend.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMode(com.sun.scenario.effect.Blend$Mode arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Mode must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.scenario.effect.Blend$Mode.name, com.sun.scenario.effect.Blend.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.Blend.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOpacity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Blend.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOpacity(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Opacity must be in the range [..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.Blend.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Blend.getDefaultedInput, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Blend.getDefaultedInput, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.impl.state.RenderState.RenderSpaceRenderState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.scenario.effect.Blend.getBottomInput, com.sun.scenario.effect.Blend.getTopInput, com.sun.scenario.effect.Blend.getMode, com.sun.scenario.effect.Blend$Mode.ordinal, com.sun.scenario.effect.Effect.reducesOpaquePixels
        // Доступ к полям: com.sun.scenario.effect.Blend$1.$SwitchMap$com$sun$scenario$effect$Blend$Mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getAccelType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filterImageDatas(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, com.sun.scenario.effect.impl.state.RenderState arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.filterImageDatas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
