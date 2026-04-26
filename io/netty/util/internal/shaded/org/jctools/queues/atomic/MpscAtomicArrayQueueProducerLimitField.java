package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscAtomicArrayQueueProducerLimitField.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class MpscAtomicArrayQueueProducerLimitField extends io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueMidPad {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater P_LIMIT_UPDATER;
    private volatile long producerLimit;

    // ========== МЕТОДЫ ==========

    public MpscAtomicArrayQueueProducerLimitField(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueMidPad.<init>
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueProducerLimitField.producerLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final long lvProducerLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueProducerLimitField.producerLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void soProducerLimit(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongFieldUpdater.lazySet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueProducerLimitField.P_LIMIT_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
