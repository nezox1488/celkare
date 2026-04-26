package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/BaseLinkedQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseLinkedQueue extends io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueuePad2 {

    // ========== МЕТОДЫ ==========

    BaseLinkedQueue() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueuePad2.<init>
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

    protected final io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode newNode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode newNode(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int size() {
        // Байткод инструкций: 33
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.lvConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.lvProducerNode, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.lvNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.lvConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.lvProducerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object getSingleConsumerNodeValue(io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode arg0, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.getAndNullValue, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.soNext, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.spConsumerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPoll() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.lpConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.getSingleConsumerNodeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPeek() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.lpConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.lpValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean relaxedOffer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 2147479551
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, int arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.getSingleConsumerNodeValue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer.accept
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.consumerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.lvNext, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy.idle, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.getSingleConsumerNodeValue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer.accept
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.consumerNode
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
