package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerDisruptor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class AsyncLoggerDisruptor extends org.apache.logging.log4j.core.AbstractLifeCycle {

    // ========== ПОЛЯ ==========
    private static final int SLEEP_MILLIS_BETWEEN_DRAIN_ATTEMPTS = 50;
    private static final int MAX_DRAIN_ATTEMPTS_BEFORE_SHUTDOWN = 200;
    private volatile com.lmax.disruptor.dsl.Disruptor disruptor;
    private java.util.concurrent.ExecutorService executor;
    private java.lang.String contextName;
    private boolean useThreadLocalTranslator;
    private long backgroundThreadId;
    private org.apache.logging.log4j.core.async.AsyncQueueFullPolicy asyncQueueFullPolicy;
    private int ringBufferSize;

    // ========== МЕТОДЫ ==========

    AsyncLoggerDisruptor(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.useThreadLocalTranslator, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getContextName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContextName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.lmax.disruptor.dsl.Disruptor getDisruptor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.disruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void start() {
        // Байткод инструкций: 111
        // Строковые константы: "[{}] AsyncLoggerDisruptor not ...", "[{}] AsyncLoggerDisruptor crea...", "AsyncLogger.RingBufferSize" и еще 7
        // Вызовы методов: org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.async.DisruptorUtil.calculateRingBufferSize, org.apache.logging.log4j.core.async.DisruptorUtil.createWaitStrategy, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.LOGGER, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.ringBufferSize, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "[{}] AsyncLoggerDisruptor: dis...", "[{}] AsyncLoggerDisruptor: shu...", "[{}] AsyncLoggerDisruptor: shu..." и еще 1
        // Числовые константы: 50
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.getDisruptor, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.setStopping, org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.hasBacklog и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.LOGGER, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.executor, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.asyncQueueFullPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean hasBacklog(com.lmax.disruptor.dsl.Disruptor arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.lmax.disruptor.dsl.Disruptor.getRingBuffer, com.lmax.disruptor.RingBuffer.getBufferSize, com.lmax.disruptor.RingBuffer.hasAvailableCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.jmx.RingBufferAdmin createRingBufferAdmin(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.lmax.disruptor.dsl.Disruptor.getRingBuffer, org.apache.logging.log4j.core.jmx.RingBufferAdmin.forAsyncLogger
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.disruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.core.async.EventRoute getEventRoute(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.remainingDisruptorCapacity, org.apache.logging.log4j.core.async.AsyncQueueFullPolicy.getRoute
        // Доступ к полям: org.apache.logging.log4j.core.async.EventRoute.DISCARD, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.asyncQueueFullPolicy, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.backgroundThreadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int remainingDisruptorCapacity() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.hasLog4jBeenShutDown, com.lmax.disruptor.dsl.Disruptor.getRingBuffer, com.lmax.disruptor.RingBuffer.remainingCapacity
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.disruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean hasLog4jBeenShutDown(com.lmax.disruptor.dsl.Disruptor arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Ignoring log event after log4j..."
        // Вызовы методов: org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryPublish(org.apache.logging.log4j.core.async.RingBufferLogEventTranslator arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "[{}] Ignoring log event after ..."
        // Вызовы методов: com.lmax.disruptor.dsl.Disruptor.getRingBuffer, com.lmax.disruptor.RingBuffer.tryPublishEvent, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.LOGGER, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void enqueueLogMessageInfo(org.apache.logging.log4j.core.async.RingBufferLogEventTranslator arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "[{}] Ignoring log event after ..."
        // Вызовы методов: com.lmax.disruptor.dsl.Disruptor.publishEvent, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.LOGGER, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isUseThreadLocals() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.useThreadLocalTranslator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUseThreadLocals(boolean arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "[{}] AsyncLoggers have been mo...", "threadlocal", "vararg"
        // Вызовы методов: org.apache.logging.log4j.Logger.trace
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.useThreadLocalTranslator, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.LOGGER, org.apache.logging.log4j.core.async.AsyncLoggerDisruptor.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
