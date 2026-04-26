package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$LocalManualCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$LocalManualCache implements com.google.common.cache.Cache, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.cache.LocalCache localCache;
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    LocalCache$LocalManualCache(com.google.common.cache.CacheBuilder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.LocalCache.<init>, com.google.common.cache.LocalCache$LocalManualCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LocalCache$LocalManualCache(com.google.common.cache.LocalCache arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getIfPresent(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.getIfPresent
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0, java.util.concurrent.Callable arg1) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache$LocalManualCache$1.<init>, com.google.common.cache.LocalCache.get
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap getAllPresent(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.getAllPresent
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.cache.LocalCache.put
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.putAll
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidate(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.remove
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidateAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.invalidateAll
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidateAll() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache.clear
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache.longSize
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.concurrent.ConcurrentMap asMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheStats stats() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.cache.AbstractCache$SimpleStatsCounter.<init>, com.google.common.cache.AbstractCache$SimpleStatsCounter.incrementBy, com.google.common.cache.AbstractCache$SimpleStatsCounter.snapshot
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache, com.google.common.cache.LocalCache.globalStatsCounter, com.google.common.cache.LocalCache.segments, com.google.common.cache.LocalCache$Segment.statsCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cleanUp() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache.cleanUp
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.LocalCache$ManualSerializationProxy.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$LocalManualCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    LocalCache$LocalManualCache(com.google.common.cache.LocalCache arg0, com.google.common.cache.LocalCache$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$LocalManualCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
