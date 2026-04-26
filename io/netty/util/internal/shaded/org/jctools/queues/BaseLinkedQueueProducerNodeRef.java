package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/BaseLinkedQueueProducerNodeRef.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseLinkedQueueProducerNodeRef extends io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueuePad0 {

    // ========== ПОЛЯ ==========
    protected static final long P_NODE_OFFSET;
    protected io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode producerNode;

    // ========== МЕТОДЫ ==========

    BaseLinkedQueueProducerNodeRef() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueuePad0.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void spProducerNode(io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueueProducerNodeRef.producerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode lvProducerNode() {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.getObjectVolatile
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueueProducerNodeRef.P_NODE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final boolean casProducerNode(io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode arg0, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: sun.misc.Unsafe.compareAndSwapObject
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueueProducerNodeRef.P_NODE_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode lpProducerNode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.BaseLinkedQueueProducerNodeRef.producerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
