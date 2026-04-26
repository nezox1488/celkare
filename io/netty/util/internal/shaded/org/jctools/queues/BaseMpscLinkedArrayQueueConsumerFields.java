package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/BaseMpscLinkedArrayQueueConsumerFields.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseMpscLinkedArrayQueueConsumerFields extends io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueuePad2 {

    // ========== ПОЛЯ ==========
    private static final long C_INDEX_OFFSET;
    protected long consumerMask;
    protected java.lang.Object[] consumerBuffer;
    protected long consumerIndex;

    // ========== МЕТОДЫ ==========

    BaseMpscLinkedArrayQueueConsumerFields() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueuePad2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long lvConsumerIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getLongVolatile
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueConsumerFields.C_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final void soConsumerIndex(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putOrderedLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueConsumerFields.C_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
