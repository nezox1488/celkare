package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/BaseMpscLinkedArrayQueueColdProducerFields.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseMpscLinkedArrayQueueColdProducerFields extends io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueuePad3 {

    // ========== ПОЛЯ ==========
    private static final long P_LIMIT_OFFSET;
    private volatile long producerLimit;
    protected long producerMask;
    protected java.lang.Object[] producerBuffer;

    // ========== МЕТОДЫ ==========

    BaseMpscLinkedArrayQueueColdProducerFields() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueuePad3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final long lvProducerLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueColdProducerFields.producerLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final boolean casProducerLimit(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueColdProducerFields.P_LIMIT_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void soProducerLimit(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putOrderedLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueColdProducerFields.P_LIMIT_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
