package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscChunkedAtomicArrayQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MpscChunkedAtomicArrayQueue extends io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueueColdProducerFields {

    // ========== ПОЛЯ ==========
    long field17;
    long field18;
    long field19;
    long field20;
    long field21;
    long field22;
    long field23;
    long field199;
    long p10;
    long p11;
    long p12;
    long p13;
    long p14;
    long p15;
    long p16;
    long p17;

    // ========== МЕТОДЫ ==========

    public MpscChunkedAtomicArrayQueue(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.util.Pow2.roundToPowerOfTwo, java.lang.Math.min, java.lang.Math.max, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueueColdProducerFields.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MpscChunkedAtomicArrayQueue(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueueColdProducerFields.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long availableInQueue(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueue.maxQueueCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int capacity() {
        // Байткод инструкций: 6
        // Числовые константы: 2
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueue.maxQueueCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getNextBufferSize(java.util.concurrent.atomic.AtomicReferenceArray arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedAtomicArrayQueueUtil.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long getCurrentBufferCapacity(long arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
