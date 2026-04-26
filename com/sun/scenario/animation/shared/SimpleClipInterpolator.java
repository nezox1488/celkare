package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/SimpleClipInterpolator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SimpleClipInterpolator extends com.sun.scenario.animation.shared.ClipInterpolator {

    // ========== ПОЛЯ ==========
    private static final javafx.animation.KeyFrame ZERO_FRAME;
    private javafx.animation.KeyFrame startKeyFrame;
    private javafx.animation.KeyFrame endKeyFrame;
    private long endTicks;
    private com.sun.scenario.animation.shared.InterpolationInterval[] interval;
    private int undefinedStartValueCount;
    private long ticks;
    private boolean invalid;

    // ========== МЕТОДЫ ==========

    SimpleClipInterpolator(javafx.animation.KeyFrame arg0, javafx.animation.KeyFrame arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.animation.shared.ClipInterpolator.<init>
        // Доступ к полям: com.sun.scenario.animation.shared.SimpleClipInterpolator.invalid, com.sun.scenario.animation.shared.SimpleClipInterpolator.startKeyFrame, com.sun.scenario.animation.shared.SimpleClipInterpolator.endKeyFrame, com.sun.scenario.animation.shared.SimpleClipInterpolator.endTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SimpleClipInterpolator(javafx.animation.KeyFrame arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.animation.shared.ClipInterpolator.<init>
        // Доступ к полям: com.sun.scenario.animation.shared.SimpleClipInterpolator.invalid, com.sun.scenario.animation.shared.SimpleClipInterpolator.ZERO_FRAME, com.sun.scenario.animation.shared.SimpleClipInterpolator.startKeyFrame, com.sun.scenario.animation.shared.SimpleClipInterpolator.endKeyFrame, com.sun.scenario.animation.shared.SimpleClipInterpolator.endTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.animation.shared.ClipInterpolator setKeyFrames(javafx.animation.KeyFrame[] arg0, long[] arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.scenario.animation.shared.ClipInterpolator.getRealKeyFrameCount, com.sun.scenario.animation.shared.ClipInterpolator.create
        // Доступ к полям: com.sun.scenario.animation.shared.SimpleClipInterpolator.ZERO_FRAME, com.sun.scenario.animation.shared.SimpleClipInterpolator.startKeyFrame, com.sun.scenario.animation.shared.SimpleClipInterpolator.endKeyFrame, com.sun.scenario.animation.shared.SimpleClipInterpolator.endTicks, com.sun.scenario.animation.shared.SimpleClipInterpolator.invalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void validate(boolean arg0) {
        // Байткод инструкций: 140
        // Вызовы методов: java.util.HashMap.<init>, javafx.animation.KeyFrame.getValues, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.SimpleClipInterpolator.invalid, com.sun.scenario.animation.shared.SimpleClipInterpolator.endTicks, com.sun.scenario.animation.shared.SimpleClipInterpolator.ticks, com.sun.scenario.animation.shared.SimpleClipInterpolator.endKeyFrame, com.sun.scenario.animation.shared.SimpleClipInterpolator.interval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void interpolate(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.scenario.animation.shared.InterpolationInterval.interpolate
        // Доступ к полям: com.sun.scenario.animation.shared.SimpleClipInterpolator.ticks, com.sun.scenario.animation.shared.SimpleClipInterpolator.interval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
