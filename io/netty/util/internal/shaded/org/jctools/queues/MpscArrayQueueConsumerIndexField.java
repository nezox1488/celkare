package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/MpscArrayQueueConsumerIndexField.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class MpscArrayQueueConsumerIndexField extends io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueL2Pad {

    // ========== ПОЛЯ ==========
    private static final long C_INDEX_OFFSET;
    protected long consumerIndex;

    // ========== МЕТОДЫ ==========

    public MpscArrayQueueConsumerIndexField(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueL2Pad.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final long lpConsumerIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueConsumerIndexField.consumerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long lvConsumerIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: sun.misc.Unsafe.getLongVolatile
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueConsumerIndexField.C_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void soConsumerIndex(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putOrderedLong
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueConsumerIndexField.C_INDEX_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
