package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/JCToolsBlockingQueueFactory$MpscBlockingQueue.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class JCToolsBlockingQueueFactory$MpscBlockingQueue extends org.jctools.queues.MpscArrayQueue implements java.util.concurrent.BlockingQueue {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy waitStrategy;

    // ========== МЕТОДЫ ==========

    JCToolsBlockingQueueFactory$MpscBlockingQueue(int arg0, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.jctools.queues.MpscArrayQueue.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.waitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int drainTo(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.capacity, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.drainTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drainTo(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue$1.<init>, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean offer(java.lang.Object arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.System.nanoTime, java.util.concurrent.TimeUnit.toNanos, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.offer, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy.access$000, java.lang.Thread.interrupted
        // Доступ к полям: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.waitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object poll(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.System.nanoTime, java.util.concurrent.TimeUnit.toNanos, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.poll, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy.access$000, java.lang.Thread.interrupted
        // Доступ к полям: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.waitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.Object arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.offer, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy.access$000, java.lang.Thread.interrupted, java.lang.InterruptedException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.waitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.capacity, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.offerIfBelowThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int remainingCapacity() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.capacity, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object take() throws java.lang.InterruptedException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.relaxedPoll, org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$WaitStrategy.access$000, java.lang.Thread.interrupted, java.lang.InterruptedException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.JCToolsBlockingQueueFactory$MpscBlockingQueue.waitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
