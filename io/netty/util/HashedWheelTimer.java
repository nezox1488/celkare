package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/HashedWheelTimer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HashedWheelTimer implements io.netty.util.Timer {

    // ========== ПОЛЯ ==========
    static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.concurrent.atomic.AtomicInteger INSTANCE_COUNTER;
    private static final java.util.concurrent.atomic.AtomicBoolean WARNED_TOO_MANY_INSTANCES;
    private static final int INSTANCE_COUNT_LIMIT = 64;
    private static final io.netty.util.ResourceLeakDetector leakDetector;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater WORKER_STATE_UPDATER;
    private final io.netty.util.ResourceLeakTracker leak;
    private final io.netty.util.HashedWheelTimer$Worker worker;
    private final java.lang.Thread workerThread;
    public static final int WORKER_STATE_INIT = 0;
    public static final int WORKER_STATE_STARTED = 1;
    public static final int WORKER_STATE_SHUTDOWN = 2;
    private volatile int workerState;
    private final long tickDuration;
    private final io.netty.util.HashedWheelTimer$HashedWheelBucket[] wheel;
    private final int mask;
    private final java.util.concurrent.CountDownLatch startTimeInitialized;
    private final java.util.Queue timeouts;
    private final java.util.Queue cancelledTimeouts;
    private final java.util.concurrent.atomic.AtomicLong pendingTimeouts;
    private final long maxPendingTimeouts;
    private volatile long startTime;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public HashedWheelTimer() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.Executors.defaultThreadFactory, io.netty.util.HashedWheelTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashedWheelTimer(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.Executors.defaultThreadFactory, io.netty.util.HashedWheelTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashedWheelTimer(long arg0, java.util.concurrent.TimeUnit arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.Executors.defaultThreadFactory, io.netty.util.HashedWheelTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashedWheelTimer(java.util.concurrent.ThreadFactory arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 100
        // Вызовы методов: io.netty.util.HashedWheelTimer.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashedWheelTimer(java.util.concurrent.ThreadFactory arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.HashedWheelTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashedWheelTimer(java.util.concurrent.ThreadFactory arg0, long arg1, java.util.concurrent.TimeUnit arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.HashedWheelTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashedWheelTimer(java.util.concurrent.ThreadFactory arg0, long arg1, java.util.concurrent.TimeUnit arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Числовые константы: -1
        // Вызовы методов: io.netty.util.HashedWheelTimer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HashedWheelTimer(java.util.concurrent.ThreadFactory arg0, long arg1, java.util.concurrent.TimeUnit arg2, int arg3, boolean arg4, long arg5) {
        // Байткод инструкций: 162
        // Строковые константы: "threadFactory", "unit", "tickDuration must be greater t..." и еще 2
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.HashedWheelTimer$Worker.<init>, java.util.concurrent.CountDownLatch.<init>, io.netty.util.internal.PlatformDependent.newMpscQueue, java.util.concurrent.atomic.AtomicLong.<init> и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer.worker, io.netty.util.HashedWheelTimer.startTimeInitialized, io.netty.util.HashedWheelTimer.timeouts, io.netty.util.HashedWheelTimer.cancelledTimeouts, io.netty.util.HashedWheelTimer.pendingTimeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.finalize, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndSet, java.util.concurrent.atomic.AtomicInteger.decrementAndGet
        // Доступ к полям: io.netty.util.HashedWheelTimer.WORKER_STATE_UPDATER, io.netty.util.HashedWheelTimer.INSTANCE_COUNTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.util.HashedWheelTimer$HashedWheelBucket[] createWheel(int arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "ticksPerWheel must be greater ...", "ticksPerWheel may not be great..."
        // Числовые константы: 1073741824
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.util.HashedWheelTimer.normalizeTicksPerWheel и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int normalizeTicksPerWheel(int arg0) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void start() {
        // Байткод инструкций: 46
        // Строковые константы: "cannot be started once stopped", "Invalid WorkerState"
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.get, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet, java.lang.Thread.start, java.lang.IllegalStateException.<init>, java.lang.Error.<init>
        // Доступ к полям: io.netty.util.HashedWheelTimer.WORKER_STATE_UPDATER, io.netty.util.HashedWheelTimer.workerThread, io.netty.util.HashedWheelTimer.startTime, io.netty.util.HashedWheelTimer.startTimeInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set stop() {
        // Байткод инструкций: 134
        // Строковые константы: ".stop() cannot be called from "
        // Числовые константы: 100
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer.workerThread, io.netty.util.HashedWheelTimer.WORKER_STATE_UPDATER, io.netty.util.HashedWheelTimer.INSTANCE_COUNTER, io.netty.util.HashedWheelTimer.leak, io.netty.util.HashedWheelTimer.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.Timeout newTimeout(io.netty.util.TimerTask arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 90
        // Строковые константы: "task", "unit", "Number of pending timeouts (" и еще 2
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.concurrent.atomic.AtomicLong.incrementAndGet, java.util.concurrent.atomic.AtomicLong.decrementAndGet, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer.pendingTimeouts, io.netty.util.HashedWheelTimer.maxPendingTimeouts, io.netty.util.HashedWheelTimer.startTime, io.netty.util.HashedWheelTimer.timeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long pendingTimeouts() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: io.netty.util.HashedWheelTimer.pendingTimeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void reportTooManyInstances() {
        // Байткод инструкций: 20
        // Строковые константы: "You are creating too many ", " instances. ", " is a shared resource that mus..."
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.util.HashedWheelTimer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long access$202(io.netty.util.HashedWheelTimer arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.HashedWheelTimer.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$200(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.concurrent.CountDownLatch access$300(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.startTimeInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$400(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.util.HashedWheelTimer$HashedWheelBucket[] access$500(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.wheel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.atomic.AtomicIntegerFieldUpdater access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.HashedWheelTimer.WORKER_STATE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Queue access$700(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.timeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$900(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.tickDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.Queue access$1000(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.cancelledTimeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.atomic.AtomicLong access$1100(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer.pendingTimeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
