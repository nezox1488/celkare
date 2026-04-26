package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/ClipInterpolator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ClipInterpolator {

    // ========== МЕТОДЫ ==========

    public ClipInterpolator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.scenario.animation.shared.ClipInterpolator create(javafx.animation.KeyFrame[] arg0, long[] arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.scenario.animation.shared.ClipInterpolator.getRealKeyFrameCount, com.sun.scenario.animation.shared.SimpleClipInterpolator.<init>, com.sun.scenario.animation.shared.GeneralClipInterpolator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getRealKeyFrameCount(javafx.animation.KeyFrame[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.animation.KeyFrame.getTime, javafx.util.Duration.greaterThan
        // Доступ к полям: javafx.util.Duration.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    abstract com.sun.scenario.animation.shared.ClipInterpolator setKeyFrames(javafx.animation.KeyFrame[] arg0, long[] arg1);

    abstract void interpolate(long arg0);

    abstract void validate(boolean arg0);

}
