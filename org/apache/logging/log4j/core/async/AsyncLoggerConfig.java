package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerConfig.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncLoggerConfig extends org.apache.logging.log4j.core.config.LoggerConfig {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate delegate;

    // ========== МЕТОДЫ ==========

    protected AsyncLoggerConfig(java.lang.String arg0, java.util.List arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.Level arg3, boolean arg4, org.apache.logging.log4j.core.config.Property[] arg5, org.apache.logging.log4j.core.config.Configuration arg6, boolean arg7) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.<init>, org.apache.logging.log4j.core.config.Configuration.getAsyncLoggerConfigDelegate, org.apache.logging.log4j.core.async.AsyncLoggerConfig.getLogEventFactory, org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate.setLogEventFactory
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfig.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void callAppenders(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfig.populateLazilyInitializedFields, org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate.tryEnqueue, org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate.getEventRoute, org.apache.logging.log4j.core.async.EventRoute.logMessage
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfig.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void populateLazilyInitializedFields(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getSource, org.apache.logging.log4j.core.LogEvent.getThreadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void callAppendersInCurrentThread(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.callAppenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void callAppendersInBackgroundThread(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate.enqueueEvent
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfig.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void asyncCallAppenders(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.callAppenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String displayName() {
        // Байткод инструкций: 12
        // Строковые константы: "", "root"
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfig.getName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void start() {
        // Байткод инструкций: 8
        // Строковые константы: "AsyncLoggerConfig[{}] starting..."
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfig.displayName, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.config.LoggerConfig.start
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfig.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "AsyncLoggerConfig[{}] stopping..."
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfig.setStopping, org.apache.logging.log4j.core.config.LoggerConfig.stop, org.apache.logging.log4j.core.async.AsyncLoggerConfig.displayName, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.async.AsyncLoggerConfig.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfig.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.jmx.RingBufferAdmin createRingBufferAdmin(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfig.getName, org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate.createRingBufferAdmin
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfig.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.config.LoggerConfig createLogger(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, org.apache.logging.log4j.core.config.AppenderRef[] arg4, org.apache.logging.log4j.core.config.Property[] arg5, org.apache.logging.log4j.core.config.Configuration arg6, org.apache.logging.log4j.core.Filter arg7) {
        // Байткод инструкций: 54
        // Строковые константы: "Loggers cannot be configured w...", "Invalid Log level specified: {...", "root" и еще 1
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.util.Arrays.asList, org.apache.logging.log4j.Level.toLevel, java.lang.String.equals, org.apache.logging.log4j.core.util.Booleans.parseBoolean и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfig.LOGGER, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static boolean includeLocation(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Boolean.parseBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
