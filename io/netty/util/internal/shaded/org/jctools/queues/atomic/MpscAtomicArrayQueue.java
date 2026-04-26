package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/MpscAtomicArrayQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MpscAtomicArrayQueue extends io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueL3Pad {

    // ========== МЕТОДЫ ==========

    public MpscAtomicArrayQueue(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueL3Pad.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offerIfBelowThreshold(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.soProducerLimit и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.soProducerLimit и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int failFastOffer(java.lang.Object arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.soProducerLimit и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvElement, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.spElement
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvElement, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerIndex
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean relaxedOffer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object relaxedPoll() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvElement, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.spElement, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.soConsumerIndex
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPeek() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvElement
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.capacity, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.capacity, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.fill
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo.RECOMENDED_OFFER_BATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, int arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvElement, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.spElement, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.soConsumerIndex и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, int arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.soProducerLimit, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.lvElement, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.buffer, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.fill, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo.RECOMENDED_OFFER_BATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int weakOffer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueue.failFastOffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueL3Pad.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueL3Pad.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscAtomicArrayQueueL3Pad.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
