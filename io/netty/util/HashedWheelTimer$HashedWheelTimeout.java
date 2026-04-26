package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/HashedWheelTimer$HashedWheelTimeout.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HashedWheelTimer$HashedWheelTimeout implements io.netty.util.Timeout {

    // ========== ПОЛЯ ==========
    private static final int ST_INIT = 0;
    private static final int ST_CANCELLED = 1;
    private static final int ST_EXPIRED = 2;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater STATE_UPDATER;
    private final io.netty.util.HashedWheelTimer timer;
    private final io.netty.util.TimerTask task;
    private final long deadline;
    private volatile int state;
    long remainingRounds;
    io.netty.util.HashedWheelTimer$HashedWheelTimeout next;
    io.netty.util.HashedWheelTimer$HashedWheelTimeout prev;
    io.netty.util.HashedWheelTimer$HashedWheelBucket bucket;

    // ========== МЕТОДЫ ==========

    HashedWheelTimer$HashedWheelTimeout(io.netty.util.HashedWheelTimer arg0, io.netty.util.TimerTask arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.state, io.netty.util.HashedWheelTimer$HashedWheelTimeout.timer, io.netty.util.HashedWheelTimer$HashedWheelTimeout.task, io.netty.util.HashedWheelTimer$HashedWheelTimeout.deadline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.Timer timer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.TimerTask task() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean cancel() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelTimeout.compareAndSetState, io.netty.util.HashedWheelTimer.access$1000, java.util.Queue.add
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void remove() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelBucket.remove, io.netty.util.HashedWheelTimer.access$1100, java.util.concurrent.atomic.AtomicLong.decrementAndGet
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.bucket, io.netty.util.HashedWheelTimer$HashedWheelTimeout.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean compareAndSetState(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.compareAndSet
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.STATE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int state() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelTimeout.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isExpired() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelTimeout.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void expire() {
        // Байткод инструкций: 34
        // Строковые константы: "An exception was thrown by "
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelTimeout.compareAndSetState, io.netty.util.TimerTask.run, io.netty.util.internal.logging.InternalLogger.isWarnEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.task, io.netty.util.HashedWheelTimer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 71
        // Строковые константы: "deadline: ", " ns later", " ns ago" и еще 3
        // Вызовы методов: java.lang.System.nanoTime, io.netty.util.HashedWheelTimer.access$200, java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.deadline, io.netty.util.HashedWheelTimer$HashedWheelTimeout.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$800(io.netty.util.HashedWheelTimer$HashedWheelTimeout arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.deadline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static io.netty.util.HashedWheelTimer access$1200(io.netty.util.HashedWheelTimer$HashedWheelTimeout arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
