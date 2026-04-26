package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerContext.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncLoggerContext extends org.apache.logging.log4j.core.LoggerContext {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.async.AsyncLoggerDisruptor loggerDisruptor;

    // ========== МЕТОДЫ ==========

    public AsyncLoggerContext(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.<init>, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsyncLoggerContext(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.<init>, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsyncLoggerContext(java.lang.String arg0, java.lang.Object arg1, java.net.URI arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.<init>, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsyncLoggerContext(java.lang.String arg0, java.lang.Object arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.<init>, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.core.Logger newInstance(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, org.apache.logging.log4j.message.MessageFactory arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLogger.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "AsyncContext[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.LoggerContext.setName, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.setContextName
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.start, org.apache.logging.log4j.core.LoggerContext.start
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerContext.maybeStartHelper, org.apache.logging.log4j.core.LoggerContext.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void maybeStartHelper(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "[{}] Not starting Disruptor fo..."
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.getLogger, org.apache.logging.log4j.core.async.AsyncLoggerContext.getName, org.apache.logging.log4j.status.StatusLogger.debug, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.start
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerContext.setStopping, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.stop, org.apache.logging.log4j.core.LoggerContext.stop
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.jmx.RingBufferAdmin createRingBufferAdmin() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerContext.getName, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.createRingBufferAdmin
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUseThreadLocals(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.setUseThreadLocals
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerContext.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
