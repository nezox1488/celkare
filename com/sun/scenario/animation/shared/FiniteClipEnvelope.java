package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/FiniteClipEnvelope.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class FiniteClipEnvelope extends com.sun.scenario.animation.shared.MultiLoopClipEnvelope {

    // ========== ПОЛЯ ==========
    private int cycleCount;
    private long totalTicks;

    // ========== МЕТОДЫ ==========

    protected FiniteClipEnvelope(javafx.animation.Animation arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.<init>, javafx.animation.Animation.isAutoReverse, javafx.animation.Animation.getCycleCount, com.sun.scenario.animation.shared.FiniteClipEnvelope.updateTotalTicks
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.autoReverse, com.sun.scenario.animation.shared.FiniteClipEnvelope.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.animation.shared.ClipEnvelope setCycleDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.util.Duration.isIndefinite, com.sun.scenario.animation.shared.FiniteClipEnvelope.create, com.sun.scenario.animation.shared.FiniteClipEnvelope.updateCycleTicks, com.sun.scenario.animation.shared.FiniteClipEnvelope.updateTotalTicks
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.animation.shared.ClipEnvelope setCycleCount(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.scenario.animation.shared.FiniteClipEnvelope.create, com.sun.scenario.animation.shared.FiniteClipEnvelope.updateTotalTicks
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.animation, com.sun.scenario.animation.shared.FiniteClipEnvelope.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRate(double arg0) {
        // Байткод инструкций: 58
        // Числовые константы: 1.0E-12
        // Вызовы методов: com.sun.scenario.animation.shared.FiniteClipEnvelope.isDirectionChanged, javafx.animation.Animation.getStatus, java.lang.Math.abs, com.sun.scenario.animation.shared.FiniteClipEnvelope.setInternalCurrentRate, com.sun.scenario.animation.shared.FiniteClipEnvelope.ticksRateChange и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.totalTicks, com.sun.scenario.animation.shared.FiniteClipEnvelope.ticks, com.sun.scenario.animation.shared.FiniteClipEnvelope.animation, javafx.animation.Animation$Status.STOPPED, com.sun.scenario.animation.shared.FiniteClipEnvelope.currentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected double calculateCurrentRate() {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.scenario.animation.shared.FiniteClipEnvelope.isDuringEvenCycle
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.autoReverse, com.sun.scenario.animation.shared.FiniteClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void updateTotalTicks() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.cycleCount, com.sun.scenario.animation.shared.FiniteClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.FiniteClipEnvelope.totalTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void timePulse(long arg0) {
        // Байткод инструкций: 221
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.round, com.sun.javafx.util.Utils.clamp, com.sun.scenario.animation.shared.AnimationAccessor.getDefault, com.sun.scenario.animation.shared.AnimationAccessor.playTo и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.FiniteClipEnvelope.aborted, com.sun.scenario.animation.shared.FiniteClipEnvelope.inTimePulse, com.sun.scenario.animation.shared.FiniteClipEnvelope.ticks, com.sun.scenario.animation.shared.FiniteClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void jumpTo(long arg0) {
        // Байткод инструкций: 166
        // Числовые константы: 2
        // Вызовы методов: com.sun.javafx.util.Utils.clamp, javafx.animation.Animation.getStatus, java.lang.Math.abs, com.sun.scenario.animation.shared.FiniteClipEnvelope.setCurrentRate, com.sun.scenario.animation.shared.AnimationAccessor.getDefault и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.FiniteClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.FiniteClipEnvelope.ticks, com.sun.scenario.animation.shared.FiniteClipEnvelope.rate, com.sun.scenario.animation.shared.FiniteClipEnvelope.totalTicks, com.sun.scenario.animation.shared.FiniteClipEnvelope.deltaTicks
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
