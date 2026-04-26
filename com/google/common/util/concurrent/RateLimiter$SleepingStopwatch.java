package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/RateLimiter$SleepingStopwatch.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class RateLimiter$SleepingStopwatch {

    // ========== МЕТОДЫ ==========

    protected RateLimiter$SleepingStopwatch() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract long readMicros();

    protected abstract void sleepMicrosUninterruptibly(long arg0);

    public static final com.google.common.util.concurrent.RateLimiter$SleepingStopwatch createFromSystemTimer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
