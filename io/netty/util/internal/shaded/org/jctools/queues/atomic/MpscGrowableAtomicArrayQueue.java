package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscGrowableAtomicArrayQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MpscGrowableAtomicArrayQueue extends io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueue {

    // ========== МЕТОДЫ ==========

    public MpscGrowableAtomicArrayQueue(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.util.Pow2.roundToPowerOfTwo, java.lang.Math.max, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MpscGrowableAtomicArrayQueue(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getNextBufferSize(java.util.concurrent.atomic.AtomicReferenceArray arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "buffer.length"
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedAtomicArrayQueueUtil.length, io.netty.util.internal.shaded.org.jctools.util.RangeUtil.checkLessThanOrEqual
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscGrowableAtomicArrayQueue.maxQueueCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long getCurrentBufferCapacity(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscGrowableAtomicArrayQueue.maxQueueCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
