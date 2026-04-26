package com.sun.scenario.animation;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/AbstractPrimaryTimer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AbstractPrimaryTimer {

    // ========== ПОЛЯ ==========
    protected static final java.lang.String FULLSPEED_PROP = "javafx.animation.fullspeed";
    private static boolean fullspeed;
    protected static final java.lang.String ADAPTIVE_PULSE_PROP = "com.sun.scenario.animation.adaptivepulse";
    private static boolean useAdaptivePulse;
    protected static final java.lang.String PULSE_PROP = "javafx.animation.pulse";
    protected static final java.lang.String FRAMERATE_PROP = "javafx.animation.framerate";
    protected static final java.lang.String FIXED_PULSE_LENGTH_PROP = "com.sun.scenario.animation.fixed.pulse.length";
    protected static final java.lang.String ANIMATION_MBEAN_ENABLED = "com.sun.scenario.animation.AnimationMBean.enabled";
    protected static final boolean enableAnimationMBean = 0;
    private final int PULSE_DURATION_NS;
    private final int PULSE_DURATION_TICKS;
    private static javafx.util.Callback pcl;
    private boolean paused;
    private long totalPausedTime;
    private long startPauseTime;
    private com.sun.scenario.animation.shared.PulseReceiver[] receivers;
    private int receiversLength;
    private boolean receiversLocked;
    private com.sun.scenario.animation.shared.TimerReceiver[] animationTimers;
    private int animationTimersLength;
    private boolean animationTimersLocked;
    private final long fixedPulseLength;
    private long debugNanos;
    private final com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop theMainLoop;

    // ========== МЕТОДЫ ==========

    boolean isPaused() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    long getTotalPausedTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.totalPausedTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getStartPauseTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.startPauseTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getDefaultResolution() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.PULSE_DURATION_TICKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void pause() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.nanos
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.paused, com.sun.scenario.animation.AbstractPrimaryTimer.startPauseTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resume() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.nanos
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.paused, com.sun.scenario.animation.AbstractPrimaryTimer.totalPausedTime, com.sun.scenario.animation.AbstractPrimaryTimer.startPauseTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long nanos() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.System.nanoTime
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.fixedPulseLength, com.sun.scenario.animation.AbstractPrimaryTimer.debugNanos, com.sun.scenario.animation.AbstractPrimaryTimer.paused, com.sun.scenario.animation.AbstractPrimaryTimer.startPauseTime, com.sun.scenario.animation.AbstractPrimaryTimer.totalPausedTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isFullspeed() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.fullspeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected AbstractPrimaryTimer() {
        // Байткод инструкций: 47
        // Строковые константы: "com.sun.scenario.animation.fix..."
        // Числовые константы: 1000000000, 1000.0
        // Вызовы методов: java.lang.Object.<init>, com.sun.scenario.animation.AbstractPrimaryTimer.getPulseDuration, com.sun.javafx.animation.TickCalculation.fromMillis, java.lang.Boolean.getBoolean, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.<init>
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.PULSE_DURATION_NS, com.sun.scenario.animation.AbstractPrimaryTimer.PULSE_DURATION_TICKS, com.sun.scenario.animation.AbstractPrimaryTimer.paused, com.sun.scenario.animation.AbstractPrimaryTimer.receivers, com.sun.scenario.animation.AbstractPrimaryTimer.animationTimers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPulseReceiver(com.sun.scenario.animation.shared.PulseReceiver arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.Arrays.copyOf, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.updateAnimationRunnable и другие...
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.receiversLength, com.sun.scenario.animation.AbstractPrimaryTimer.receivers, com.sun.scenario.animation.AbstractPrimaryTimer.receiversLocked, com.sun.scenario.animation.AbstractPrimaryTimer.theMainLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removePulseReceiver(com.sun.scenario.animation.shared.PulseReceiver arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: [Lcom.sun.scenario.animation.shared.PulseReceiver;.clone, java.lang.System.arraycopy, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.updateAnimationRunnable и другие...
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.receiversLocked, com.sun.scenario.animation.AbstractPrimaryTimer.receivers, com.sun.scenario.animation.AbstractPrimaryTimer.receiversLength, com.sun.scenario.animation.AbstractPrimaryTimer.theMainLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAnimationTimer(com.sun.scenario.animation.shared.TimerReceiver arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.Arrays.copyOf, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.updateAnimationRunnable и другие...
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.animationTimersLength, com.sun.scenario.animation.AbstractPrimaryTimer.animationTimers, com.sun.scenario.animation.AbstractPrimaryTimer.animationTimersLocked, com.sun.scenario.animation.AbstractPrimaryTimer.theMainLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAnimationTimer(com.sun.scenario.animation.shared.TimerReceiver arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: [Lcom.sun.scenario.animation.shared.TimerReceiver;.clone, java.lang.System.arraycopy, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.updateAnimationRunnable и другие...
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.animationTimersLocked, com.sun.scenario.animation.AbstractPrimaryTimer.animationTimers, com.sun.scenario.animation.AbstractPrimaryTimer.animationTimersLength, com.sun.scenario.animation.AbstractPrimaryTimer.theMainLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void recordStart(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void recordEnd() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void recordAnimationEnd() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void postUpdateAnimationRunnable(com.sun.scenario.DelayedRunnable arg0);

    protected abstract int getPulseDuration(int arg0);

    protected void timePulseImpl(long arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: com.sun.javafx.animation.TickCalculation.fromNano, com.sun.scenario.animation.shared.PulseReceiver.timePulse, com.sun.scenario.animation.AbstractPrimaryTimer.recordAnimationEnd, com.sun.scenario.animation.shared.TimerReceiver.handle и другие...
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.fixedPulseLength, com.sun.scenario.animation.AbstractPrimaryTimer.debugNanos, com.sun.scenario.animation.AbstractPrimaryTimer.receivers, com.sun.scenario.animation.AbstractPrimaryTimer.receiversLength, com.sun.scenario.animation.AbstractPrimaryTimer.receiversLocked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$static$0(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "javafx.animation.fullspeed", "com.sun.scenario.animation.ada...", "com.sun.scenario.animation.Ani..." и еще 3
        // Вызовы методов: java.lang.String.hashCode, java.lang.String.equals, com.sun.scenario.Settings.getBoolean, com.sun.scenario.animation.AnimationPulse.getDefaultBean, com.sun.scenario.animation.AnimationPulse.setEnabled и другие...
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer.fullspeed, com.sun.scenario.animation.AbstractPrimaryTimer.useAdaptivePulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
