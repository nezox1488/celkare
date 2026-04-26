package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/BaseMpscLinkedAtomicArrayQueueConsumerFields.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseMpscLinkedAtomicArrayQueueConsumerFields extends io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueuePad2 {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater C_INDEX_UPDATER;
    protected long consumerMask;
    protected java.util.concurrent.atomic.AtomicReferenceArray consumerBuffer;
    protected volatile long consumerIndex;

    // ========== МЕТОДЫ ==========

    BaseMpscLinkedAtomicArrayQueueConsumerFields() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueuePad2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long lvConsumerIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueueConsumerFields.consumerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final void soConsumerIndex(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongFieldUpdater.lazySet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueueConsumerFields.C_INDEX_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
