package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/MpscArrayQueueProducerIndexField.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class MpscArrayQueueProducerIndexField extends io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueL1Pad {

    // ========== ПОЛЯ ==========
    private static final long P_INDEX_OFFSET;
    private volatile long producerIndex;

    // ========== МЕТОДЫ ==========

    public MpscArrayQueueProducerIndexField(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueL1Pad.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long lvProducerIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueProducerIndexField.producerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final boolean casProducerIndex(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueProducerIndexField.P_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
