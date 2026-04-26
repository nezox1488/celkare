package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/BasicThreadFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BasicThreadFactory implements java.util.concurrent.ThreadFactory {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicLong threadCounter;
    private final java.util.concurrent.ThreadFactory wrappedFactory;
    private final java.lang.Thread$UncaughtExceptionHandler uncaughtExceptionHandler;
    private final java.lang.String namingPattern;
    private final java.lang.Integer priority;
    private final java.lang.Boolean daemonFlag;

    // ========== МЕТОДЫ ==========

    private BasicThreadFactory(org.apache.commons.lang3.concurrent.BasicThreadFactory$Builder arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.concurrent.BasicThreadFactory$Builder.access$000, java.util.concurrent.Executors.defaultThreadFactory, org.apache.commons.lang3.concurrent.BasicThreadFactory$Builder.access$100, org.apache.commons.lang3.concurrent.BasicThreadFactory$Builder.access$200
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.wrappedFactory, org.apache.commons.lang3.concurrent.BasicThreadFactory.namingPattern, org.apache.commons.lang3.concurrent.BasicThreadFactory.priority, org.apache.commons.lang3.concurrent.BasicThreadFactory.daemonFlag, org.apache.commons.lang3.concurrent.BasicThreadFactory.uncaughtExceptionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.concurrent.ThreadFactory getWrappedFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.wrappedFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getNamingPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.namingPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Boolean getDaemonFlag() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.daemonFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Integer getPriority() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Thread$UncaughtExceptionHandler getUncaughtExceptionHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.uncaughtExceptionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getThreadCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.threadCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Thread newThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.concurrent.BasicThreadFactory.getWrappedFactory, java.util.concurrent.ThreadFactory.newThread, org.apache.commons.lang3.concurrent.BasicThreadFactory.initializeThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initializeThread(java.lang.Thread arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.commons.lang3.concurrent.BasicThreadFactory.getNamingPattern, java.util.concurrent.atomic.AtomicLong.incrementAndGet, java.lang.Long.valueOf, java.lang.String.format, java.lang.Thread.setName
        // Доступ к полям: org.apache.commons.lang3.concurrent.BasicThreadFactory.threadCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BasicThreadFactory(org.apache.commons.lang3.concurrent.BasicThreadFactory$Builder arg0, org.apache.commons.lang3.concurrent.BasicThreadFactory$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.BasicThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
