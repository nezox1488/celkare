package com.sun.scenario.animation;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/AbstractPrimaryTimer$MainLoop.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class AbstractPrimaryTimer$MainLoop implements com.sun.scenario.DelayedRunnable {

    // ========== ПОЛЯ ==========
    private boolean inactive;
    private long nextPulseTime;
    private long lastPulseDuration;
    final com.sun.scenario.animation.AbstractPrimaryTimer this$0;

    // ========== МЕТОДЫ ==========

    private AbstractPrimaryTimer$MainLoop(com.sun.scenario.animation.AbstractPrimaryTimer arg0) {
        // Байткод инструкций: 17
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Object.<init>, com.sun.scenario.animation.AbstractPrimaryTimer.nanos
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.this$0, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.inactive, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.nextPulseTime, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.lastPulseDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 32
        // Числовые константы: 1000000
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.nanos, com.sun.scenario.animation.AbstractPrimaryTimer.recordStart, com.sun.scenario.animation.AbstractPrimaryTimer.timePulseImpl, com.sun.scenario.animation.AbstractPrimaryTimer.recordEnd, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.updateNextPulseTime
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.this$0, com.sun.scenario.animation.AbstractPrimaryTimer.paused, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.nextPulseTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getDelay() {
        // Байткод инструкций: 15
        // Числовые константы: 1000000
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.nanos, java.lang.Math.max
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.this$0, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.nextPulseTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void updateNextPulseTime(long arg0) {
        // Байткод инструкций: 94
        // Числовые константы: 500000, 2, 2000000, 2000000
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.nanos и другие...
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.this$0, com.sun.scenario.animation.AbstractPrimaryTimer.fullspeed, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.nextPulseTime, com.sun.scenario.animation.AbstractPrimaryTimer.useAdaptivePulse, com.sun.scenario.animation.AbstractPrimaryTimer.PULSE_DURATION_NS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateAnimationRunnable() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.postUpdateAnimationRunnable
        // Доступ к полям: com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.this$0, com.sun.scenario.animation.AbstractPrimaryTimer.animationTimersLength, com.sun.scenario.animation.AbstractPrimaryTimer.receiversLength, com.sun.scenario.animation.AbstractPrimaryTimer$MainLoop.inactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
