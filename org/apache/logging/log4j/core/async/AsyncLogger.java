package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLogger.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncLogger extends org.apache.logging.log4j.core.Logger implements com.lmax.disruptor.EventTranslatorVararg {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    private static final org.apache.logging.log4j.core.util.Clock CLOCK;
    private static final org.apache.logging.log4j.core.ContextDataInjector CONTEXT_DATA_INJECTOR;
    private static final org.apache.logging.log4j.core.async.ThreadNameCachingStrategy THREAD_NAME_CACHING_STRATEGY;
    private final java.lang.ThreadLocal threadLocalTranslator;
    private final org.apache.logging.log4j.core.async.AsyncLoggerDisruptor loggerDisruptor;
    private volatile boolean includeLocation;
    private volatile org.apache.logging.log4j.core.util.NanoClock nanoClock;

    // ========== МЕТОДЫ ==========

    public AsyncLogger(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, org.apache.logging.log4j.message.MessageFactory arg2, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.Logger.<init>, java.lang.ThreadLocal.<init>, org.apache.logging.log4j.core.config.LoggerConfig.isIncludeLocation, org.apache.logging.log4j.core.LoggerContext.getConfiguration, org.apache.logging.log4j.core.config.Configuration.getNanoClock
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.threadLocalTranslator, org.apache.logging.log4j.core.async.AsyncLogger.loggerDisruptor, org.apache.logging.log4j.core.async.AsyncLogger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig, org.apache.logging.log4j.core.async.AsyncLogger.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getNanoClock, org.apache.logging.log4j.core.config.Configuration.getLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.isIncludeLocation, org.apache.logging.log4j.core.Logger.updateConfiguration
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.nanoClock, org.apache.logging.log4j.core.async.AsyncLogger.name, org.apache.logging.log4j.core.async.AsyncLogger.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.logging.log4j.core.util.NanoClock getNanoClock() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.async.RingBufferLogEventTranslator getCachedTranslator() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.threadLocalTranslator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.isUseThreadLocals, org.apache.logging.log4j.core.async.AsyncLogger.logWithThreadLocalTranslator, org.apache.logging.log4j.core.async.AsyncLogger.logWithVarargTranslator
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isReused(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void logWithThreadLocalTranslator(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLogger.getCachedTranslator, org.apache.logging.log4j.core.async.AsyncLogger.initTranslator, org.apache.logging.log4j.core.async.AsyncLogger.initTranslatorThreadValues, org.apache.logging.log4j.core.async.AsyncLogger.publish
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void publish(org.apache.logging.log4j.core.async.RingBufferLogEventTranslator arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.tryPublish, org.apache.logging.log4j.core.async.AsyncLogger.handleRingBufferFull
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.loggerDisruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleRingBufferFull(org.apache.logging.log4j.core.async.RingBufferLogEventTranslator arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Unknown EventRoute "
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.getEventRoute, org.apache.logging.log4j.core.async.EventRoute.ordinal, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.enqueueLogMessageInfo, org.apache.logging.log4j.core.async.AsyncLogger.logMessageInCurrentThread, java.lang.StringBuilder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.loggerDisruptor, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.level, org.apache.logging.log4j.core.async.AsyncLogger$1.$SwitchMap$org$apache$logging$log4j$core$async$EventRoute, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.fqcn, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initTranslator(org.apache.logging.log4j.core.async.RingBufferLogEventTranslator arg0, java.lang.String arg1, org.apache.logging.log4j.Level arg2, org.apache.logging.log4j.Marker arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.getImmutableStack, org.apache.logging.log4j.core.async.AsyncLogger.calcLocationIfRequested, org.apache.logging.log4j.core.util.Clock.currentTimeMillis, org.apache.logging.log4j.core.util.NanoClock.nanoTime, org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.setBasicValues
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.name, org.apache.logging.log4j.core.async.AsyncLogger.CLOCK, org.apache.logging.log4j.core.async.AsyncLogger.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initTranslatorThreadValues(org.apache.logging.log4j.core.async.RingBufferLogEventTranslator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEventTranslator.updateThreadValues
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.THREAD_NAME_CACHING_STRATEGY, org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.UNCACHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StackTraceElement calcLocationIfRequested(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.calcLocation
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void logWithVarargTranslator(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 60
        // Строковые константы: "Ignoring log event after Log4j..."
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.getDisruptor, org.apache.logging.log4j.status.StatusLogger.error, org.apache.logging.log4j.core.async.AsyncLogger.canFormatMessageInBackground, org.apache.logging.log4j.core.async.AsyncLogger.isReused, org.apache.logging.log4j.message.Message.getFormattedMessage и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.loggerDisruptor, org.apache.logging.log4j.core.async.AsyncLogger.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean canFormatMessageInBackground(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isAnnotationPresent
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.FORMAT_MESSAGES_IN_BACKGROUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void translateTo(org.apache.logging.log4j.core.async.RingBufferLogEvent arg0, long arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.getImmutableStack, java.lang.Thread.currentThread, org.apache.logging.log4j.core.async.ThreadNameCachingStrategy.getThreadName, org.apache.logging.log4j.core.async.AsyncLogger.getName, org.apache.logging.log4j.core.async.RingBufferLogEvent.getContextData и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.THREAD_NAME_CACHING_STRATEGY, org.apache.logging.log4j.core.async.AsyncLogger.CONTEXT_DATA_INJECTOR, org.apache.logging.log4j.core.async.AsyncLogger.CLOCK, org.apache.logging.log4j.core.async.AsyncLogger.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void logMessageInCurrentThread(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.async.AsyncLogger.getName, org.apache.logging.log4j.core.config.ReliabilityStrategy.log
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void actualAsyncLog(org.apache.logging.log4j.core.async.RingBufferLogEvent arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getPropertyList, org.apache.logging.log4j.core.async.RingBufferLogEvent.getContextData, org.apache.logging.log4j.util.StringMap.isFrozen, org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData, org.apache.logging.log4j.util.StringMap.putAll и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLogger.privateConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.loggerConfig, org.apache.logging.log4j.core.Logger$PrivateConfig.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translateTo(java.lang.Object arg0, long arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLogger.translateTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
