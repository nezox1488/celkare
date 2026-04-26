package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/SingleLoopClipEnvelope.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SingleLoopClipEnvelope extends com.sun.scenario.animation.shared.ClipEnvelope {

    // ========== ПОЛЯ ==========
    private int cycleCount;

    // ========== МЕТОДЫ ==========

    protected SingleLoopClipEnvelope(javafx.animation.Animation arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.animation.shared.ClipEnvelope.<init>, javafx.animation.Animation.getCycleCount
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAutoReverse(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.animation.shared.ClipEnvelope setCycleDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.util.Duration.isIndefinite, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.create, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.updateCycleTicks
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.cycleCount, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.animation.shared.ClipEnvelope setCycleCount(int arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.create
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.animation, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRate(double arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 1.0E-12
        // Вызовы методов: javafx.animation.Animation.getStatus, java.lang.Math.abs, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.setInternalCurrentRate, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.ticksRateChange, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.abortCurrentPulse
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.animation, javafx.animation.Animation$Status.STOPPED, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.currentRate, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.rate, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.ticks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected double calculateCurrentRate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean wasSynched() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.scenario.animation.shared.ClipEnvelope.wasSynched
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.cycleCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void timePulse(long arg0) {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.Math.round, com.sun.javafx.util.Utils.clamp, com.sun.scenario.animation.shared.AnimationAccessor.getDefault, com.sun.scenario.animation.shared.AnimationAccessor.playTo, com.sun.scenario.animation.shared.AnimationAccessor.finished и другие...
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.aborted, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.inTimePulse, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.currentRate, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.deltaTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void jumpTo(long arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.util.Utils.clamp, com.sun.scenario.animation.shared.AnimationAccessor.getDefault, com.sun.scenario.animation.shared.AnimationAccessor.jumpTo, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.abortCurrentPulse
        // Доступ к полям: com.sun.scenario.animation.shared.SingleLoopClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.deltaTicks, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.ticks, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
