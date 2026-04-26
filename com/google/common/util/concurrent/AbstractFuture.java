package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractFuture implements com.google.common.util.concurrent.ListenableFuture {

    // ========== ПОЛЯ ==========
    private static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final java.util.logging.Logger log;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final com.google.common.util.concurrent.AbstractFuture$AtomicHelper ATOMIC_HELPER;
    private static final java.lang.Object NULL;
    private volatile java.lang.Object value;
    private volatile com.google.common.util.concurrent.AbstractFuture$Listener listeners;
    private volatile com.google.common.util.concurrent.AbstractFuture$Waiter waiters;

    // ========== МЕТОДЫ ==========

    private void removeWaiter(com.google.common.util.concurrent.AbstractFuture$Waiter arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casWaiters
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$Waiter.thread, com.google.common.util.concurrent.AbstractFuture.waiters, com.google.common.util.concurrent.AbstractFuture$Waiter.TOMBSTONE, com.google.common.util.concurrent.AbstractFuture$Waiter.next, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractFuture() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 183
        // Числовые константы: 1000, 1000
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.Thread.interrupted, java.lang.InterruptedException.<init>, com.google.common.util.concurrent.AbstractFuture.getDoneValue, java.lang.System.nanoTime и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture.waiters, com.google.common.util.concurrent.AbstractFuture$Waiter.TOMBSTONE, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.Thread.interrupted, java.lang.InterruptedException.<init>, com.google.common.util.concurrent.AbstractFuture.getDoneValue, com.google.common.util.concurrent.AbstractFuture$Waiter.<init>, com.google.common.util.concurrent.AbstractFuture$Waiter.setNext и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture.waiters, com.google.common.util.concurrent.AbstractFuture$Waiter.TOMBSTONE, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object getDoneValue(java.lang.Object arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 31
        // Строковые константы: "Task was cancelled."
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.cancellationExceptionWithCause, java.util.concurrent.ExecutionException.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$Cancellation.cause, com.google.common.util.concurrent.AbstractFuture$Failure.exception, com.google.common.util.concurrent.AbstractFuture.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDone() {
        // Байткод инструкций: 20
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 6
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 101
        // Строковые константы: "Future.cancel() was called."
        // Вызовы методов: java.util.concurrent.CancellationException.<init>, com.google.common.util.concurrent.AbstractFuture$Cancellation.<init>, com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casValue, com.google.common.util.concurrent.AbstractFuture.interruptTask, com.google.common.util.concurrent.AbstractFuture.complete и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture.GENERATE_CANCELLATION_CAUSES, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER, com.google.common.util.concurrent.AbstractFuture$SetFuture.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void interruptTask() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean wasInterrupted() {
        // Байткод инструкций: 16
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture$Cancellation.wasInterrupted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Runnable was null.", "Executor was null."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AbstractFuture$Listener.<init>, com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casListeners, com.google.common.util.concurrent.AbstractFuture.executeListener
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.listeners, com.google.common.util.concurrent.AbstractFuture$Listener.TOMBSTONE, com.google.common.util.concurrent.AbstractFuture$Listener.next, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean set(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casValue, com.google.common.util.concurrent.AbstractFuture.complete
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.NULL, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean setException(java.lang.Throwable arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.AbstractFuture$Failure.<init>, com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casValue, com.google.common.util.concurrent.AbstractFuture.complete
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean setFuture(com.google.common.util.concurrent.ListenableFuture arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.ListenableFuture.isDone, com.google.common.util.concurrent.AbstractFuture.getFutureValue, com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casValue, com.google.common.util.concurrent.AbstractFuture.complete и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER, com.google.common.util.concurrent.AbstractFuture$Failure.FALLBACK_INSTANCE, com.google.common.util.concurrent.AbstractFuture$Cancellation.wasInterrupted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object getFutureValue(com.google.common.util.concurrent.ListenableFuture arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.google.common.util.concurrent.Futures.getDone, java.util.concurrent.ExecutionException.getCause, com.google.common.util.concurrent.AbstractFuture$Failure.<init>, com.google.common.util.concurrent.AbstractFuture$Cancellation.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void complete(com.google.common.util.concurrent.AbstractFuture arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.releaseWaiters, com.google.common.util.concurrent.AbstractFuture.afterDone, com.google.common.util.concurrent.AbstractFuture.clearListeners, com.google.common.util.concurrent.AbstractFuture.getFutureValue, com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casValue и другие...
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture$Listener.next, com.google.common.util.concurrent.AbstractFuture$Listener.task, com.google.common.util.concurrent.AbstractFuture$SetFuture.owner, com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture$SetFuture.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void afterDone() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.lang.Throwable trustedGetException() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value, com.google.common.util.concurrent.AbstractFuture$Failure.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void maybePropagateCancellation(java.util.concurrent.Future arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.isCancelled, com.google.common.util.concurrent.AbstractFuture.wasInterrupted, java.util.concurrent.Future.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseWaiters() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casWaiters, com.google.common.util.concurrent.AbstractFuture$Waiter.unpark
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.waiters, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER, com.google.common.util.concurrent.AbstractFuture$Waiter.TOMBSTONE, com.google.common.util.concurrent.AbstractFuture$Waiter.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.util.concurrent.AbstractFuture$Listener clearListeners(com.google.common.util.concurrent.AbstractFuture$Listener arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture$AtomicHelper.casListeners
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.listeners, com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER, com.google.common.util.concurrent.AbstractFuture$Listener.TOMBSTONE, com.google.common.util.concurrent.AbstractFuture$Listener.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void executeListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "RuntimeException while executi...", " with executor "
        // Вызовы методов: java.util.concurrent.Executor.execute, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.log, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.concurrent.CancellationException cancellationExceptionWithCause(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.CancellationException.<init>, java.util.concurrent.CancellationException.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.AbstractFuture$AtomicHelper access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$300(com.google.common.util.concurrent.AbstractFuture arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$400(com.google.common.util.concurrent.ListenableFuture arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.getFutureValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$500(com.google.common.util.concurrent.AbstractFuture arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractFuture.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.util.concurrent.AbstractFuture$Waiter access$700(com.google.common.util.concurrent.AbstractFuture arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.waiters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.AbstractFuture$Waiter access$702(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Waiter arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.waiters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.AbstractFuture$Listener access$800(com.google.common.util.concurrent.AbstractFuture arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.AbstractFuture$Listener access$802(com.google.common.util.concurrent.AbstractFuture arg0, com.google.common.util.concurrent.AbstractFuture$Listener arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$302(com.google.common.util.concurrent.AbstractFuture arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.AbstractFuture.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
