package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/BaseMpscLinkedAtomicArrayQueueColdProducerFields.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseMpscLinkedAtomicArrayQueueColdProducerFields extends io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueuePad3 {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater P_LIMIT_UPDATER;
    protected volatile long producerLimit;
    protected long producerMask;
    protected java.util.concurrent.atomic.AtomicReferenceArray producerBuffer;

    // ========== МЕТОДЫ ==========

    BaseMpscLinkedAtomicArrayQueueColdProducerFields() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueuePad3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final long lvProducerLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueueColdProducerFields.producerLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final boolean casProducerLimit(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongFieldUpdater.compareAndSet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueueColdProducerFields.P_LIMIT_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void soProducerLimit(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongFieldUpdater.lazySet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueueColdProducerFields.P_LIMIT_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
