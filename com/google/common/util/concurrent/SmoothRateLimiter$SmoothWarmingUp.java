package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/SmoothRateLimiter$SmoothWarmingUp.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SmoothRateLimiter$SmoothWarmingUp extends com.google.common.util.concurrent.SmoothRateLimiter {

    // ========== ПОЛЯ ==========
    private final long warmupPeriodMicros;
    private double slope;
    private double thresholdPermits;
    private double coldFactor;

    // ========== МЕТОДЫ ==========

    SmoothRateLimiter$SmoothWarmingUp(com.google.common.util.concurrent.RateLimiter$SleepingStopwatch arg0, long arg1, java.util.concurrent.TimeUnit arg2, double arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.SmoothRateLimiter.<init>, java.util.concurrent.TimeUnit.toMicros
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.warmupPeriodMicros, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.coldFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void doSetRate(double arg0, double arg1) {
        // Байткод инструкций: 71
        // Числовые константы: 0.5, 2.0, Infinity
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.maxPermits, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.coldFactor, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.warmupPeriodMicros, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.thresholdPermits, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.slope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long storedPermitsToWaitTime(double arg0, double arg1) {
        // Байткод инструкций: 48
        // Числовые константы: 2.0
        // Вызовы методов: java.lang.Math.min, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.permitsToTime
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.thresholdPermits, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.stableIntervalMicros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private double permitsToTime(double arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.stableIntervalMicros, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.slope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double coolDownIntervalMicros() {
        // Байткод инструкций: 7
        // Доступ к полям: com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.warmupPeriodMicros, com.google.common.util.concurrent.SmoothRateLimiter$SmoothWarmingUp.maxPermits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
