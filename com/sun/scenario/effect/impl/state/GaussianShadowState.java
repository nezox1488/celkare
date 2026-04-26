package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/GaussianShadowState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GaussianShadowState extends com.sun.scenario.effect.impl.state.GaussianBlurState {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.Color4f shadowColor;
    private float spread;

    // ========== МЕТОДЫ ==========

    public GaussianShadowState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianBlurState.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkRadius(float arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Radius must be in the range [1..."
        // Числовые константы: 127.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Color4f getShadowColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianShadowState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShadowColor(com.sun.scenario.effect.Color4f arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Color must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianShadowState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpread() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianShadowState.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpread(float arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Spread must be in the range [0..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianShadowState.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isNop() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShadow() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
