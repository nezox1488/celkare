package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Glow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Glow extends com.sun.scenario.effect.DelegateEffect {

    // ========== ПОЛЯ ==========
    private final com.sun.scenario.effect.GaussianBlur blur;
    private final com.sun.scenario.effect.Blend blend;

    // ========== МЕТОДЫ ==========

    public Glow() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Glow.<init>
        // Доступ к полям: com.sun.scenario.effect.Glow.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Glow(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 10.0, 0.3
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.<init>, com.sun.scenario.effect.GaussianBlur.<init>, com.sun.scenario.effect.Crop.<init>, com.sun.scenario.effect.Blend.<init>, com.sun.scenario.effect.Blend.setOpacity
        // Доступ к полям: com.sun.scenario.effect.Glow.blur, com.sun.scenario.effect.Blend$Mode.ADD, com.sun.scenario.effect.Glow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getDelegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Glow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.Glow.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.Glow.setInput, com.sun.scenario.effect.GaussianBlur.setInput, com.sun.scenario.effect.Blend.setBottomInput
        // Доступ к полям: com.sun.scenario.effect.Glow.blur, com.sun.scenario.effect.Glow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLevel() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Blend.getOpacity
        // Доступ к полям: com.sun.scenario.effect.Glow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLevel(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.Blend.getOpacity, com.sun.scenario.effect.Blend.setOpacity
        // Доступ к полям: com.sun.scenario.effect.Glow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Glow.getDefaultedInput, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Glow.getDefaultedInput, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
