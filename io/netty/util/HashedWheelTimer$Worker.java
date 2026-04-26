package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/HashedWheelTimer$Worker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HashedWheelTimer$Worker implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final java.util.Set unprocessedTimeouts;
    private long tick;
    final io.netty.util.HashedWheelTimer this$0;

    // ========== МЕТОДЫ ==========

    private HashedWheelTimer$Worker(io.netty.util.HashedWheelTimer arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: io.netty.util.HashedWheelTimer$Worker.this$0, io.netty.util.HashedWheelTimer$Worker.unprocessedTimeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 112
        // Вызовы методов: java.lang.System.nanoTime, io.netty.util.HashedWheelTimer.access$202, io.netty.util.HashedWheelTimer.access$200, io.netty.util.HashedWheelTimer.access$300, java.util.concurrent.CountDownLatch.countDown и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer$Worker.this$0, io.netty.util.HashedWheelTimer$Worker.tick, io.netty.util.HashedWheelTimer$Worker.unprocessedTimeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void transferTimeoutsToBuckets() {
        // Байткод инструкций: 68
        // Числовые константы: 100000
        // Вызовы методов: io.netty.util.HashedWheelTimer.access$700, java.util.Queue.poll, io.netty.util.HashedWheelTimer$HashedWheelTimeout.state, io.netty.util.HashedWheelTimer$HashedWheelTimeout.access$800, io.netty.util.HashedWheelTimer.access$900 и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer$Worker.this$0, io.netty.util.HashedWheelTimer$Worker.tick, io.netty.util.HashedWheelTimer$HashedWheelTimeout.remainingRounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processCancelledTasks() {
        // Байткод инструкций: 28
        // Строковые константы: "An exception was thrown while ..."
        // Вызовы методов: io.netty.util.HashedWheelTimer.access$1000, java.util.Queue.poll, io.netty.util.HashedWheelTimer$HashedWheelTimeout.remove, io.netty.util.internal.logging.InternalLogger.isWarnEnabled, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.util.HashedWheelTimer$Worker.this$0, io.netty.util.HashedWheelTimer.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long waitForNextTick() {
        // Байткод инструкций: 63
        // Числовые константы: 999999, 1000000, -9223372036854775808, -9223372036854775807, 10 и еще 2
        // Вызовы методов: io.netty.util.HashedWheelTimer.access$900, java.lang.System.nanoTime, io.netty.util.HashedWheelTimer.access$200, io.netty.util.internal.PlatformDependent.isWindows, java.lang.Thread.sleep и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer$Worker.this$0, io.netty.util.HashedWheelTimer$Worker.tick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Set unprocessedTimeouts() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: io.netty.util.HashedWheelTimer$Worker.unprocessedTimeouts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    HashedWheelTimer$Worker(io.netty.util.HashedWheelTimer arg0, io.netty.util.HashedWheelTimer$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.HashedWheelTimer$Worker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
