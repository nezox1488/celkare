package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/RingBufferLogEventHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RingBufferLogEventHandler implements com.lmax.disruptor.SequenceReportingEventHandler, com.lmax.disruptor.LifecycleAware {

    // ========== ПОЛЯ ==========
    private static final int NOTIFY_PROGRESS_THRESHOLD = 50;
    private com.lmax.disruptor.Sequence sequenceCallback;
    private int counter;
    private long threadId;

    // ========== МЕТОДЫ ==========

    public RingBufferLogEventHandler() {
        // Байткод инструкций: 6
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventHandler.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSequenceCallback(com.lmax.disruptor.Sequence arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventHandler.sequenceCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onEvent(org.apache.logging.log4j.core.async.RingBufferLogEvent arg0, long arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.execute, org.apache.logging.log4j.core.async.RingBufferLogEvent.clear, com.lmax.disruptor.Sequence.set
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventHandler.counter, org.apache.logging.log4j.core.async.RingBufferLogEventHandler.sequenceCallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getThreadId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventHandler.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void onStart() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getId
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEventHandler.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onShutdown() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onEvent(java.lang.Object arg0, long arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEventHandler.onEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
