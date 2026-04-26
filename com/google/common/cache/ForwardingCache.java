package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/ForwardingCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingCache extends com.google.common.collect.ForwardingObject implements com.google.common.cache.Cache {

    // ========== МЕТОДЫ ==========

    protected ForwardingCache() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.google.common.cache.Cache delegate();

    public java.lang.Object getIfPresent(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.getIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0, java.util.concurrent.Callable arg1) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap getAllPresent(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.getAllPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidate(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.invalidate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidateAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.invalidateAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidateAll() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.invalidateAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.cache.CacheStats stats() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.ConcurrentMap asMap() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cleanUp() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate, com.google.common.cache.Cache.cleanUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.ForwardingCache.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
