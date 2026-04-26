package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Timer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Timer {

    // ========== ПОЛЯ ==========
    private static final double UNSET_PERIOD = -1.0;
    private static final double SET_PERIOD = -2.0;
    private final java.lang.Runnable runnable;
    private long ptr;
    private double period;

    // ========== МЕТОДЫ ==========

    protected abstract long _start(java.lang.Runnable arg0);

    protected abstract long _start(java.lang.Runnable arg0, int arg1);

    protected abstract void _stop(long arg0);

    protected abstract void _pause(long arg0);

    protected abstract void _resume(long arg0);

    protected Timer(java.lang.Runnable arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "runnable shouldn't be null"
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.glass.ui.Timer.period, com.sun.glass.ui.Timer.runnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getMinPeriod() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticTimer_getMinPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getMaxPeriod() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticTimer_getMaxPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void start(int arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "period is out of range", "Failed to start the timer"
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.glass.ui.Timer.getMinPeriod, com.sun.glass.ui.Timer.getMaxPeriod, java.lang.IllegalArgumentException.<init>, com.sun.glass.ui.Timer.stop, com.sun.glass.ui.Timer._start
        // Доступ к полям: com.sun.glass.ui.Timer.ptr, com.sun.glass.ui.Timer.runnable, com.sun.glass.ui.Timer.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void start() {
        // Байткод инструкций: 32
        // Строковые константы: "Failed to start the timer"
        // Числовые константы: -1.0, -2.0
        // Вызовы методов: com.sun.glass.ui.Timer.stop, com.sun.glass.ui.Timer._start, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.glass.ui.Timer.ptr, com.sun.glass.ui.Timer.runnable, com.sun.glass.ui.Timer.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void stop() {
        // Байткод инструкций: 17
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.glass.ui.Timer._stop
        // Доступ к полям: com.sun.glass.ui.Timer.ptr, com.sun.glass.ui.Timer.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void pause() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Timer._pause
        // Доступ к полям: com.sun.glass.ui.Timer.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void resume() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Timer._resume
        // Доступ к полям: com.sun.glass.ui.Timer.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isRunning() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Доступ к полям: com.sun.glass.ui.Timer.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
