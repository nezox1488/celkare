package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/SmoothRateLimiter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class SmoothRateLimiter extends com.google.common.util.concurrent.RateLimiter {

    // ========== ПОЛЯ ==========
    double storedPermits;
    double maxPermits;
    double stableIntervalMicros;
    private long nextFreeTicketMicros;

    // ========== МЕТОДЫ ==========

    private SmoothRateLimiter(com.google.common.util.concurrent.RateLimiter$SleepingStopwatch arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter.<init>
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter.nextFreeTicketMicros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void doSetRate(double arg0, long arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter.resync, java.util.concurrent.TimeUnit.toMicros, com.google.common.util.concurrent.SmoothRateLimiter.doSetRate
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS, com.google.common.util.concurrent.SmoothRateLimiter.stableIntervalMicros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void doSetRate(double arg0, double arg1);

    final double doGetRate() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.TimeUnit.toMicros
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS, com.google.common.util.concurrent.SmoothRateLimiter.stableIntervalMicros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    final long queryEarliestAvailable(long arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter.nextFreeTicketMicros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final long reserveEarliestAvailable(int arg0, long arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter.resync, java.lang.Math.min, com.google.common.util.concurrent.SmoothRateLimiter.storedPermitsToWaitTime, com.google.common.math.LongMath.saturatedAdd
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter.nextFreeTicketMicros, com.google.common.util.concurrent.SmoothRateLimiter.storedPermits, com.google.common.util.concurrent.SmoothRateLimiter.stableIntervalMicros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    abstract long storedPermitsToWaitTime(double arg0, double arg1);

    abstract double coolDownIntervalMicros();

    void resync(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter.coolDownIntervalMicros, java.lang.Math.min
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter.nextFreeTicketMicros, com.google.common.util.concurrent.SmoothRateLimiter.maxPermits, com.google.common.util.concurrent.SmoothRateLimiter.storedPermits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SmoothRateLimiter(com.google.common.util.concurrent.RateLimiter$SleepingStopwatch arg0, com.google.common.util.concurrent.SmoothRateLimiter$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
