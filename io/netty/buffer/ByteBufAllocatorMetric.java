package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufAllocatorMetric.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ByteBufAllocatorMetric {

    // ========== МЕТОДЫ ==========

    public abstract long usedHeapMemory();

    public abstract long usedDirectMemory();

}
