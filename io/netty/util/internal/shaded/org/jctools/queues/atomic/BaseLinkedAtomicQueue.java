package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/BaseLinkedAtomicQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseLinkedAtomicQueue extends io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueuePad2 {

    // ========== МЕТОДЫ ==========

    BaseLinkedAtomicQueue() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueuePad2.<init>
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

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode newNode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode newNode(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int size() {
        // Байткод инструкций: 33
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.lvConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.lvProducerNode, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.lvNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.lvConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.lvProducerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object getSingleConsumerNodeValue(io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode arg0, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.getAndNullValue, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.soNext, io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.spConsumerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPoll() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.lpConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.getSingleConsumerNodeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPeek() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.lpConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.lpValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean relaxedOffer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 2147479551
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, int arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.getSingleConsumerNodeValue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer.accept
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.consumerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle, io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.getSingleConsumerNodeValue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer.accept
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueue.consumerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
