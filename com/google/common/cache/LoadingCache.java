package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LoadingCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface LoadingCache implements com.google.common.cache.Cache, com.google.common.base.Function {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(java.lang.Object arg0) throws java.util.concurrent.ExecutionException;

    public abstract java.lang.Object getUnchecked(java.lang.Object arg0);

    public abstract com.google.common.collect.ImmutableMap getAll(java.lang.Iterable arg0) throws java.util.concurrent.ExecutionException;

    public abstract java.lang.Object apply(java.lang.Object arg0);

    public abstract void refresh(java.lang.Object arg0);

    public abstract java.util.concurrent.ConcurrentMap asMap();

}
