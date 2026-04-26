package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/SingleThreadEventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SingleThreadEventExecutor extends io.netty.util.concurrent.AbstractScheduledEventExecutor implements io.netty.util.concurrent.OrderedEventExecutor {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_MAX_PENDING_EXECUTOR_TASKS;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int ST_NOT_STARTED = 1;
    private static final int ST_STARTED = 2;
    private static final int ST_SHUTTING_DOWN = 3;
    private static final int ST_SHUTDOWN = 4;
    private static final int ST_TERMINATED = 5;
    private static final java.lang.Runnable WAKEUP_TASK;
    private static final java.lang.Runnable NOOP_TASK;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater STATE_UPDATER;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater PROPERTIES_UPDATER;
    private final java.util.Queue taskQueue;
    private volatile java.lang.Thread thread;
    private volatile io.netty.util.concurrent.ThreadProperties threadProperties;
    private final java.util.concurrent.Executor executor;
    private volatile boolean interrupted;
    private final java.util.concurrent.Semaphore threadLock;
    private final java.util.Set shutdownHooks;
    private final boolean addTaskWakesUp;
    private final int maxPendingTasks;
    private final io.netty.util.concurrent.RejectedExecutionHandler rejectedExecutionHandler;
    private long lastExecutionTime;
    private volatile int state;
    private volatile long gracefulShutdownQuietPeriod;
    private volatile long gracefulShutdownTimeout;
    private long gracefulShutdownStartTime;
    private final io.netty.util.concurrent.Promise terminationFuture;
    private static final long SCHEDULE_PURGE_INTERVAL;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected SingleThreadEventExecutor(io.netty.util.concurrent.EventExecutorGroup arg0, java.util.concurrent.ThreadFactory arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.ThreadPerTaskExecutor.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SingleThreadEventExecutor(io.netty.util.concurrent.EventExecutorGroup arg0, java.util.concurrent.ThreadFactory arg1, boolean arg2, int arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.concurrent.ThreadPerTaskExecutor.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SingleThreadEventExecutor(io.netty.util.concurrent.EventExecutorGroup arg0, java.util.concurrent.Executor arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandlers.reject, io.netty.util.concurrent.SingleThreadEventExecutor.<init>
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.DEFAULT_MAX_PENDING_EXECUTOR_TASKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SingleThreadEventExecutor(io.netty.util.concurrent.EventExecutorGroup arg0, java.util.concurrent.Executor arg1, boolean arg2, int arg3, io.netty.util.concurrent.RejectedExecutionHandler arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "executor", "rejectedHandler"
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.<init>, java.util.concurrent.Semaphore.<init>, java.util.LinkedHashSet.<init>, io.netty.util.concurrent.DefaultPromise.<init>, java.lang.Math.max
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.threadLock, io.netty.util.concurrent.SingleThreadEventExecutor.shutdownHooks, io.netty.util.concurrent.SingleThreadEventExecutor.state, io.netty.util.concurrent.GlobalEventExecutor.INSTANCE, io.netty.util.concurrent.SingleThreadEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Queue newTaskQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.newTaskQueue
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.maxPendingTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Queue newTaskQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.LinkedBlockingQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void interruptThread() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.interrupt
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.thread, io.netty.util.concurrent.SingleThreadEventExecutor.interrupted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Runnable pollTask() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.$assertionsDisabled, io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.Runnable pollTaskFrom(java.util.Queue arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Queue.poll
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.WAKEUP_TASK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Runnable takeTask() {
        // Байткод инструкций: 88
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.lang.UnsupportedOperationException.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.peekScheduledTask, java.util.concurrent.BlockingQueue.take и другие...
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.$assertionsDisabled, io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue, io.netty.util.concurrent.SingleThreadEventExecutor.WAKEUP_TASK, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean fetchFromScheduledTaskQueue() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.concurrent.AbstractScheduledEventExecutor.nanoTime, io.netty.util.concurrent.SingleThreadEventExecutor.pollScheduledTask, java.util.Queue.offer, io.netty.util.concurrent.SingleThreadEventExecutor.scheduledTaskQueue, io.netty.util.internal.PriorityQueue.add
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Runnable peekTask() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.util.Queue.peek
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.$assertionsDisabled, io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean hasTasks() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.util.Queue.isEmpty
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.$assertionsDisabled, io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int pendingTasks() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Queue.size
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void addTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "task"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.offerTask, io.netty.util.concurrent.SingleThreadEventExecutor.reject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean offerTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.isShutdown, io.netty.util.concurrent.SingleThreadEventExecutor.reject, java.util.Queue.offer
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean removeTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "task"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Queue.remove
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean runAllTasks() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.fetchFromScheduledTaskQueue, io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasksFrom, io.netty.util.concurrent.ScheduledFutureTask.nanoTime
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.$assertionsDisabled, io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue, io.netty.util.concurrent.SingleThreadEventExecutor.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final boolean runAllTasksFrom(java.util.Queue arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom, io.netty.util.concurrent.SingleThreadEventExecutor.safeExecute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean runAllTasks(long arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 63
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.fetchFromScheduledTaskQueue, io.netty.util.concurrent.SingleThreadEventExecutor.pollTask, io.netty.util.concurrent.SingleThreadEventExecutor.afterRunningAllTasks, io.netty.util.concurrent.ScheduledFutureTask.nanoTime, io.netty.util.concurrent.SingleThreadEventExecutor.safeExecute и другие...
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void afterRunningAllTasks() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long delayNanos(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.peekScheduledTask, io.netty.util.concurrent.ScheduledFutureTask.delayNanos
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.SCHEDULE_PURGE_INTERVAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void updateLastExecutionTime() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.ScheduledFutureTask.nanoTime
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void run();

    protected void cleanup() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void wakeup(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Queue.offer
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state, io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue, io.netty.util.concurrent.SingleThreadEventExecutor.WAKEUP_TASK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean inEventLoop(java.lang.Thread arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addShutdownHook(java.lang.Runnable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.util.Set.add, io.netty.util.concurrent.SingleThreadEventExecutor$3.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.execute
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.shutdownHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeShutdownHook(java.lang.Runnable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.util.Set.remove, io.netty.util.concurrent.SingleThreadEventExecutor$4.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.execute
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.shutdownHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean runShutdownHooks() {
        // Байткод инструкций: 64
        // Строковые константы: "Shutdown hook raised an except..."
        // Вызовы методов: java.util.Set.isEmpty, java.util.ArrayList.<init>, java.util.Set.clear, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.shutdownHooks, io.netty.util.concurrent.SingleThreadEventExecutor.logger, io.netty.util.concurrent.SingleThreadEventExecutor.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 149
        // Строковые константы: "quietPeriod: ", " (expected >= 0)", "timeout: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.NullPointerException.<init> и другие...
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state, io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER, io.netty.util.concurrent.SingleThreadEventExecutor.gracefulShutdownQuietPeriod, io.netty.util.concurrent.SingleThreadEventExecutor.gracefulShutdownTimeout, io.netty.util.concurrent.SingleThreadEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future terminationFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.isShutdown, io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, io.netty.util.concurrent.SingleThreadEventExecutor.isShuttingDown, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.util.concurrent.SingleThreadEventExecutor.doStartThread и другие...
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state, io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER, io.netty.util.concurrent.SingleThreadEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShuttingDown() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTerminated() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean confirmShutdown() {
        // Байткод инструкций: 94
        // Строковые константы: "must be invoked from an event ..."
        // Числовые константы: 100
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.isShuttingDown, io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.IllegalStateException.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.cancelScheduledTasks, io.netty.util.concurrent.ScheduledFutureTask.nanoTime и другие...
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.gracefulShutdownStartTime, io.netty.util.concurrent.SingleThreadEventExecutor.gracefulShutdownQuietPeriod, io.netty.util.concurrent.SingleThreadEventExecutor.gracefulShutdownTimeout, io.netty.util.concurrent.SingleThreadEventExecutor.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean awaitTermination(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 30
        // Строковые константы: "unit", "cannot await termination of th..."
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.IllegalStateException.<init>, java.util.concurrent.Semaphore.tryAcquire, java.util.concurrent.Semaphore.release
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.threadLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void execute(java.lang.Runnable arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "task"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, io.netty.util.concurrent.SingleThreadEventExecutor.addTask, io.netty.util.concurrent.SingleThreadEventExecutor.startThread, io.netty.util.concurrent.SingleThreadEventExecutor.isShutdown
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.addTaskWakesUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object invokeAny(java.util.Collection arg0) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 7
        // Строковые константы: "invokeAny"
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.throwIfInEventLoop, io.netty.util.concurrent.AbstractScheduledEventExecutor.invokeAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object invokeAny(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 9
        // Строковые константы: "invokeAny"
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.throwIfInEventLoop, io.netty.util.concurrent.AbstractScheduledEventExecutor.invokeAny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List invokeAll(java.util.Collection arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Строковые константы: "invokeAll"
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.throwIfInEventLoop, io.netty.util.concurrent.AbstractScheduledEventExecutor.invokeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List invokeAll(java.util.Collection arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 9
        // Строковые константы: "invokeAll"
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.throwIfInEventLoop, io.netty.util.concurrent.AbstractScheduledEventExecutor.invokeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void throwIfInEventLoop(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Calling ", " from within the EventLoop is ..."
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.concurrent.RejectedExecutionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.util.concurrent.ThreadProperties threadProperties() {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.util.concurrent.SingleThreadEventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.concurrent.SingleThreadEventExecutor.submit, io.netty.util.concurrent.Future.syncUninterruptibly, io.netty.util.concurrent.SingleThreadEventExecutor$DefaultThreadProperties.<init> и другие...
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.threadProperties, io.netty.util.concurrent.SingleThreadEventExecutor.thread, io.netty.util.concurrent.SingleThreadEventExecutor.$assertionsDisabled, io.netty.util.concurrent.SingleThreadEventExecutor.NOOP_TASK, io.netty.util.concurrent.SingleThreadEventExecutor.PROPERTIES_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean wakesUpForTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static void reject() {
        // Байткод инструкций: 5
        // Строковые константы: "event executor terminated"
        // Вызовы методов: java.util.concurrent.RejectedExecutionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void reject(java.lang.Runnable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.RejectedExecutionHandler.rejected
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.rejectedExecutionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void startThread() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, io.netty.util.concurrent.SingleThreadEventExecutor.doStartThread, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.set, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state, io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doStartThread() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.util.concurrent.SingleThreadEventExecutor$5.<init>, java.util.concurrent.Executor.execute
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.$assertionsDisabled, io.netty.util.concurrent.SingleThreadEventExecutor.thread, io.netty.util.concurrent.SingleThreadEventExecutor.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Set access$000(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.shutdownHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Thread access$102(io.netty.util.concurrent.SingleThreadEventExecutor arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$200(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.interrupted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Thread access$100(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$400(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.concurrent.atomic.AtomicIntegerFieldUpdater access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.STATE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$600(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.gracefulShutdownStartTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.concurrent.Semaphore access$700(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.threadLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Queue access$800(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.taskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.Promise access$900(io.netty.util.concurrent.SingleThreadEventExecutor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.SingleThreadEventExecutor.terminationFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
