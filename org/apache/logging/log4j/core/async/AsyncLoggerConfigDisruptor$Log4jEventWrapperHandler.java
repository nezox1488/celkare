package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler implements com.lmax.disruptor.SequenceReportingEventHandler {

    // ========== ПОЛЯ ==========
    private static final int NOTIFY_PROGRESS_THRESHOLD = 50;
    private com.lmax.disruptor.Sequence sequenceCallback;
    private int counter;

    // ========== МЕТОДЫ ==========

    private AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSequenceCallback(com.lmax.disruptor.Sequence arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler.sequenceCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onEvent(org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapper arg0, long arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapper.access$000, org.apache.logging.log4j.core.LogEvent.setEndOfBatch, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapper.access$100, org.apache.logging.log4j.core.async.AsyncLoggerConfig.asyncCallAppenders, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapper.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyIntermediateProgress(long arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.lmax.disruptor.Sequence.set
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler.counter, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler.sequenceCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onEvent(java.lang.Object arg0, long arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler.onEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler(org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapperHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
