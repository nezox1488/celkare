package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PrimaryTimer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PrimaryTimer extends com.sun.scenario.animation.AbstractPrimaryTimer {

    // ========== ПОЛЯ ==========
    private static final java.lang.Object PRIMARY_TIMER_KEY;

    // ========== МЕТОДЫ ==========

    private PrimaryTimer() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized com.sun.javafx.tk.quantum.PrimaryTimer getInstance() {
        // Байткод инструкций: 29
        // Строковые константы: "com.sun.scenario.animation.Ani..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getContextMap, java.util.Map.get, com.sun.javafx.tk.quantum.PrimaryTimer.<init>, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.quantum.PrimaryTimer.PRIMARY_TIMER_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int getPulseDuration(int arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "javafx.animation.framerate", "javafx.animation.framerate", "javafx.animation.pulse" и еще 1
        // Вызовы методов: com.sun.scenario.Settings.get, com.sun.scenario.Settings.getInt, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getRefreshRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void postUpdateAnimationRunnable(com.sun.scenario.DelayedRunnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.setAnimationRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void recordStart(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getDefaultBean, com.sun.scenario.animation.AnimationPulse.recordStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void recordEnd() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getDefaultBean, com.sun.scenario.animation.AnimationPulse.recordEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void recordAnimationEnd() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.animation.AnimationPulse.getDefaultBean, com.sun.scenario.animation.AnimationPulse.recordAnimationEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
