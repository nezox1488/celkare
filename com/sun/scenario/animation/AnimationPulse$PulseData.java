package com.sun.scenario.animation;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/AnimationPulse$PulseData.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class AnimationPulse$PulseData {

    // ========== ПОЛЯ ==========
    private final long startNanos;
    private final long scheduledNanos;
    private long animationEndNanos;
    private long paintingStartNanos;
    private long paintingEndNanos;
    private long scenePaintingStartNanos;
    private long scenePaintingEndNanos;
    private long endNanos;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor PulseStartAccessor;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor AnimationDurationAccessor;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor PaintingDurationAccessor;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor ScenePaintingDurationAccessor;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor PulseDurationAccessor;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor PulseEndAccessor;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor PaintingPreparationDuration;
    static final com.sun.scenario.animation.AnimationPulse$PulseData$Accessor PaintingFinalizationDuration;

    // ========== МЕТОДЫ ==========

    AnimationPulse$PulseData(long arg0) {
        // Байткод инструкций: 32
        // Числовые константы: -9223372036854775808, -9223372036854775808, -9223372036854775808, -9223372036854775808, -9223372036854775808 и еще 1
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer, com.sun.scenario.animation.AbstractPrimaryTimer.nanos
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.animationEndNanos, com.sun.scenario.animation.AnimationPulse$PulseData.paintingStartNanos, com.sun.scenario.animation.AnimationPulse$PulseData.paintingEndNanos, com.sun.scenario.animation.AnimationPulse$PulseData.scenePaintingStartNanos, com.sun.scenario.animation.AnimationPulse$PulseData.scenePaintingEndNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getPulseStart(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.startNanos, com.sun.scenario.animation.AnimationPulse$PulseData.scheduledNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void recordAnimationEnd() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer, com.sun.scenario.animation.AbstractPrimaryTimer.nanos
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.animationEndNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getAnimationDuration(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -9223372036854775808
        // Вызовы методов: java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.animationEndNanos, com.sun.scenario.animation.AnimationPulse$PulseData.startNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getPaintingDuration(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // Вызовы методов: java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.paintingEndNanos, com.sun.scenario.animation.AnimationPulse$PulseData.paintingStartNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getScenePaintingDuration(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // Вызовы методов: java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.scenePaintingEndNanos, com.sun.scenario.animation.AnimationPulse$PulseData.scenePaintingStartNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getPaintingFinalizationDuration(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // Вызовы методов: java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.scenePaintingEndNanos, com.sun.scenario.animation.AnimationPulse$PulseData.paintingEndNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void recordEnd() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer, com.sun.scenario.animation.AbstractPrimaryTimer.nanos
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.endNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getPulseDuration(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.endNanos, com.sun.scenario.animation.AnimationPulse$PulseData.startNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getPulseEnd(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.endNanos, com.sun.scenario.animation.AnimationPulse$PulseData.scheduledNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getPulseStartFromNow(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer, com.sun.scenario.animation.AbstractPrimaryTimer.nanos, java.util.concurrent.TimeUnit.convert
        // Доступ к полям: com.sun.scenario.animation.AnimationPulse$PulseData.startNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getSkippedPulses() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getPulseEnd, com.sun.scenario.animation.AnimationPulse.getDefaultBean, com.sun.scenario.animation.AnimationPulse.getPULSE_DURATION
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$7(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getPaintingFinalizationDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$6(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getPaintingDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$5(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getPulseEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$4(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getPulseDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$3(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getScenePaintingDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$2(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getPaintingDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$1(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getAnimationDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long lambda$static$0(com.sun.scenario.animation.AnimationPulse$PulseData arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse$PulseData.getPulseStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
