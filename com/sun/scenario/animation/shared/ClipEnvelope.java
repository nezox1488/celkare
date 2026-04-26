package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/ClipEnvelope.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ClipEnvelope {

    // ========== ПОЛЯ ==========
    protected static final long INDEFINITE = 9223372036854775807;
    protected static final double EPSILON = 1.0E-12;
    protected javafx.animation.Animation animation;
    protected double rate;
    protected long cycleTicks;
    protected long deltaTicks;
    protected long ticks;
    protected double currentRate;
    protected boolean inTimePulse;
    protected boolean aborted;

    // ========== МЕТОДЫ ==========

    protected ClipEnvelope(javafx.animation.Animation arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Animation.getCycleDuration, com.sun.javafx.animation.TickCalculation.fromDuration, javafx.animation.Animation.getRate
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.rate, com.sun.scenario.animation.shared.ClipEnvelope.cycleTicks, com.sun.scenario.animation.shared.ClipEnvelope.deltaTicks, com.sun.scenario.animation.shared.ClipEnvelope.ticks, com.sun.scenario.animation.shared.ClipEnvelope.currentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.scenario.animation.shared.ClipEnvelope create(javafx.animation.Animation arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.animation.Animation.getCycleCount, javafx.animation.Animation.getCycleDuration, javafx.util.Duration.isIndefinite, com.sun.scenario.animation.shared.SingleLoopClipEnvelope.<init>, com.sun.scenario.animation.shared.InfiniteClipEnvelope.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void setAutoReverse(boolean arg0);

    public abstract com.sun.scenario.animation.shared.ClipEnvelope setCycleDuration(javafx.util.Duration arg0);

    public abstract com.sun.scenario.animation.shared.ClipEnvelope setCycleCount(int arg0);

    public abstract void setRate(double arg0);

    protected abstract double calculateCurrentRate();

    protected void setInternalCurrentRate(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.currentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setCurrentRate(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.animation.shared.AnimationAccessor.getDefault, com.sun.scenario.animation.shared.AnimationAccessor.setCurrentRate
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.currentRate, com.sun.scenario.animation.shared.ClipEnvelope.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getCurrentRate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.currentRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected long ticksRateChange(double arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.round
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.ticks, com.sun.scenario.animation.shared.ClipEnvelope.deltaTicks, com.sun.scenario.animation.shared.ClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void updateCycleTicks(javafx.util.Duration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.animation.TickCalculation.fromDuration
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.cycleTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean wasSynched() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.cycleTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void start() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.animation.shared.ClipEnvelope.calculateCurrentRate, com.sun.scenario.animation.shared.ClipEnvelope.setCurrentRate
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.ticks, com.sun.scenario.animation.shared.ClipEnvelope.deltaTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void timePulse(long arg0);

    public abstract void jumpTo(long arg0);

    public final void abortCurrentPulse() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.scenario.animation.shared.ClipEnvelope.inTimePulse, com.sun.scenario.animation.shared.ClipEnvelope.aborted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
