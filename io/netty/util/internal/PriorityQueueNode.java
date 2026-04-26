package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/PriorityQueueNode.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface PriorityQueueNode {

    // ========== ПОЛЯ ==========
    public static final int INDEX_NOT_IN_QUEUE = -1;

    // ========== МЕТОДЫ ==========

    public abstract int priorityQueueIndex(io.netty.util.internal.DefaultPriorityQueue arg0);

    public abstract void priorityQueueIndex(io.netty.util.internal.DefaultPriorityQueue arg0, int arg1);

}
