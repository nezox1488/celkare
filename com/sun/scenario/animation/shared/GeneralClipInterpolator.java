package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/GeneralClipInterpolator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GeneralClipInterpolator extends com.sun.scenario.animation.shared.ClipInterpolator {

    // ========== ПОЛЯ ==========
    private javafx.animation.KeyFrame[] keyFrames;
    private long[] keyFrameTicks;
    private com.sun.scenario.animation.shared.InterpolationInterval[][] interval;
    private int[] undefinedStartValues;
    private boolean invalid;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    GeneralClipInterpolator(javafx.animation.KeyFrame[] arg0, long[] arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.scenario.animation.shared.ClipInterpolator.<init>
        // Доступ к полям: com.sun.scenario.animation.shared.GeneralClipInterpolator.interval, com.sun.scenario.animation.shared.GeneralClipInterpolator.undefinedStartValues, com.sun.scenario.animation.shared.GeneralClipInterpolator.invalid, com.sun.scenario.animation.shared.GeneralClipInterpolator.keyFrames, com.sun.scenario.animation.shared.GeneralClipInterpolator.keyFrameTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.animation.shared.ClipInterpolator setKeyFrames(javafx.animation.KeyFrame[] arg0, long[] arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.scenario.animation.shared.ClipInterpolator.getRealKeyFrameCount, com.sun.scenario.animation.shared.ClipInterpolator.create
        // Доступ к полям: com.sun.scenario.animation.shared.GeneralClipInterpolator.keyFrames, com.sun.scenario.animation.shared.GeneralClipInterpolator.keyFrameTicks, com.sun.scenario.animation.shared.GeneralClipInterpolator.invalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void validate(boolean arg0) {
        // Байткод инструкций: 279
        // Вызовы методов: java.util.HashMap.<init>, javafx.animation.KeyFrame.getValues, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.GeneralClipInterpolator.invalid, com.sun.scenario.animation.shared.GeneralClipInterpolator.keyFrames, com.sun.scenario.animation.shared.GeneralClipInterpolator.keyFrameTicks, com.sun.scenario.animation.shared.GeneralClipInterpolator.$assertionsDisabled, com.sun.scenario.animation.shared.InterpolationInterval.ticks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void interpolate(long arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.scenario.animation.shared.InterpolationInterval.interpolate, java.lang.Math.min и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.GeneralClipInterpolator.interval, com.sun.scenario.animation.shared.InterpolationInterval.ticks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
