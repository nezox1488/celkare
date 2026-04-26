package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/RateLimiter$SleepingStopwatch$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class RateLimiter$SleepingStopwatch$1 extends com.google.common.util.concurrent.RateLimiter$SleepingStopwatch {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Stopwatch stopwatch;

    // ========== МЕТОДЫ ==========

    RateLimiter$SleepingStopwatch$1() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch.<init>, com.google.common.base.Stopwatch.createStarted
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch$1.stopwatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long readMicros() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Stopwatch.elapsed
        // Доступ к полям: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch$1.stopwatch, java.util.concurrent.TimeUnit.MICROSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void sleepMicrosUninterruptibly(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.Uninterruptibles.sleepUninterruptibly
        // Доступ к полям: java.util.concurrent.TimeUnit.MICROSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
