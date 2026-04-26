package io.netty.util.internal.shaded.org.jctools.queues.atomic;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/atomic/BaseLinkedAtomicQueueConsumerNodeRef.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class BaseLinkedAtomicQueueConsumerNodeRef extends io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueuePad1 {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater C_NODE_UPDATER;
    protected volatile io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode consumerNode;

    // ========== МЕТОДЫ ==========

    BaseLinkedAtomicQueueConsumerNodeRef() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueuePad1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void spConsumerNode(io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.lazySet
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueConsumerNodeRef.C_NODE_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode lvConsumerNode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueConsumerNodeRef.consumerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.util.internal.shaded.org.jctools.queues.atomic.LinkedQueueAtomicNode lpConsumerNode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseLinkedAtomicQueueConsumerNodeRef.consumerNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
