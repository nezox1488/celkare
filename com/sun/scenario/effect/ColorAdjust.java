package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/ColorAdjust.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ColorAdjust extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private float hue;
    private float saturation;
    private float brightness;
    private float contrast;

    // ========== МЕТОДЫ ==========

    public ColorAdjust() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.ColorAdjust.<init>
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ColorAdjust(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "ColorAdjust"
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.ColorAdjust.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.hue, com.sun.scenario.effect.ColorAdjust.saturation, com.sun.scenario.effect.ColorAdjust.brightness, com.sun.scenario.effect.ColorAdjust.contrast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.ColorAdjust.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.ColorAdjust.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.hue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setHue(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Hue must be in the range [-1, ..."
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.hue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSaturation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.saturation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSaturation(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Saturation must be in the rang..."
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.saturation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBrightness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.brightness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBrightness(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Brightness must be in the rang..."
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.brightness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getContrast() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.contrast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setContrast(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Contrast must be in the range ..."
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.ColorAdjust.contrast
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
        // Вызовы методов: com.sun.scenario.effect.ColorAdjust.getInput, com.sun.scenario.effect.Effect.reducesOpaquePixels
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
