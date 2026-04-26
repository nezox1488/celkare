package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PerformanceTrackerHelper$PerformanceTrackerDefaultImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class PerformanceTrackerHelper$PerformanceTrackerDefaultImpl extends com.sun.javafx.tk.quantum.PerformanceTrackerHelper {

    // ========== ПОЛЯ ==========
    private long firstTime;
    private long lastTime;

    // ========== МЕТОДЫ ==========

    private PerformanceTrackerHelper$PerformanceTrackerDefaultImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceTrackerHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logEvent(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.System.currentTimeMillis, com.sun.javafx.tk.quantum.PerformanceLogger.setTime
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceTrackerHelper$PerformanceTrackerDefaultImpl.firstTime, com.sun.javafx.tk.quantum.PerformanceTrackerHelper$PerformanceTrackerDefaultImpl.lastTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void outputLog() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceTrackerHelper$PerformanceTrackerDefaultImpl.logLaunchTime, com.sun.javafx.tk.quantum.PerformanceLogger.outputLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPerfLoggingEnabled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void logLaunchTime() {
        // Байткод инструкций: 29
        // Строковые константы: "", "LaunchTime"
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.getStartTime, java.security.AccessController.doPrivileged, java.lang.String.equals, java.lang.Long.parseLong, com.sun.javafx.tk.quantum.PerformanceLogger.setStartTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String lambda$logLaunchTime$0() {
        // Байткод инструкций: 3
        // Строковые константы: "launchTime"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
