package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask extends io.netty.util.concurrent.PromiseTask implements java.util.concurrent.RunnableScheduledFuture, io.netty.util.concurrent.ScheduledFuture {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.RunnableScheduledFuture future;

    // ========== МЕТОДЫ ==========

    UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask(io.netty.util.concurrent.EventExecutor arg0, java.lang.Runnable arg1, java.util.concurrent.RunnableScheduledFuture arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.<init>
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask(io.netty.util.concurrent.EventExecutor arg0, java.util.concurrent.Callable arg1, java.util.concurrent.RunnableScheduledFuture arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.PromiseTask.<init>
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 29
        // Строковые константы: "Failure during execution of ta..."
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.isPeriodic, io.netty.util.concurrent.PromiseTask.run, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.isDone, java.util.concurrent.Callable.call, io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.tryFailureInternal
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPeriodic() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.RunnableScheduledFuture.isPeriodic
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getDelay(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.RunnableScheduledFuture.getDelay
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int compareTo(java.util.concurrent.Delayed arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.RunnableScheduledFuture.compareTo
        // Доступ к полям: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
