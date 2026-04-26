package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/Log4jThreadFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Log4jThreadFactory implements java.util.concurrent.ThreadFactory {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PREFIX = "TF-";
    private static final java.util.concurrent.atomic.AtomicInteger FACTORY_NUMBER;
    private static final java.util.concurrent.atomic.AtomicInteger THREAD_NUMBER;
    private final boolean daemon;
    private final java.lang.ThreadGroup group;
    private final int priority;
    private final java.lang.String threadNamePrefix;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.util.Log4jThreadFactory createDaemonThreadFactory(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.Log4jThreadFactory createThreadFactory(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Log4jThreadFactory(java.lang.String arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "TF-", "-", "-"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicInteger.getAndIncrement, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.util.Log4jThreadFactory.FACTORY_NUMBER, org.apache.logging.log4j.core.util.Log4jThreadFactory.threadNamePrefix, org.apache.logging.log4j.core.util.Log4jThreadFactory.daemon, org.apache.logging.log4j.core.util.Log4jThreadFactory.priority, org.apache.logging.log4j.core.util.Log4jThreadFactory.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Thread newThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicInteger.getAndIncrement, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.util.Log4jThread.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.Log4jThreadFactory.group, org.apache.logging.log4j.core.util.Log4jThreadFactory.threadNamePrefix, org.apache.logging.log4j.core.util.Log4jThreadFactory.THREAD_NUMBER, org.apache.logging.log4j.core.util.Log4jThreadFactory.daemon, org.apache.logging.log4j.core.util.Log4jThreadFactory.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
