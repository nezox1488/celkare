package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/AbstractCache$StatsCounter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface AbstractCache$StatsCounter {

    // ========== МЕТОДЫ ==========

    public abstract void recordHits(int arg0);

    public abstract void recordMisses(int arg0);

    public abstract void recordLoadSuccess(long arg0);

    public abstract void recordLoadException(long arg0);

    public abstract void recordEviction();

    public abstract com.google.common.cache.CacheStats snapshot();

}
