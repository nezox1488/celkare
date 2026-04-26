package com.sun.scenario.animation.shared;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/shared/MultiLoopClipEnvelope.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class MultiLoopClipEnvelope extends com.sun.scenario.animation.shared.ClipEnvelope {

    // ========== ПОЛЯ ==========
    protected boolean autoReverse;
    protected long cyclePos;

    // ========== МЕТОДЫ ==========

    protected MultiLoopClipEnvelope(javafx.animation.Animation arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.shared.ClipEnvelope.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isAutoReverse() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.autoReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAutoReverse(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.autoReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long ticksRateChange(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.round
        // Доступ к полям: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.ticks, com.sun.scenario.animation.shared.MultiLoopClipEnvelope.deltaTicks, com.sun.scenario.animation.shared.MultiLoopClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected boolean isDirectionChanged(double arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.rate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isDuringEvenCycle() {
        // Байткод инструкций: 17
        // Числовые константы: 2
        // Доступ к полям: com.sun.scenario.animation.shared.MultiLoopClipEnvelope.ticks, com.sun.scenario.animation.shared.MultiLoopClipEnvelope.cycleTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
