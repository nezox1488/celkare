package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/AtomicReferenceArrayQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class AtomicReferenceArrayQueue extends java.util.AbstractQueue implements io.netty.util.internal.shaded.org.jctools.queues.IndexedQueueSizeUtil$IndexedQueue, io.netty.util.internal.shaded.org.jctools.queues.QueueProgressIndicators, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue {

    // ========== ПОЛЯ ==========
    protected final java.util.concurrent.atomic.AtomicReferenceArray buffer;
    protected final int mask;

    // ========== МЕТОДЫ ==========

    public AtomicReferenceArrayQueue(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.AbstractQueue.<init>, io.netty.util.internal.shaded.org.jctools.util.Pow2.roundToPowerOfTwo, java.util.concurrent.atomic.AtomicReferenceArray.<init>
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.mask, io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int calcElementOffset(long arg0, int arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int calcElementOffset(long arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Object lvElement(java.util.concurrent.atomic.AtomicReferenceArray arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object lpElement(java.util.concurrent.atomic.AtomicReferenceArray arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.Object lpElement(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.get
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void spElement(java.util.concurrent.atomic.AtomicReferenceArray arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.lazySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void spElement(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.lazySet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void soElement(java.util.concurrent.atomic.AtomicReferenceArray arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.lazySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void soElement(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.lazySet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void svElement(java.util.concurrent.atomic.AtomicReferenceArray arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final java.lang.Object lvElement(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.lvElement
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int capacity() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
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

    public final long currentProducerIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.lvProducerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long currentConsumerIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicReferenceArrayQueue.lvConsumerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
