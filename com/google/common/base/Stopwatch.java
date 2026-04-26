package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Stopwatch.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Stopwatch {

    // ========== ПОЛЯ ==========
    private final com.google.common.base.Ticker ticker;
    private boolean isRunning;
    private long elapsedNanos;
    private long startTick;

    // ========== МЕТОДЫ ==========

    public static com.google.common.base.Stopwatch createUnstarted() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Stopwatch.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Stopwatch createUnstarted(com.google.common.base.Ticker arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Stopwatch.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Stopwatch createStarted() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Stopwatch.<init>, com.google.common.base.Stopwatch.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Stopwatch createStarted(com.google.common.base.Ticker arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Stopwatch.<init>, com.google.common.base.Stopwatch.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Stopwatch() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Ticker.systemTicker
        // Доступ к полям: com.google.common.base.Stopwatch.ticker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Stopwatch(com.google.common.base.Ticker arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "ticker"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Stopwatch.ticker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRunning() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.base.Stopwatch.isRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.base.Stopwatch start() {
        // Байткод инструкций: 20
        // Строковые константы: "This stopwatch is already runn..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Ticker.read
        // Доступ к полям: com.google.common.base.Stopwatch.isRunning, com.google.common.base.Stopwatch.ticker, com.google.common.base.Stopwatch.startTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Stopwatch stop() {
        // Байткод инструкций: 22
        // Строковые константы: "This stopwatch is already stop..."
        // Вызовы методов: com.google.common.base.Ticker.read, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.base.Stopwatch.ticker, com.google.common.base.Stopwatch.isRunning, com.google.common.base.Stopwatch.elapsedNanos, com.google.common.base.Stopwatch.startTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Stopwatch reset() {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.base.Stopwatch.elapsedNanos, com.google.common.base.Stopwatch.isRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long elapsedNanos() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Ticker.read
        // Доступ к полям: com.google.common.base.Stopwatch.isRunning, com.google.common.base.Stopwatch.ticker, com.google.common.base.Stopwatch.startTick, com.google.common.base.Stopwatch.elapsedNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long elapsed(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Stopwatch.elapsedNanos, java.util.concurrent.TimeUnit.convert
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Строковые константы: " "
        // Вызовы методов: com.google.common.base.Stopwatch.elapsedNanos, com.google.common.base.Stopwatch.chooseUnit, java.util.concurrent.TimeUnit.convert, java.lang.StringBuilder.<init>, com.google.common.base.Platform.formatCompact4Digits
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.concurrent.TimeUnit chooseUnit(long arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.util.concurrent.TimeUnit.convert и другие...
        // Доступ к полям: java.util.concurrent.TimeUnit.DAYS, java.util.concurrent.TimeUnit.NANOSECONDS, java.util.concurrent.TimeUnit.HOURS, java.util.concurrent.TimeUnit.MINUTES, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String abbreviate(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "ns", "?s", "ms" и еще 4
        // Вызовы методов: java.util.concurrent.TimeUnit.ordinal, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.base.Stopwatch$1.$SwitchMap$java$util$concurrent$TimeUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
