package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/LinkedQueueNode.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class LinkedQueueNode {

    // ========== ПОЛЯ ==========
    private static final long NEXT_OFFSET;
    private java.lang.Object value;
    private volatile io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode next;

    // ========== МЕТОДЫ ==========

    LinkedQueueNode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LinkedQueueNode(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.spValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAndNullValue() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.lpValue, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.spValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lpValue() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void spValue(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void soNext(io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: sun.misc.Unsafe.putOrderedObject
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess.UNSAFE, io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.NEXT_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode lvNext() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.shaded.org.jctools.queues.LinkedQueueNode.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
