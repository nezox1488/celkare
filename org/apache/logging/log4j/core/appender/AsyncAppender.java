package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AsyncAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class AsyncAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_QUEUE_SIZE = 128;
    private static final org.apache.logging.log4j.core.LogEvent SHUTDOWN_LOG_EVENT;
    private static final java.util.concurrent.atomic.AtomicLong THREAD_SEQUENCE;
    private final java.util.concurrent.BlockingQueue queue;
    private final int queueSize;
    private final boolean blocking;
    private final long shutdownTimeout;
    private final org.apache.logging.log4j.core.config.Configuration config;
    private final org.apache.logging.log4j.core.config.AppenderRef[] appenderRefs;
    private final java.lang.String errorRef;
    private final boolean includeLocation;
    private org.apache.logging.log4j.core.config.AppenderControl errorAppender;
    private org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread thread;
    private org.apache.logging.log4j.core.async.AsyncQueueFullPolicy asyncQueueFullPolicy;

    // ========== МЕТОДЫ ==========

    private AsyncAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.config.AppenderRef[] arg2, java.lang.String arg3, int arg4, boolean arg5, boolean arg6, long arg7, org.apache.logging.log4j.core.config.Configuration arg8, boolean arg9, org.apache.logging.log4j.core.async.BlockingQueueFactory arg10) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, org.apache.logging.log4j.core.async.BlockingQueueFactory.create
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.queue, org.apache.logging.log4j.core.appender.AsyncAppender.queueSize, org.apache.logging.log4j.core.appender.AsyncAppender.blocking, org.apache.logging.log4j.core.appender.AsyncAppender.shutdownTimeout, org.apache.logging.log4j.core.appender.AsyncAppender.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 132
        // Строковые константы: "No appender named {} was confi...", "Unable to set up error Appende...", "AsyncAppender-" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getAppenders, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.AppenderRef.getRef, java.util.Map.get, org.apache.logging.log4j.core.config.AppenderRef.getLevel и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.config, org.apache.logging.log4j.core.appender.AsyncAppender.appenderRefs, org.apache.logging.log4j.core.appender.AsyncAppender.LOGGER, org.apache.logging.log4j.core.appender.AsyncAppender.errorRef, org.apache.logging.log4j.core.appender.AsyncAppender.errorAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "AsyncAppender stopping. Queue ...", "Interrupted while stopping Asy...", "AsyncAppender stopped. Queue h..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractAppender.stop, java.util.concurrent.BlockingQueue.size, java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.trace и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.LOGGER, org.apache.logging.log4j.core.appender.AsyncAppender.queue, org.apache.logging.log4j.core.appender.AsyncAppender.thread, org.apache.logging.log4j.core.appender.AsyncAppender.shutdownTimeout, org.apache.logging.log4j.core.appender.AsyncAppender.asyncQueueFullPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "AsyncAppender ", " is not active", "Appender " и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.isStarted, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.AsyncAppender.getName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.includeLocation, org.apache.logging.log4j.core.appender.AsyncAppender.blocking, org.apache.logging.log4j.core.appender.AsyncAppender.asyncQueueFullPolicy, org.apache.logging.log4j.core.appender.AsyncAppender.thread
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

    private boolean transfer(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.TransferQueue.tryTransfer, java.util.concurrent.BlockingQueue.offer
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void logMessageInCurrentThread(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.BlockingQueue.isEmpty, org.apache.logging.log4j.core.LogEvent.setEndOfBatch, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.callAppenders, org.apache.logging.log4j.core.appender.AsyncAppender.logToErrorAppenderIfNecessary
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.queue, org.apache.logging.log4j.core.appender.AsyncAppender.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logMessageInBackgroundThread(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.BlockingQueue.put, org.apache.logging.log4j.core.appender.AsyncAppender.handleInterruptedException, org.apache.logging.log4j.core.appender.AsyncAppender.logToErrorAppenderIfNecessary
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean handleInterruptedException(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Interrupted while waiting for ..."
        // Вызовы методов: java.util.concurrent.BlockingQueue.offer, org.apache.logging.log4j.core.appender.AsyncAppender.getName, org.apache.logging.log4j.Logger.warn, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.queue, org.apache.logging.log4j.core.appender.AsyncAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void logToErrorAppenderIfNecessary(boolean arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.callAppender
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.errorAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.AsyncAppender createAppender(org.apache.logging.log4j.core.config.AppenderRef[] arg0, java.lang.String arg1, boolean arg2, long arg3, int arg4, java.lang.String arg5, boolean arg6, org.apache.logging.log4j.core.Filter arg7, org.apache.logging.log4j.core.config.Configuration arg8, boolean arg9) {
        // Байткод инструкций: 32
        // Строковые константы: "No name provided for AsyncAppe...", "No appender references provide..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.async.ArrayBlockingQueueFactory.<init>, org.apache.logging.log4j.core.appender.AsyncAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.AsyncAppender$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getAppenderRefStrings() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderRef.getRef
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.appenderRefs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIncludeLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBlocking() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.blocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getErrorRef() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.errorRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getQueueCapacity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.queueSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getQueueRemainingCapacity() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.BlockingQueue.remainingCapacity
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    AsyncAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.config.AppenderRef[] arg2, java.lang.String arg3, int arg4, boolean arg5, boolean arg6, long arg7, org.apache.logging.log4j.core.config.Configuration arg8, boolean arg9, org.apache.logging.log4j.core.async.BlockingQueueFactory arg10, org.apache.logging.log4j.core.appender.AsyncAppender$1 arg11) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.concurrent.atomic.AtomicLong access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.THREAD_SEQUENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.LogEvent access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.SHUTDOWN_LOG_EVENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.config.AppenderControl access$300(org.apache.logging.log4j.core.appender.AsyncAppender arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.errorAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
