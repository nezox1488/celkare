package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolSubpageMetric.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface PoolSubpageMetric {

    // ========== МЕТОДЫ ==========

    public abstract int maxNumElements();

    public abstract int numAvailable();

    public abstract int elementSize();

    public abstract int pageSize();

}
