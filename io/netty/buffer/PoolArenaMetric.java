package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolArenaMetric.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface PoolArenaMetric {

    // ========== МЕТОДЫ ==========

    public abstract int numThreadCaches();

    public abstract int numTinySubpages();

    public abstract int numSmallSubpages();

    public abstract int numChunkLists();

    public abstract java.util.List tinySubpages();

    public abstract java.util.List smallSubpages();

    public abstract java.util.List chunkLists();

    public abstract long numAllocations();

    public abstract long numTinyAllocations();

    public abstract long numSmallAllocations();

    public abstract long numNormalAllocations();

    public abstract long numHugeAllocations();

    public abstract long numDeallocations();

    public abstract long numTinyDeallocations();

    public abstract long numSmallDeallocations();

    public abstract long numNormalDeallocations();

    public abstract long numHugeDeallocations();

    public abstract long numActiveAllocations();

    public abstract long numActiveTinyAllocations();

    public abstract long numActiveSmallAllocations();

    public abstract long numActiveNormalAllocations();

    public abstract long numActiveHugeAllocations();

    public abstract long numActiveBytes();

}
