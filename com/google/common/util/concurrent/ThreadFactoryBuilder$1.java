package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ThreadFactoryBuilder$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ThreadFactoryBuilder$1 implements java.util.concurrent.ThreadFactory {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.ThreadFactory val$backingThreadFactory;
    final java.lang.String val$nameFormat;
    final java.util.concurrent.atomic.AtomicLong val$count;
    final java.lang.Boolean val$daemon;
    final java.lang.Integer val$priority;
    final java.lang.Thread$UncaughtExceptionHandler val$uncaughtExceptionHandler;

    // ========== МЕТОДЫ ==========

    ThreadFactoryBuilder$1(java.util.concurrent.ThreadFactory arg0, java.lang.String arg1, java.util.concurrent.atomic.AtomicLong arg2, java.lang.Boolean arg3, java.lang.Integer arg4, java.lang.Thread$UncaughtExceptionHandler arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$backingThreadFactory, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$nameFormat, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$count, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$daemon, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Thread newThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.concurrent.ThreadFactory.newThread, java.util.concurrent.atomic.AtomicLong.getAndIncrement, java.lang.Long.valueOf, com.google.common.util.concurrent.ThreadFactoryBuilder.access$000, java.lang.Thread.setName и другие...
        // Доступ к полям: com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$backingThreadFactory, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$nameFormat, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$count, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$daemon, com.google.common.util.concurrent.ThreadFactoryBuilder$1.val$priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
