package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Bloom.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Bloom extends com.sun.scenario.effect.DelegateEffect {

    // ========== ПОЛЯ ==========
    private final com.sun.scenario.effect.Brightpass brightpass;
    private final com.sun.scenario.effect.GaussianBlur blur;
    private final com.sun.scenario.effect.Blend blend;

    // ========== МЕТОДЫ ==========

    public Bloom() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Bloom.<init>
        // Доступ к полям: com.sun.scenario.effect.Bloom.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Bloom(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 33
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.<init>, com.sun.scenario.effect.Brightpass.<init>, com.sun.scenario.effect.GaussianBlur.<init>, com.sun.scenario.effect.Crop.<init>, com.sun.scenario.effect.Blend.<init>
        // Доступ к полям: com.sun.scenario.effect.Bloom.brightpass, com.sun.scenario.effect.Bloom.blur, com.sun.scenario.effect.Blend$Mode.ADD, com.sun.scenario.effect.Bloom.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getDelegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Bloom.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.Bloom.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.Bloom.setInput, com.sun.scenario.effect.Brightpass.setInput, com.sun.scenario.effect.Blend.setBottomInput
        // Доступ к полям: com.sun.scenario.effect.Bloom.brightpass, com.sun.scenario.effect.Bloom.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getThreshold() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Brightpass.getThreshold
        // Доступ к полям: com.sun.scenario.effect.Bloom.brightpass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setThreshold(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.Brightpass.getThreshold, com.sun.scenario.effect.Brightpass.setThreshold
        // Доступ к полям: com.sun.scenario.effect.Bloom.brightpass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Bloom.getDefaultedInput, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Bloom.getDefaultedInput, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
