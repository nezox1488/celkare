package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/InfiniteClipEnvelope.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class InfiniteClipEnvelope extends com.sun.scenario.animation.shared.MultiLoopClipEnvelope {

    // ========== МЕТОДЫ ==========

    protected InfiniteClipEnvelope(javafx.animation.Animation arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.<init>, javafx.animation.Animation.isAutoReverse
        // Доступ к полям: com.sun.scenario.animation.shared.InfiniteClipEnvelope.autoReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.animation.shared.ClipEnvelope setCycleDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.util.Duration.isIndefinite, com.sun.scenario.animation.shared.InfiniteClipEnvelope.create, com.sun.scenario.animation.shared.InfiniteClipEnvelope.updateCycleTicks
        // Доступ к полям: com.sun.scenario.animation.shared.InfiniteClipEnvelope.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.animation.shared.ClipEnvelope setCycleCount(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.animation.shared.InfiniteClipEnvelope.create
        // Доступ к полям: com.sun.scenario.animation.shared.InfiniteClipEnvelope.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRate(double arg0) {
        // Байткод инструкций: 64
        // Числовые константы: 1.0E-12, 2
        // Вызовы методов: javafx.animation.Animation.getStatus, java.lang.Math.abs, com.sun.scenario.animation.shared.InfiniteClipEnvelope.setInternalCurrentRate, com.sun.scenario.animation.shared.InfiniteClipEnvelope.ticksRateChange, com.sun.scenario.animation.shared.InfiniteClipEnvelope.isDirectionChanged и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.InfiniteClipEnvelope.animation, javafx.animation.Animation$Status.STOPPED, com.sun.scenario.animation.shared.InfiniteClipEnvelope.currentRate, com.sun.scenario.animation.shared.InfiniteClipEnvelope.rate, com.sun.scenario.animation.shared.InfiniteClipEnvelope.ticks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected double calculateCurrentRate() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.scenario.animation.shared.InfiniteClipEnvelope.isDuringEvenCycle
        // Доступ к полям: com.sun.scenario.animation.shared.InfiniteClipEnvelope.autoReverse, com.sun.scenario.animation.shared.InfiniteClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void timePulse(long arg0) {
        // Байткод инструкций: 188
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.round, java.lang.Math.max, com.sun.scenario.animation.shared.AnimationAccessor.getDefault, com.sun.scenario.animation.shared.AnimationAccessor.playTo и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.InfiniteClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.InfiniteClipEnvelope.aborted, com.sun.scenario.animation.shared.InfiniteClipEnvelope.inTimePulse, com.sun.scenario.animation.shared.InfiniteClipEnvelope.ticks, com.sun.scenario.animation.shared.InfiniteClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void jumpTo(long arg0) {
        // Байткод инструкций: 110
        // Числовые константы: 2, 2
        // Вызовы методов: java.lang.Math.max, javafx.animation.Animation.getStatus, com.sun.scenario.animation.shared.InfiniteClipEnvelope.setCurrentRate, com.sun.scenario.animation.shared.AnimationAccessor.getDefault, com.sun.scenario.animation.shared.AnimationAccessor.jumpTo и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.InfiniteClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.InfiniteClipEnvelope.ticks, com.sun.scenario.animation.shared.InfiniteClipEnvelope.deltaTicks, com.sun.scenario.animation.shared.InfiniteClipEnvelope.autoReverse, com.sun.scenario.animation.shared.InfiniteClipEnvelope.cyclePos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAutoReverse(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.setAutoReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
