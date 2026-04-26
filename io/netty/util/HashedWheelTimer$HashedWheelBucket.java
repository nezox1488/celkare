package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/HashedWheelTimer$HashedWheelBucket.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HashedWheelTimer$HashedWheelBucket {

    // ========== ПОЛЯ ==========
    private io.netty.util.HashedWheelTimer$HashedWheelTimeout head;
    private io.netty.util.HashedWheelTimer$HashedWheelTimeout tail;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private HashedWheelTimer$HashedWheelBucket() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addTimeout(io.netty.util.HashedWheelTimer$HashedWheelTimeout arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelBucket.$assertionsDisabled, io.netty.util.HashedWheelTimer$HashedWheelTimeout.bucket, io.netty.util.HashedWheelTimer$HashedWheelBucket.head, io.netty.util.HashedWheelTimer$HashedWheelBucket.tail, io.netty.util.HashedWheelTimer$HashedWheelTimeout.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void expireTimeouts(long arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "timeout.deadline (%d) > deadli..."
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelBucket.remove, io.netty.util.HashedWheelTimer$HashedWheelTimeout.access$800, io.netty.util.HashedWheelTimer$HashedWheelTimeout.expire, java.lang.Long.valueOf, java.lang.String.format и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelBucket.head, io.netty.util.HashedWheelTimer$HashedWheelTimeout.next, io.netty.util.HashedWheelTimer$HashedWheelTimeout.remainingRounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.HashedWheelTimer$HashedWheelTimeout remove(io.netty.util.HashedWheelTimer$HashedWheelTimeout arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelTimeout.access$1200, io.netty.util.HashedWheelTimer.access$1100, java.util.concurrent.atomic.AtomicLong.decrementAndGet и другие...
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelTimeout.next, io.netty.util.HashedWheelTimer$HashedWheelTimeout.prev, io.netty.util.HashedWheelTimer$HashedWheelBucket.head, io.netty.util.HashedWheelTimer$HashedWheelBucket.tail, io.netty.util.HashedWheelTimer$HashedWheelTimeout.bucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clearTimeouts(java.util.Set arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelBucket.pollTimeout, io.netty.util.HashedWheelTimer$HashedWheelTimeout.isExpired, io.netty.util.HashedWheelTimer$HashedWheelTimeout.isCancelled, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.util.HashedWheelTimer$HashedWheelTimeout pollTimeout() {
        // Байткод инструкций: 39
        // Доступ к полям: io.netty.util.HashedWheelTimer$HashedWheelBucket.head, io.netty.util.HashedWheelTimer$HashedWheelTimeout.next, io.netty.util.HashedWheelTimer$HashedWheelBucket.tail, io.netty.util.HashedWheelTimer$HashedWheelTimeout.prev, io.netty.util.HashedWheelTimer$HashedWheelTimeout.bucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    HashedWheelTimer$HashedWheelBucket(io.netty.util.HashedWheelTimer$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.HashedWheelTimer$HashedWheelBucket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
