package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscAtomicArrayQueueProducerIndexField.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class MpscAtomicArrayQueueProducerIndexField extends io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueL1Pad {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater P_INDEX_UPDATER;
    private volatile long producerIndex;

    // ========== МЕТОДЫ ==========

    public MpscAtomicArrayQueueProducerIndexField(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueL1Pad.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long lvProducerIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueProducerIndexField.producerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final boolean casProducerIndex(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongFieldUpdater.compareAndSet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueProducerIndexField.P_INDEX_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
