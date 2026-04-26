package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/Cache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Cache {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getIfPresent(java.lang.Object arg0);

    public abstract java.lang.Object get(java.lang.Object arg0, java.util.concurrent.Callable arg1) throws java.util.concurrent.ExecutionException;

    public abstract com.google.common.collect.ImmutableMap getAllPresent(java.lang.Iterable arg0);

    public abstract void put(java.lang.Object arg0, java.lang.Object arg1);

    public abstract void putAll(java.util.Map arg0);

    public abstract void invalidate(java.lang.Object arg0);

    public abstract void invalidateAll(java.lang.Iterable arg0);

    public abstract void invalidateAll();

    public abstract long size();

    public abstract com.google.common.cache.CacheStats stats();

    public abstract java.util.concurrent.ConcurrentMap asMap();

    public abstract void cleanUp();

}
