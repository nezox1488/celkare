package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/Log4jThread.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Log4jThread extends java.lang.Thread {

    // ========== ПОЛЯ ==========
    static final java.lang.String PREFIX = "Log4j2-";
    private static final java.util.concurrent.atomic.AtomicLong threadInitNumber;

    // ========== МЕТОДЫ ==========

    private static long nextThreadNum() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndIncrement
        // Доступ к полям: org.apache.logging.log4j.core.util.Log4jThread.threadInitNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static java.lang.String toThreadName(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Log4j2-"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Log4jThread() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.nextThreadNum, java.lang.Long.valueOf, org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.nextThreadNum, java.lang.Long.valueOf, org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jThread(java.lang.Runnable arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jThread(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jThread(java.lang.ThreadGroup arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.nextThreadNum, java.lang.Long.valueOf, org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jThread(java.lang.ThreadGroup arg0, java.lang.Runnable arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jThread(java.lang.ThreadGroup arg0, java.lang.Runnable arg1, java.lang.String arg2, long arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jThread(java.lang.ThreadGroup arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.toThreadName, java.lang.Thread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
