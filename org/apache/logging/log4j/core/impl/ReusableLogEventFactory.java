package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/ReusableLogEventFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReusableLogEventFactory implements org.apache.logging.log4j.core.impl.LogEventFactory {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.async.ThreadNameCachingStrategy THREAD_NAME_CACHING_STRATEGY;
    private static final org.apache.logging.log4j.core.util.Clock CLOCK;
    private static java.lang.ThreadLocal mutableLogEventThreadLocal;
    private final org.apache.logging.log4j.core.ContextDataInjector injector;

    // ========== МЕТОДЫ ==========

    public ReusableLogEventFactory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.ContextDataInjectorFactory.createInjector
        // Доступ к полям: org.apache.logging.log4j.core.impl.ReusableLogEventFactory.injector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent createEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.util.List arg5, java.lang.Throwable arg6) {
        // Байткод инструкций: 118
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.core.impl.MutableLogEvent.<init>, java.lang.Thread.currentThread, java.lang.Thread.getId, org.apache.logging.log4j.core.impl.MutableLogEvent.setThreadId и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ReusableLogEventFactory.mutableLogEventThreadLocal, org.apache.logging.log4j.core.impl.MutableLogEvent.reserved, org.apache.logging.log4j.Level.OFF, org.apache.logging.log4j.core.impl.ReusableLogEventFactory.injector, org.apache.logging.log4j.ThreadContext.EMPTY_STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void release(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.reserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
