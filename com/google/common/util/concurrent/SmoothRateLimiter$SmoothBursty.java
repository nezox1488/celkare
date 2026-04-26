package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/SmoothRateLimiter$SmoothBursty.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SmoothRateLimiter$SmoothBursty extends com.google.common.util.concurrent.SmoothRateLimiter {

    // ========== ПОЛЯ ==========
    final double maxBurstSeconds;

    // ========== МЕТОДЫ ==========

    SmoothRateLimiter$SmoothBursty(com.google.common.util.concurrent.RateLimiter$SleepingStopwatch arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter.<init>
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothBursty.maxBurstSeconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doSetRate(double arg0, double arg1) {
        // Байткод инструкций: 38
        // Числовые константы: Infinity
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothBursty.maxPermits, com.google.common.util.concurrent.SmoothRateLimiter$SmoothBursty.maxBurstSeconds, com.google.common.util.concurrent.SmoothRateLimiter$SmoothBursty.storedPermits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long storedPermitsToWaitTime(double arg0, double arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    double coolDownIntervalMicros() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothBursty.stableIntervalMicros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
