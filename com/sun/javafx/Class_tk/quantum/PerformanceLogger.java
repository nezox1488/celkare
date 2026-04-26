package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PerformanceLogger.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PerformanceLogger {

    // ========== ПОЛЯ ==========
    private static final int START_INDEX = 0;
    private static final int LAST_RESERVED = 0;
    private static boolean perfLoggingOn;
    private static boolean useNanoTime;
    private static java.util.Vector times;
    private static java.lang.String logFileName;
    private static java.io.Writer logWriter;
    private static long baseTime;

    // ========== МЕТОДЫ ==========

    public PerformanceLogger() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean loggingEnabled() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.perfLoggingOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static long getCurrentTime() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.System.nanoTime, java.lang.System.currentTimeMillis
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.useNanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void setStartTime(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, com.sun.javafx.tk.quantum.PerformanceLogger.getCurrentTime, com.sun.javafx.tk.quantum.PerformanceLogger.setStartTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setBaseTime(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.baseTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setStartTime(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, com.sun.javafx.tk.quantum.PerformanceLogger$TimeData.<init>, java.util.Vector.set
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.times
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long getStartTime() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, java.util.Vector.get, com.sun.javafx.tk.quantum.PerformanceLogger$TimeData.getTime
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.times
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int setTime(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, com.sun.javafx.tk.quantum.PerformanceLogger.getCurrentTime, com.sun.javafx.tk.quantum.PerformanceLogger.setTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int setTime(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, com.sun.javafx.tk.quantum.PerformanceLogger$TimeData.<init>, java.util.Vector.add, java.util.Vector.size
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.times
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long getTimeAtIndex(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, java.util.Vector.get, com.sun.javafx.tk.quantum.PerformanceLogger$TimeData.getTime
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.times
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String getMessageAtIndex(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, java.util.Vector.get, com.sun.javafx.tk.quantum.PerformanceLogger$TimeData.getMessage
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.times
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void outputLog(java.io.Writer arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.loggingEnabled, java.util.Vector.size, java.util.Vector.get, com.sun.javafx.tk.quantum.PerformanceLogger$TimeData.getMessage, com.sun.javafx.tk.quantum.PerformanceLogger$TimeData.getTime и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.times, com.sun.javafx.tk.quantum.PerformanceLogger.baseTime, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void outputLog() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceLogger.outputLog
        // Доступ к полям: com.sun.javafx.tk.quantum.PerformanceLogger.logWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
