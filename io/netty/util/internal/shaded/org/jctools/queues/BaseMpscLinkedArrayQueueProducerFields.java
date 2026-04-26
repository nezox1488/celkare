package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/BaseMpscLinkedArrayQueueProducerFields.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseMpscLinkedArrayQueueProducerFields extends io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueuePad1 {

    // ========== ПОЛЯ ==========
    private static final long P_INDEX_OFFSET;
    protected long producerIndex;

    // ========== МЕТОДЫ ==========

    BaseMpscLinkedArrayQueueProducerFields() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueuePad1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long lvProducerIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getLongVolatile
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueProducerFields.P_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final void soProducerIndex(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putOrderedLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueProducerFields.P_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean casProducerIndex(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueProducerFields.P_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
