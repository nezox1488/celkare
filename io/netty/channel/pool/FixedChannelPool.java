package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/FixedChannelPool.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FixedChannelPool extends io.netty.channel.pool.SimpleChannelPool {

    // ========== ПОЛЯ ==========
    private static final java.lang.IllegalStateException FULL_EXCEPTION;
    private static final java.util.concurrent.TimeoutException TIMEOUT_EXCEPTION;
    static final java.lang.IllegalStateException POOL_CLOSED_ON_RELEASE_EXCEPTION;
    static final java.lang.IllegalStateException POOL_CLOSED_ON_ACQUIRE_EXCEPTION;
    private final io.netty.util.concurrent.EventExecutor executor;
    private final long acquireTimeoutNanos;
    private final java.lang.Runnable timeoutTask;
    private final java.util.Queue pendingAcquireQueue;
    private final int maxConnections;
    private final int maxPendingAcquires;
    private int acquiredChannelCount;
    private int pendingAcquireCount;
    private boolean closed;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public FixedChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FixedChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Числовые константы: -1
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.<init>
        // Доступ к полям: io.netty.channel.pool.ChannelHealthChecker.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FixedChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, io.netty.channel.pool.ChannelHealthChecker arg2, io.netty.channel.pool.FixedChannelPool$AcquireTimeoutAction arg3, long arg4, int arg5, int arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FixedChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, io.netty.channel.pool.ChannelHealthChecker arg2, io.netty.channel.pool.FixedChannelPool$AcquireTimeoutAction arg3, long arg4, int arg5, int arg6, boolean arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FixedChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, io.netty.channel.pool.ChannelHealthChecker arg2, io.netty.channel.pool.FixedChannelPool$AcquireTimeoutAction arg3, long arg4, int arg5, int arg6, boolean arg7, boolean arg8) {
        // Байткод инструкций: 140
        // Строковые константы: "maxConnections: ", " (expected: >= 1)", "maxPendingAcquires: " и еще 4
        // Числовые константы: -1, -1, -1
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.<init>, java.util.ArrayDeque.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.pendingAcquireQueue, io.netty.channel.pool.FixedChannelPool.timeoutTask, io.netty.channel.pool.FixedChannelPool.acquireTimeoutNanos, java.util.concurrent.TimeUnit.MILLISECONDS, io.netty.channel.pool.FixedChannelPool$6.$SwitchMap$io$netty$channel$pool$FixedChannelPool$AcquireTimeoutAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future acquire(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.channel.pool.FixedChannelPool.acquire0, io.netty.channel.pool.FixedChannelPool$3.<init>, io.netty.util.concurrent.EventExecutor.execute, io.netty.util.concurrent.Promise.setFailure
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void acquire0(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 116
        // Вызовы методов: io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.concurrent.Promise.setFailure, io.netty.util.concurrent.EventExecutor.newPromise, io.netty.channel.pool.FixedChannelPool$AcquireListener.<init> и другие...
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.$assertionsDisabled, io.netty.channel.pool.FixedChannelPool.executor, io.netty.channel.pool.FixedChannelPool.closed, io.netty.channel.pool.FixedChannelPool.POOL_CLOSED_ON_ACQUIRE_EXCEPTION, io.netty.channel.pool.FixedChannelPool.acquiredChannelCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future release(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.concurrent.EventExecutor.newPromise, io.netty.channel.pool.FixedChannelPool$4.<init>, io.netty.util.concurrent.Promise.addListener, io.netty.channel.pool.SimpleChannelPool.release
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void decrementAndRunTaskQueue() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.pool.FixedChannelPool.runTaskQueue
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.acquiredChannelCount, io.netty.channel.pool.FixedChannelPool.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void runTaskQueue() {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Queue.poll, java.util.concurrent.ScheduledFuture.cancel, io.netty.channel.pool.FixedChannelPool$AcquireTask.acquired, io.netty.channel.pool.SimpleChannelPool.acquire, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.acquiredChannelCount, io.netty.channel.pool.FixedChannelPool.maxConnections, io.netty.channel.pool.FixedChannelPool.pendingAcquireQueue, io.netty.channel.pool.FixedChannelPool$AcquireTask.timeoutFuture, io.netty.channel.pool.FixedChannelPool.pendingAcquireCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool$5.<init>, io.netty.util.concurrent.EventExecutor.execute
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.concurrent.TimeoutException access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.TIMEOUT_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.Future access$201(io.netty.channel.pool.FixedChannelPool arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.acquire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(io.netty.channel.pool.FixedChannelPool arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.acquire0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.concurrent.EventExecutor access$400(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$500(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$600(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.decrementAndRunTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long access$700(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.acquireTimeoutNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.Queue access$800(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.pendingAcquireQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$906(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.pendingAcquireCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$1000(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.runTaskQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$1108(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.acquiredChannelCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$502(io.netty.channel.pool.FixedChannelPool arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$1102(io.netty.channel.pool.FixedChannelPool arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.acquiredChannelCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$902(io.netty.channel.pool.FixedChannelPool arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool.pendingAcquireCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$1201(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
