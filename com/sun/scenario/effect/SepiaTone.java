package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/SepiaTone.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SepiaTone extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private float level;

    // ========== МЕТОДЫ ==========

    public SepiaTone() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.SepiaTone.<init>
        // Доступ к полям: com.sun.scenario.effect.SepiaTone.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SepiaTone(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "SepiaTone"
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.SepiaTone.setLevel, com.sun.scenario.effect.SepiaTone.updatePeerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.SepiaTone.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.SepiaTone.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.SepiaTone.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLevel(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Level must be in the range [0,..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.SepiaTone.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.impl.state.RenderState.RenderSpaceRenderState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.scenario.effect.SepiaTone.getInput, com.sun.scenario.effect.Effect.reducesOpaquePixels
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
