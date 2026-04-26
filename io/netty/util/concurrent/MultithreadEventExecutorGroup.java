package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/MultithreadEventExecutorGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class MultithreadEventExecutorGroup extends io.netty.util.concurrent.AbstractEventExecutorGroup {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.EventExecutor[] children;
    private final java.util.Set readonlyChildren;
    private final java.util.concurrent.atomic.AtomicInteger terminatedChildren;
    private final io.netty.util.concurrent.Promise terminationFuture;
    private final io.netty.util.concurrent.EventExecutorChooserFactory$EventExecutorChooser chooser;

    // ========== МЕТОДЫ ==========

    protected MultithreadEventExecutorGroup(int arg0, java.util.concurrent.ThreadFactory arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.concurrent.ThreadPerTaskExecutor.<init>, io.netty.util.concurrent.MultithreadEventExecutorGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MultithreadEventExecutorGroup(int arg0, java.util.concurrent.Executor arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.MultithreadEventExecutorGroup.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultEventExecutorChooserFactory.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MultithreadEventExecutorGroup(int arg0, java.util.concurrent.Executor arg1, io.netty.util.concurrent.EventExecutorChooserFactory arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 230
        // Строковые константы: "nThreads: %d (expected: > 0)", "failed to create a child event..."
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.util.concurrent.AbstractEventExecutorGroup.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, io.netty.util.concurrent.DefaultPromise.<init>, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.terminatedChildren, io.netty.util.concurrent.GlobalEventExecutor.INSTANCE, io.netty.util.concurrent.MultithreadEventExecutorGroup.terminationFuture, io.netty.util.concurrent.MultithreadEventExecutorGroup.children, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.ThreadFactory newDefaultThreadFactory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorChooserFactory$EventExecutorChooser.next
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.chooser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.iterator
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.readonlyChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int executorCount() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract io.netty.util.concurrent.EventExecutor newChild(java.util.concurrent.Executor arg0, java.lang.Object[] arg1) throws java.lang.Exception;

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.shutdownGracefully, io.netty.util.concurrent.MultithreadEventExecutorGroup.terminationFuture
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.shutdown
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShuttingDown() {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.isShuttingDown
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.isShutdown
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.isTerminated
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.System.nanoTime, java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.EventExecutor.awaitTermination, io.netty.util.concurrent.MultithreadEventExecutorGroup.isTerminated
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.concurrent.atomic.AtomicInteger access$000(io.netty.util.concurrent.MultithreadEventExecutorGroup arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.terminatedChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.EventExecutor[] access$100(io.netty.util.concurrent.MultithreadEventExecutorGroup arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.Promise access$200(io.netty.util.concurrent.MultithreadEventExecutorGroup arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.MultithreadEventExecutorGroup.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
