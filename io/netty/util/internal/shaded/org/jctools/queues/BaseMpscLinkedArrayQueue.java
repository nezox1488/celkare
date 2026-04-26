package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/BaseMpscLinkedArrayQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class BaseMpscLinkedArrayQueue extends io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueColdProducerFields implements io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue, io.netty.util.internal.shaded.org.jctools.queues.QueueProgressIndicators {

    // ========== ПОЛЯ ==========
    private static final java.lang.Object JUMP;
    private static final int CONTINUE_TO_P_INDEX_CAS = 0;
    private static final int RETRY = 1;
    private static final int QUEUE_FULL = 2;
    private static final int QUEUE_RESIZE = 3;

    // ========== МЕТОДЫ ==========

    public BaseMpscLinkedArrayQueue(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "initialCapacity"
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueueColdProducerFields.<init>, io.netty.util.internal.shaded.org.jctools.util.RangeUtil.checkGreaterThanOrEqual, io.netty.util.internal.shaded.org.jctools.util.Pow2.roundToPowerOfTwo, io.netty.util.internal.shaded.org.jctools.queues.CircularArrayOffsetCalculator.allocate, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.soProducerLimit
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int size() {
        // Байткод инструкций: 36
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerIndex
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

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 78
        // Числовые константы: 2
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.offerSlowPath, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.resize и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 61
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.modifiedCalcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.getNextBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.newBufferPoll и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.JUMP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.modifiedCalcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.getNextBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.newBufferPeek
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.JUMP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int offerSlowPath(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvConsumerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.getCurrentBufferCapacity, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.casProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.availableInQueue, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.casProducerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract long availableInQueue(long arg0, long arg1);

    private java.lang.Object[] getNextBuffer(java.lang.Object[] arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.nextArrayOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.soElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long nextArrayOffset(long arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 2, 9223372036854775807
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.modifiedCalcElementOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.lang.Object newBufferPoll(java.lang.Object[] arg0, long arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "new buffer must have at least ..."
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.newBufferAndOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, java.lang.IllegalStateException.<init>, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.soElement, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.soConsumerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object newBufferPeek(java.lang.Object[] arg0, long arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "new buffer must have at least ..."
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.newBufferAndOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long newBufferAndOffset(java.lang.Object[] arg0, long arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.length, io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.modifiedCalcElementOffset
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long currentProducerIndex() {
        // Байткод инструкций: 5
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long currentConsumerIndex() {
        // Байткод инструкций: 5
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvConsumerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public abstract int capacity();

    public boolean relaxedOffer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object relaxedPoll() {
        // Байткод инструкций: 47
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.modifiedCalcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.getNextBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.newBufferPoll, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.soElement
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.JUMP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPeek() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.modifiedCalcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lvElement, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.getNextBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.newBufferPeek
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerIndex, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.consumerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.JUMP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.capacity, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.fill
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo.RECOMENDED_OFFER_BATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, int arg1) {
        // Байткод инструкций: 104
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerLimit, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.lvProducerIndex, java.lang.Math.min, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.offerSlowPath, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier.get и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.fill, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo.RECOMENDED_OFFER_BATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.capacity, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.relaxedPoll, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.relaxedPoll, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resize(long arg0, java.lang.Object[] arg1, long arg2, java.lang.Object arg3) {
        // Байткод инструкций: 69
        // Строковые константы: "availableInQueue"
        // Числовые константы: 2
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.getNextBufferSize, io.netty.util.internal.shaded.org.jctools.queues.CircularArrayOffsetCalculator.allocate, io.netty.util.internal.shaded.org.jctools.queues.LinkedArrayQueueUtil.modifiedCalcElementOffset, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.soElement, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.nextArrayOffset и другие...
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerBuffer, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.producerMask, io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue.JUMP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int getNextBufferSize(java.lang.Object[] arg0);

    protected abstract long getCurrentBufferCapacity(long arg0);

}
