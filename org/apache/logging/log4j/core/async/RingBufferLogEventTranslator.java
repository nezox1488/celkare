package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/RingBufferLogEventTranslator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RingBufferLogEventTranslator implements com.lmax.disruptor.EventTranslator {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.ContextDataInjector injector;
    private org.apache.logging.log4j.core.async.AsyncLogger asyncLogger;
    private java.lang.String loggerName;
    protected org.apache.logging.log4j.Marker marker;
    protected java.lang.String fqcn;
    protected org.apache.logging.log4j.Level level;
    protected org.apache.logging.log4j.message.Message message;
    protected java.lang.Throwable thrown;
    private org.apache.logging.log4j.ThreadContext$ContextStack contextStack;
    private long threadId;
    private java.lang.String threadName;
    private int threadPriority;
    private java.lang.StackTraceElement location;
    private long currentTimeMillis;
    private long nanoTime;

    // ========== МЕТОДЫ ==========

    public RingBufferLogEventTranslator() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.ContextDataInjectorFactory.createInjector, java.lang.Thread.currentThread, java.lang.Thread.getId, java.lang.Thread.getName
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.injector, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.threadId, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.threadName, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translateTo(org.apache.logging.log4j.core.async.RingBufferLogEvent arg0, long arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.getContextData, org.apache.logging.log4j.core.ContextDataInjector.injectContextData, org.apache.logging.log4j.core.async.RingBufferLogEvent.setValues, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.clear
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.asyncLogger, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.loggerName, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.marker, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.fqcn, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clear() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.setBasicValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBasicValues(org.apache.logging.log4j.core.async.AsyncLogger arg0, java.lang.String arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, org.apache.logging.log4j.Level arg4, org.apache.logging.log4j.message.Message arg5, java.lang.Throwable arg6, org.apache.logging.log4j.ThreadContext$ContextStack arg7, java.lang.StackTraceElement arg8, long arg9, long arg10) {
        // Байткод инструкций: 34
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.asyncLogger, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.loggerName, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.marker, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.fqcn, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateThreadValues() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getId, java.lang.Thread.getName, java.lang.Thread.getPriority
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.threadId, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.threadName, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translateTo(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.translateTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
