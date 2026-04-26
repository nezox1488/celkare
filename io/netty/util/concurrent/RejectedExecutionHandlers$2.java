package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/RejectedExecutionHandlers$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class RejectedExecutionHandlers$2 implements io.netty.util.concurrent.RejectedExecutionHandler {

    // ========== ПОЛЯ ==========
    final int val$retries;
    final long val$backOffNanos;

    // ========== МЕТОДЫ ==========

    RejectedExecutionHandlers$2(int arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.concurrent.RejectedExecutionHandlers$2.val$retries, io.netty.util.concurrent.RejectedExecutionHandlers$2.val$backOffNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rejected(java.lang.Runnable arg0, io.netty.util.concurrent.SingleThreadEventExecutor arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, io.netty.util.concurrent.SingleThreadEventExecutor.wakeup, java.util.concurrent.locks.LockSupport.parkNanos, io.netty.util.concurrent.SingleThreadEventExecutor.offerTask, java.util.concurrent.RejectedExecutionException.<init>
        // Доступ к полям: io.netty.util.concurrent.RejectedExecutionHandlers$2.val$retries, io.netty.util.concurrent.RejectedExecutionHandlers$2.val$backOffNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
