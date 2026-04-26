package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PerformanceTrackerHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class PerformanceTrackerHelper {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.tk.quantum.PerformanceTrackerHelper instance;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.tk.quantum.PerformanceTrackerHelper getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceTrackerHelper.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PerformanceTrackerHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.tk.quantum.PerformanceTrackerHelper createInstance() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceTrackerHelper$1.<init>, java.security.AccessController.doPrivileged, com.sun.javafx.tk.quantum.PerformanceTrackerHelper$PerformanceTrackerDummyImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void logEvent(java.lang.String arg0);

    public abstract void outputLog();

    public abstract boolean isPerfLoggingEnabled();

    public final long nanoTime() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer, com.sun.scenario.animation.AbstractPrimaryTimer.nanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
