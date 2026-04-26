package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/DefaultPromise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultPromise extends io.netty.util.concurrent.AbstractFuture implements io.netty.util.concurrent.Promise {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.util.internal.logging.InternalLogger rejectedExecutionLogger;
    private static final int MAX_LISTENER_STACK_DEPTH;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater RESULT_UPDATER;
    private static final java.lang.Object SUCCESS;
    private static final java.lang.Object UNCANCELLABLE;
    private static final io.netty.util.concurrent.DefaultPromise$CauseHolder CANCELLATION_CAUSE_HOLDER;
    private volatile java.lang.Object result;
    private final io.netty.util.concurrent.EventExecutor executor;
    private java.lang.Object listeners;
    private short waiters;
    private boolean notifyingListeners;

    // ========== МЕТОДЫ ==========

    public DefaultPromise(io.netty.util.concurrent.EventExecutor arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "executor"
        // Вызовы методов: io.netty.util.concurrent.AbstractFuture.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DefaultPromise() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.AbstractFuture.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Promise setSuccess(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "complete already: "
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setSuccess0, io.netty.util.concurrent.DefaultPromise.notifyListeners, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trySuccess(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setSuccess0, io.netty.util.concurrent.DefaultPromise.notifyListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Promise setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "complete already: "
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setFailure0, io.netty.util.concurrent.DefaultPromise.notifyListeners, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean tryFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setFailure0, io.netty.util.concurrent.DefaultPromise.notifyListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setUncancellable() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet, io.netty.util.concurrent.DefaultPromise.isDone0, io.netty.util.concurrent.DefaultPromise.isCancelled0
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.RESULT_UPDATER, io.netty.util.concurrent.DefaultPromise.UNCANCELLABLE, io.netty.util.concurrent.DefaultPromise.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSuccess() {
        // Байткод инструкций: 17
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.result, io.netty.util.concurrent.DefaultPromise.UNCANCELLABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCancellable() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Throwable cause() {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.result, io.netty.util.concurrent.DefaultPromise$CauseHolder.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "listener"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.DefaultPromise.addListener0, io.netty.util.concurrent.DefaultPromise.isDone, io.netty.util.concurrent.DefaultPromise.notifyListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "listeners"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.DefaultPromise.addListener0, io.netty.util.concurrent.DefaultPromise.isDone, io.netty.util.concurrent.DefaultPromise.notifyListeners и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "listener"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.DefaultPromise.removeListener0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "listeners"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.DefaultPromise.removeListener0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise await() throws java.lang.InterruptedException {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.isDone, java.lang.Thread.interrupted, io.netty.util.concurrent.DefaultPromise.toString, java.lang.InterruptedException.<init>, io.netty.util.concurrent.DefaultPromise.checkDeadLock и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise awaitUninterruptibly() {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.isDone, io.netty.util.concurrent.DefaultPromise.checkDeadLock, io.netty.util.concurrent.DefaultPromise.incWaiters, java.lang.Object.wait, io.netty.util.concurrent.DefaultPromise.decWaiters и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean await(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.DefaultPromise.await0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean await(long arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.DefaultPromise.await0
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitUninterruptibly(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.DefaultPromise.await0, java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitUninterruptibly(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, io.netty.util.concurrent.DefaultPromise.await0, java.lang.InternalError.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getNow() {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.result, io.netty.util.concurrent.DefaultPromise.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet, io.netty.util.concurrent.DefaultPromise.checkNotifyWaiters, io.netty.util.concurrent.DefaultPromise.notifyListeners
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.RESULT_UPDATER, io.netty.util.concurrent.DefaultPromise.CANCELLATION_CAUSE_HOLDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.isCancelled0
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDone() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.isDone0
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Promise sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.await, io.netty.util.concurrent.DefaultPromise.rethrowIfFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise syncUninterruptibly() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.awaitUninterruptibly, io.netty.util.concurrent.DefaultPromise.rethrowIfFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.toStringBuilder, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.StringBuilder toStringBuilder() {
        // Байткод инструкций: 69
        // Строковые константы: "(success)", "(uncancellable)", "(failure: " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.Object.hashCode, java.lang.Integer.toHexString и другие...
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.result, io.netty.util.concurrent.DefaultPromise.SUCCESS, io.netty.util.concurrent.DefaultPromise.UNCANCELLABLE, io.netty.util.concurrent.DefaultPromise$CauseHolder.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.util.concurrent.EventExecutor executor() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void checkDeadLock() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.util.concurrent.DefaultPromise.toString, io.netty.util.concurrent.BlockingOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void notifyListener(io.netty.util.concurrent.EventExecutor arg0, io.netty.util.concurrent.Future arg1, io.netty.util.concurrent.GenericFutureListener arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "eventExecutor", "future", "listener"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.DefaultPromise.notifyListenerWithStackOverFlowProtection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyListeners() {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.futureListenerStackDepth, io.netty.util.internal.InternalThreadLocalMap.setFutureListenerStackDepth
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.MAX_LISTENER_STACK_DEPTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyListenerWithStackOverFlowProtection(io.netty.util.concurrent.EventExecutor arg0, io.netty.util.concurrent.Future arg1, io.netty.util.concurrent.GenericFutureListener arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.futureListenerStackDepth, io.netty.util.internal.InternalThreadLocalMap.setFutureListenerStackDepth, io.netty.util.concurrent.DefaultPromise.notifyListener0
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.MAX_LISTENER_STACK_DEPTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyListenersNow() {
        // Байткод инструкций: 87
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.notifyListeners0, io.netty.util.concurrent.DefaultPromise.notifyListener0 и другие...
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.notifyingListeners, io.netty.util.concurrent.DefaultPromise.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyListeners0(io.netty.util.concurrent.DefaultFutureListeners arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.concurrent.DefaultFutureListeners.listeners, io.netty.util.concurrent.DefaultFutureListeners.size, io.netty.util.concurrent.DefaultPromise.notifyListener0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyListener0(io.netty.util.concurrent.Future arg0, io.netty.util.concurrent.GenericFutureListener arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "An exception was thrown by ", ".operationComplete()"
        // Вызовы методов: io.netty.util.concurrent.GenericFutureListener.operationComplete, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addListener0(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.concurrent.DefaultFutureListeners.add, io.netty.util.concurrent.DefaultFutureListeners.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeListener0(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.concurrent.DefaultFutureListeners.remove
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean setSuccess0(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setValue0
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean setFailure0(java.lang.Throwable arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "cause"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.DefaultPromise$CauseHolder.<init>, io.netty.util.concurrent.DefaultPromise.setValue0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean setValue0(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet, io.netty.util.concurrent.DefaultPromise.checkNotifyWaiters
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.RESULT_UPDATER, io.netty.util.concurrent.DefaultPromise.UNCANCELLABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private synchronized void checkNotifyWaiters() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.notifyAll
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.waiters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void incWaiters() {
        // Байткод инструкций: 25
        // Строковые константы: "too many waiters: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.waiters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decWaiters() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.waiters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rethrowIfFailed() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.cause, io.netty.util.internal.PlatformDependent.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean await0(long arg0, boolean arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 149
        // Числовые константы: 1000000, 1000000
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.isDone, java.lang.Thread.interrupted, io.netty.util.concurrent.DefaultPromise.toString, java.lang.InterruptedException.<init>, io.netty.util.concurrent.DefaultPromise.checkDeadLock и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void notifyProgressiveListeners(long arg0, long arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.progressiveListeners, io.netty.util.concurrent.DefaultPromise.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.util.concurrent.DefaultPromise.notifyProgressiveListeners0, io.netty.util.concurrent.DefaultPromise.notifyProgressiveListener0 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized java.lang.Object progressiveListeners() {
        // Байткод инструкций: 93
        // Вызовы методов: io.netty.util.concurrent.DefaultFutureListeners.progressiveSize, io.netty.util.concurrent.DefaultFutureListeners.listeners и другие...
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void notifyProgressiveListeners0(io.netty.util.concurrent.ProgressiveFuture arg0, io.netty.util.concurrent.GenericProgressiveFutureListener[] arg1, long arg2, long arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.notifyProgressiveListener0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyProgressiveListener0(io.netty.util.concurrent.ProgressiveFuture arg0, io.netty.util.concurrent.GenericProgressiveFutureListener arg1, long arg2, long arg3) {
        // Байткод инструкций: 27
        // Строковые константы: "An exception was thrown by ", ".operationProgressed()"
        // Вызовы методов: io.netty.util.concurrent.GenericProgressiveFutureListener.operationProgressed, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isCancelled0(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise$CauseHolder.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isDone0(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.UNCANCELLABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void safeExecute(io.netty.util.concurrent.EventExecutor arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Failed to submit a listener no..."
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.execute, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.util.concurrent.DefaultPromise.rejectedExecutionLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future awaitUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.awaitUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future await() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.await
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future syncUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.syncUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.removeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.addListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.util.concurrent.DefaultPromise arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.notifyListenersNow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.util.concurrent.Future arg0, io.netty.util.concurrent.GenericFutureListener arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.notifyListener0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.util.concurrent.ProgressiveFuture arg0, io.netty.util.concurrent.GenericProgressiveFutureListener[] arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.notifyProgressiveListeners0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.util.concurrent.ProgressiveFuture arg0, io.netty.util.concurrent.GenericProgressiveFutureListener arg1, long arg2, long arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.notifyProgressiveListener0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
