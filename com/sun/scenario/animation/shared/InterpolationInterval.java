package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/InterpolationInterval.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class InterpolationInterval {

    // ========== ПОЛЯ ==========
    protected final long ticks;
    protected final javafx.animation.Interpolator rightInterpolator;

    // ========== МЕТОДЫ ==========

    protected InterpolationInterval(long arg0, javafx.animation.Interpolator arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.scenario.animation.shared.InterpolationInterval.ticks, com.sun.scenario.animation.shared.InterpolationInterval.rightInterpolator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void interpolate(double arg0);

    public abstract void recalculateStartValue();

    public static com.sun.scenario.animation.shared.InterpolationInterval create(javafx.animation.KeyValue arg0, long arg1, javafx.animation.KeyValue arg2, long arg3) {
        // Байткод инструкций: 142
        // Строковые константы: "Should not reach here"
        // Вызовы методов: com.sun.javafx.animation.KeyValueHelper.getType, com.sun.javafx.animation.KeyValueType.ordinal, javafx.animation.KeyValue.getEndValue, com.sun.scenario.animation.shared.InterpolationInterval$BooleanInterpolationInterval.<init>, javafx.animation.KeyValue.getInterpolator и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.InterpolationInterval$1.$SwitchMap$com$sun$javafx$animation$KeyValueType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.scenario.animation.shared.InterpolationInterval create(javafx.animation.KeyValue arg0, long arg1) {
        // Байткод инструкций: 102
        // Строковые константы: "Should not reach here"
        // Вызовы методов: com.sun.javafx.animation.KeyValueHelper.getType, com.sun.javafx.animation.KeyValueType.ordinal, com.sun.scenario.animation.shared.InterpolationInterval$BooleanInterpolationInterval.<init>, javafx.animation.KeyValue.getInterpolator, com.sun.scenario.animation.shared.InterpolationInterval$TangentDoubleInterpolationInterval.<init> и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.InterpolationInterval$1.$SwitchMap$com$sun$javafx$animation$KeyValueType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
