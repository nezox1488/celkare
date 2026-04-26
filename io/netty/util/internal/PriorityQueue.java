package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/PriorityQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface PriorityQueue implements java.util.Queue {

    // ========== МЕТОДЫ ==========

    public abstract boolean removeTyped(java.lang.Object arg0);

    public abstract boolean containsTyped(java.lang.Object arg0);

    public abstract void priorityChanged(java.lang.Object arg0);

    public abstract void clearIgnoringIndexes();

}
