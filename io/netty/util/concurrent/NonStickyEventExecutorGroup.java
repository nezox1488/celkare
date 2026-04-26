package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/NonStickyEventExecutorGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class NonStickyEventExecutorGroup implements io.netty.util.concurrent.EventExecutorGroup {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.EventExecutorGroup group;
    private final int maxTaskExecutePerRun;

    // ========== МЕТОДЫ ==========

    public NonStickyEventExecutorGroup(io.netty.util.concurrent.EventExecutorGroup arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NonStickyEventExecutorGroup(io.netty.util.concurrent.EventExecutorGroup arg0, int arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "maxTaskExecutePerRun"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.concurrent.NonStickyEventExecutorGroup.verify, io.netty.util.internal.ObjectUtil.checkPositive
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group, io.netty.util.concurrent.NonStickyEventExecutorGroup.maxTaskExecutePerRun
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.util.concurrent.EventExecutorGroup verify(io.netty.util.concurrent.EventExecutorGroup arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "group", "EventExecutorGroup ", " contains OrderedEventExecutor..."
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.EventExecutorGroup.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor newExecutor(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor.<init>
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.maxTaskExecutePerRun
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isShuttingDown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.isShuttingDown
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future shutdownGracefully() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.shutdownGracefully
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.shutdownGracefully
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.terminationFuture
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.shutdown
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List shutdownNow() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.shutdownNow
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.EventExecutor next() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.next, io.netty.util.concurrent.NonStickyEventExecutorGroup.newExecutor
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.iterator, io.netty.util.concurrent.NonStickyEventExecutorGroup$1.<init>
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.submit
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.submit
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.submit
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.schedule
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.schedule
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.scheduleAtFixedRate
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.scheduleWithFixedDelay
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.isShutdown
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.isTerminated
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.awaitTermination
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List invokeAll(java.util.Collection arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.invokeAll
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List invokeAll(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.invokeAll
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeAny(java.util.Collection arg0) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.invokeAny
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeAny(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.invokeAny
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.EventExecutorGroup.execute
        // Доступ к полям: io.netty.util.concurrent.NonStickyEventExecutorGroup.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.scheduleWithFixedDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future submit(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor access$000(io.netty.util.concurrent.NonStickyEventExecutorGroup arg0, io.netty.util.concurrent.EventExecutor arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.NonStickyEventExecutorGroup.newExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
