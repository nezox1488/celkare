package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/GaussianBlurState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GaussianBlurState extends com.sun.scenario.effect.impl.state.HVSeparableKernel {

    // ========== ПОЛЯ ==========
    private float hradius;
    private float vradius;

    // ========== МЕТОДЫ ==========

    public GaussianBlurState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.state.HVSeparableKernel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkRadius(float arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Radius must be in the range [1..."
        // Числовые константы: 63.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.hradius, com.sun.scenario.effect.impl.state.GaussianBlurState.vradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.checkRadius
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.hradius, com.sun.scenario.effect.impl.state.GaussianBlurState.vradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.hradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setHRadius(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.checkRadius
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.hradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getVRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.vradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setVRadius(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.checkRadius
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.vradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    float getRadius(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.hradius, com.sun.scenario.effect.impl.state.GaussianBlurState.vradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean isNop() {
        // Байткод инструкций: 16
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.hradius, com.sun.scenario.effect.impl.state.GaussianBlurState.vradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getPad(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.getRadius, java.lang.Math.ceil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getKernelSize(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.getPad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getSpread() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.scenario.effect.Color4f getShadowColor() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.LinearConvolveRenderState getRenderState(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.getSpread, com.sun.scenario.effect.impl.state.GaussianBlurState.getShadowColor, com.sun.scenario.effect.impl.state.GaussianRenderState.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianBlurState.hradius, com.sun.scenario.effect.impl.state.GaussianBlurState.vradius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
