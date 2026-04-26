package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AsyncAppender$AsyncThread.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class AsyncAppender$AsyncThread extends org.apache.logging.log4j.core.util.Log4jThread {

    // ========== ПОЛЯ ==========
    private volatile boolean shutdown;
    private final java.util.List appenders;
    private final java.util.concurrent.BlockingQueue queue;
    final org.apache.logging.log4j.core.appender.AsyncAppender this$0;

    // ========== МЕТОДЫ ==========

    public AsyncAppender$AsyncThread(org.apache.logging.log4j.core.appender.AsyncAppender arg0, java.util.List arg1, java.util.concurrent.BlockingQueue arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "AsyncAppender-"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.AsyncAppender.access$100, java.util.concurrent.atomic.AtomicLong.getAndIncrement, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.this$0, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.shutdown, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.appenders, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 117
        // Строковые константы: "AsyncAppender.AsyncThread shut...", "Ignoring event of class {}", "AsyncAppender.AsyncThread stop..."
        // Вызовы методов: java.util.concurrent.BlockingQueue.take, org.apache.logging.log4j.core.appender.AsyncAppender.access$200, java.util.concurrent.BlockingQueue.isEmpty, org.apache.logging.log4j.core.LogEvent.setEndOfBatch, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.callAppenders и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.shutdown, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.queue, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean callAppenders(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.AppenderControl.callAppender
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.appenders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void shutdown() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.concurrent.BlockingQueue.isEmpty, org.apache.logging.log4j.core.appender.AsyncAppender.access$200, java.util.concurrent.BlockingQueue.offer, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.getState, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.interrupt
        // Доступ к полям: org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.shutdown, org.apache.logging.log4j.core.appender.AsyncAppender$AsyncThread.queue, java.lang.Thread$State.TIMED_WAITING, java.lang.Thread$State.WAITING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
