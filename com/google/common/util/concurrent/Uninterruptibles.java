package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Uninterruptibles.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Uninterruptibles {

    // ========== МЕТОДЫ ==========

    public static void awaitUninterruptibly(java.util.concurrent.CountDownLatch arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.CountDownLatch.await, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean awaitUninterruptibly(java.util.concurrent.CountDownLatch arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.System.nanoTime, java.util.concurrent.CountDownLatch.await, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void joinUninterruptibly(java.lang.Thread arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Thread.join, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object getUninterruptibly(java.util.concurrent.Future arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.concurrent.Future.get, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getUninterruptibly(java.util.concurrent.Future arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.System.nanoTime, java.util.concurrent.Future.get, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void joinUninterruptibly(java.lang.Thread arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.concurrent.TimeUnit.toNanos, java.lang.System.nanoTime, java.util.concurrent.TimeUnit.timedJoin, java.lang.Thread.currentThread
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object takeUninterruptibly(java.util.concurrent.BlockingQueue arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.concurrent.BlockingQueue.take, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void putUninterruptibly(java.util.concurrent.BlockingQueue arg0, java.lang.Object arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.BlockingQueue.put, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void sleepUninterruptibly(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.System.nanoTime, java.util.concurrent.TimeUnit.sleep, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean tryAcquireUninterruptibly(java.util.concurrent.Semaphore arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Uninterruptibles.tryAcquireUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean tryAcquireUninterruptibly(java.util.concurrent.Semaphore arg0, int arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.System.nanoTime, java.util.concurrent.Semaphore.tryAcquire, java.lang.Thread.currentThread, java.lang.Thread.interrupt
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private Uninterruptibles() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
