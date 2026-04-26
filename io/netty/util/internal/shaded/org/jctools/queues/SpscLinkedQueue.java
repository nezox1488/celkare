package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/SpscLinkedQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpscLinkedQueue extends io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue {

    // ========== МЕТОДЫ ==========

    public SpscLinkedQueue() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.<init>, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.newNode, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.spProducerNode, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.spConsumerNode, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.soNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.newNode, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.lpProducerNode, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.soNext, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.spProducerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.relaxedPoll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.relaxedPeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0) {
        // Байткод инструкций: 19
        // Числовые константы: 4096, 2147479551
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier.get, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.newNode, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.soNext, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.lpProducerNode, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.spProducerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition.keepRunning, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier.get, io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.newNode, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.soNext
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.SpscLinkedQueue.producerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int capacity() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.drain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean relaxedOffer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.relaxedOffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object relaxedPeek() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.relaxedPeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object relaxedPoll() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.relaxedPoll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueue.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
