package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/MpscArrayQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MpscArrayQueue extends io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueL3Pad {

    // ========== МЕТОДЫ ==========

    public MpscArrayQueue(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueueL3Pad.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offerIfBelowThreshold(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.soProducerLimit и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.soProducerLimit и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int failFastOffer(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.soProducerLimit и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.spElement
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerIndex
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean relaxedOffer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object relaxedPoll() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.spElement, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.soConsumerIndex
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPeek() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.capacity, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.capacity, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.fill
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo.RECOMENDED_OFFER_BATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, int arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.spElement, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.soConsumerIndex и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, int arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.soProducerLimit, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.lpConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.calcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.buffer, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.MpscArrayQueue.fill, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo.RECOMENDED_OFFER_BATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
