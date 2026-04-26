package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerConfigDisruptor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncLoggerConfigDisruptor extends org.apache.logging.log4j.core.AbstractLifeCycle implements org.apache.logging.log4j.core.async.AsyncLoggerConfigDelegate {

    // ========== ПОЛЯ ==========
    private static final int MAX_DRAIN_ATTEMPTS_BEFORE_SHUTDOWN = 200;
    private static final int SLEEP_MILLIS_BETWEEN_DRAIN_ATTEMPTS = 50;
    private static final com.lmax.disruptor.EventFactory FACTORY;
    private static final com.lmax.disruptor.EventFactory MUTABLE_FACTORY;
    private static final com.lmax.disruptor.EventTranslatorTwoArg TRANSLATOR;
    private static final com.lmax.disruptor.EventTranslatorTwoArg MUTABLE_TRANSLATOR;
    private static final java.util.concurrent.ThreadFactory THREAD_FACTORY;
    private int ringBufferSize;
    private org.apache.logging.log4j.core.async.AsyncQueueFullPolicy asyncQueueFullPolicy;
    private java.lang.Boolean mutable;
    private volatile com.lmax.disruptor.dsl.Disruptor disruptor;
    private java.util.concurrent.ExecutorService executor;
    private long backgroundThreadId;
    private com.lmax.disruptor.EventFactory factory;
    private com.lmax.disruptor.EventTranslatorTwoArg translator;

    // ========== МЕТОДЫ ==========

    public AsyncLoggerConfigDisruptor() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // Доступ к полям: java.lang.Boolean.FALSE, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.mutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLogEventFactory(org.apache.logging.log4j.core.impl.LogEventFactory arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Boolean.booleanValue, java.lang.Boolean.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.mutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void start() {
        // Байткод инструкций: 105
        // Строковые константы: "AsyncLoggerConfigDisruptor not...", "AsyncLoggerConfigDisruptor cre...", "AsyncLoggerConfig.RingBufferSi..." и еще 2
        // Вызовы методов: org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.async.DisruptorUtil.calculateRingBufferSize, org.apache.logging.log4j.core.async.DisruptorUtil.createWaitStrategy, java.util.concurrent.Executors.newSingleThreadExecutor, org.apache.logging.log4j.core.async.DisruptorUtil.getExecutorThreadId и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.LOGGER, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.ringBufferSize, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.THREAD_FACTORY, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 75
        // Строковые константы: "AsyncLoggerConfigDisruptor: di...", "AsyncLoggerConfigDisruptor: sh...", "AsyncLoggerConfigDisruptor: sh..." и еще 1
        // Числовые константы: 50
        // Вызовы методов: org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.setStopping, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.hasBacklog, java.lang.Thread.sleep, com.lmax.disruptor.dsl.Disruptor.shutdown и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.LOGGER, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.executor, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.asyncQueueFullPolicy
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

    public org.apache.logging.log4j.core.async.EventRoute getEventRoute(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.remainingDisruptorCapacity, org.apache.logging.log4j.core.async.AsyncQueueFullPolicy.getRoute
        // Доступ к полям: org.apache.logging.log4j.core.async.EventRoute.DISCARD, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.asyncQueueFullPolicy, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.backgroundThreadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int remainingDisruptorCapacity() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.hasLog4jBeenShutDown, com.lmax.disruptor.dsl.Disruptor.getRingBuffer, com.lmax.disruptor.RingBuffer.remainingCapacity
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.disruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean hasLog4jBeenShutDown(com.lmax.disruptor.dsl.Disruptor arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Ignoring log event after log4j..."
        // Вызовы методов: org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void enqueueEvent(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.async.AsyncLoggerConfig arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Ignoring log event after log4j..."
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.prepareEvent, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.enqueue, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.core.LogEvent prepareEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.ensureImmutable, org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.core.impl.Log4jLogEvent.makeMessageImmutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void enqueue(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.async.AsyncLoggerConfig arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.lmax.disruptor.dsl.Disruptor.getRingBuffer, com.lmax.disruptor.RingBuffer.publishEvent
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.translator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryEnqueue(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.async.AsyncLoggerConfig arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.prepareEvent, com.lmax.disruptor.dsl.Disruptor.getRingBuffer, com.lmax.disruptor.RingBuffer.tryPublishEvent
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.disruptor, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.translator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private org.apache.logging.log4j.core.LogEvent ensureImmutable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.createMemento
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.jmx.RingBufferAdmin createRingBufferAdmin(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.lmax.disruptor.dsl.Disruptor.getRingBuffer, org.apache.logging.log4j.core.jmx.RingBufferAdmin.forAsyncLoggerConfig
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor.disruptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
