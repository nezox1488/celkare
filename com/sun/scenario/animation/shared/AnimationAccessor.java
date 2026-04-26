package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/AnimationAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AnimationAccessor {

    // ========== ПОЛЯ ==========
    public static com.sun.scenario.animation.shared.AnimationAccessor DEFAULT;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public AnimationAccessor() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.scenario.animation.shared.AnimationAccessor getDefault() {
        // Байткод инструкций: 36
        // Строковые константы: "The DEFAULT field must be init..."
        // Вызовы методов: java.lang.Class.getName, java.lang.Class.forName, java.lang.AssertionError.<init>
        // Доступ к полям: com.sun.scenario.animation.shared.AnimationAccessor.DEFAULT, com.sun.scenario.animation.shared.AnimationAccessor.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void setCurrentRate(javafx.animation.Animation arg0, double arg1);

    public abstract void setCurrentTicks(javafx.animation.Animation arg0, long arg1);

    public abstract void playTo(javafx.animation.Animation arg0, long arg1, long arg2);

    public abstract void jumpTo(javafx.animation.Animation arg0, long arg1, long arg2, boolean arg3);

    public abstract void finished(javafx.animation.Animation arg0);

}
