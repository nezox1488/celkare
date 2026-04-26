package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolChunkMetric.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface PoolChunkMetric {

    // ========== МЕТОДЫ ==========

    public abstract int usage();

    public abstract int chunkSize();

    public abstract int freeBytes();

}
