package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/BoxShadowState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BoxShadowState extends com.sun.scenario.effect.impl.state.BoxBlurState {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.Color4f shadowColor;
    private float spread;

    // ========== МЕТОДЫ ==========

    public BoxShadowState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxBlurState.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Color4f getShadowColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxShadowState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShadowColor(com.sun.scenario.effect.Color4f arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Color must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxShadowState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpread() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxShadowState.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpread(float arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Spread must be in the range [0..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxShadowState.spread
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
