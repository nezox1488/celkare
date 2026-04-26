package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/ConcurrentCircularArrayQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ConcurrentCircularArrayQueue extends io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueueL0Pad {

    // ========== ПОЛЯ ==========
    protected final long mask;
    protected final java.lang.Object[] buffer;

    // ========== МЕТОДЫ ==========

    public ConcurrentCircularArrayQueue(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueueL0Pad.<init>, io.netty.util.internal.shaded.org.jctools.util.Pow2.roundToPowerOfTwo, io.netty.util.internal.shaded.org.jctools.queues.CircularArrayOffsetCalculator.allocate
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static long calcElementOffset(long arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.CircularArrayOffsetCalculator.calcElementOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final long calcElementOffset(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.calcElementOffset
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int size() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.IndexedQueueSizeUtil.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.IndexedQueueSizeUtil.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long currentProducerIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.lvProducerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long currentConsumerIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.ConcurrentCircularArrayQueue.lvConsumerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
