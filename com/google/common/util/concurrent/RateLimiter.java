package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/RateLimiter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class RateLimiter {

    // ========== ПОЛЯ ==========
    private final com.google.common.util.concurrent.RateLimiter$SleepingStopwatch stopwatch;
    private volatile java.lang.Object mutexDoNotUseDirectly;

    // ========== МЕТОДЫ ==========

    public static com.google.common.util.concurrent.RateLimiter create(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch.createFromSystemTimer, com.google.common.util.concurrent.RateLimiter.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.RateLimiter create(com.google.common.util.concurrent.RateLimiter$SleepingStopwatch arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter$SmoothBursty.<init>, com.google.common.util.concurrent.RateLimiter.setRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.RateLimiter create(double arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 19
        // Строковые константы: "warmupPeriod must not be negat..."
        // Числовые константы: 3.0
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.util.concurrent.RateLimiter$SleepingStopwatch.createFromSystemTimer, com.google.common.util.concurrent.RateLimiter.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.RateLimiter create(com.google.common.util.concurrent.RateLimiter$SleepingStopwatch arg0, double arg1, long arg2, java.util.concurrent.TimeUnit arg3, double arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.<init>, com.google.common.util.concurrent.RateLimiter.setRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object mutex() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter.mutexDoNotUseDirectly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    RateLimiter(com.google.common.util.concurrent.RateLimiter$SleepingStopwatch arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter.stopwatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setRate(double arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "rate must be positive"
        // Вызовы методов: java.lang.Double.isNaN, com.google.common.base.Preconditions.checkArgument, com.google.common.util.concurrent.RateLimiter.mutex, com.google.common.util.concurrent.RateLimiter$SleepingStopwatch.readMicros, com.google.common.util.concurrent.RateLimiter.doSetRate
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter.stopwatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void doSetRate(double arg0, long arg1);

    public final double getRate() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.mutex, com.google.common.util.concurrent.RateLimiter.doGetRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    abstract double doGetRate();

    public double acquire() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.acquire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double acquire(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.reserve, com.google.common.util.concurrent.RateLimiter$SleepingStopwatch.sleepMicrosUninterruptibly, java.util.concurrent.TimeUnit.toMicros
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter.stopwatch, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    final long reserve(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.checkPermits, com.google.common.util.concurrent.RateLimiter.mutex, com.google.common.util.concurrent.RateLimiter$SleepingStopwatch.readMicros, com.google.common.util.concurrent.RateLimiter.reserveAndGetWaitLength
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter.stopwatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean tryAcquire(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.tryAcquire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryAcquire(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.tryAcquire
        // Доступ к полям: java.util.concurrent.TimeUnit.MICROSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryAcquire() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.tryAcquire
        // Доступ к полям: java.util.concurrent.TimeUnit.MICROSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryAcquire(int arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.concurrent.TimeUnit.toMicros, java.lang.Math.max, com.google.common.util.concurrent.RateLimiter.checkPermits, com.google.common.util.concurrent.RateLimiter.mutex, com.google.common.util.concurrent.RateLimiter$SleepingStopwatch.readMicros и другие...
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter.stopwatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean canAcquire(long arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.queryEarliestAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final long reserveAndGetWaitLength(int arg0, long arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.reserveEarliestAvailable, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    abstract long queryEarliestAvailable(long arg0);

    abstract long reserveEarliestAvailable(int arg0, long arg1);

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "RateLimiter[stableRate=%3.1fqp..."
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.getRate, java.lang.Double.valueOf, java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkPermits(int arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Requested permits (%s) must be..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
