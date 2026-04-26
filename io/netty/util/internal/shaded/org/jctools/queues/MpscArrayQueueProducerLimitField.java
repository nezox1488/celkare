package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/MpscArrayQueueProducerLimitField.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class MpscArrayQueueProducerLimitField extends io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueMidPad {

    // ========== ПОЛЯ ==========
    private static final long P_LIMIT_OFFSET;
    private volatile long producerLimit;

    // ========== МЕТОДЫ ==========

    public MpscArrayQueueProducerLimitField(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueMidPad.<init>
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueProducerLimitField.producerLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final long lvProducerLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueProducerLimitField.producerLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final void soProducerLimit(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putOrderedLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueProducerLimitField.P_LIMIT_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
