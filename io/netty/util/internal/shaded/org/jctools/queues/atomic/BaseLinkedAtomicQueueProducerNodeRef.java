package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/BaseLinkedAtomicQueueProducerNodeRef.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseLinkedAtomicQueueProducerNodeRef extends io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueuePad0 {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater P_NODE_UPDATER;
    protected volatile io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode producerNode;

    // ========== МЕТОДЫ ==========

    BaseLinkedAtomicQueueProducerNodeRef() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueuePad0.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void spProducerNode(io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.lazySet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueProducerNodeRef.P_NODE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode lvProducerNode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueProducerNodeRef.producerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final boolean casProducerNode(io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode arg0, io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueProducerNodeRef.P_NODE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode lpProducerNode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueProducerNodeRef.producerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode xchgProducerNode(io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.getAndSet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueProducerNodeRef.P_NODE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
