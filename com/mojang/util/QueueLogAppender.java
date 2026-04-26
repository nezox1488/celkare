package com.mojang.util;

// Декомпилировано с демаппингом из: com/mojang/util/QueueLogAppender.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class QueueLogAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private static final int MAX_CAPACITY = 250;
    private static final java.util.Map QUEUES;
    private static final java.util.concurrent.locks.ReadWriteLock QUEUE_LOCK;
    private final java.util.concurrent.BlockingQueue queue;

    // ========== МЕТОДЫ ==========

    public QueueLogAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.Layout arg2, boolean arg3, java.util.concurrent.BlockingQueue arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>
        // Доступ к полям: com.mojang.util.QueueLogAppender.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.util.QueueLogAppender createAppender(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.Layout arg2, org.apache.logging.log4j.core.Filter arg3, java.lang.String arg4) {
        // Байткод инструкций: 64
        // Строковые константы: "No name provided for QueueLogA..."
        // Вызовы методов: java.lang.Boolean.parseBoolean, org.apache.logging.log4j.Logger.error, java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, java.util.Map.get и другие...
        // Доступ к полям: com.mojang.util.QueueLogAppender.LOGGER, com.mojang.util.QueueLogAppender.QUEUE_LOCK, com.mojang.util.QueueLogAppender.QUEUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getNextLogEvent(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, java.util.Map.get, java.util.concurrent.locks.Lock.unlock, java.util.concurrent.BlockingQueue.take
        // Доступ к полям: com.mojang.util.QueueLogAppender.QUEUE_LOCK, com.mojang.util.QueueLogAppender.QUEUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.BlockingQueue.size, java.util.concurrent.BlockingQueue.clear, com.mojang.util.QueueLogAppender.getLayout, org.apache.logging.log4j.core.Layout.toSerializable, java.lang.Object.toString
        // Доступ к полям: com.mojang.util.QueueLogAppender.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
