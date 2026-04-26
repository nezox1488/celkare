package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$LocalLoadingCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$LocalLoadingCache extends com.google.common.cache.LocalCache$LocalManualCache implements com.google.common.cache.LoadingCache {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    LocalCache$LocalLoadingCache(com.google.common.cache.CacheBuilder arg0, com.google.common.cache.CacheLoader arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.<init>, com.google.common.cache.LocalCache$LocalManualCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.getOrLoad
        // Доступ к полям: com.google.common.cache.LocalCache$LocalLoadingCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getUnchecked(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.LocalCache$LocalLoadingCache.get, java.util.concurrent.ExecutionException.getCause, com.google.common.util.concurrent.UncheckedExecutionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap getAll(java.lang.Iterable arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.getAll
        // Доступ к полям: com.google.common.cache.LocalCache$LocalLoadingCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void refresh(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.refresh
        // Доступ к полям: com.google.common.cache.LocalCache$LocalLoadingCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object apply(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$LocalLoadingCache.getUnchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.LocalCache$LoadingSerializationProxy.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$LocalLoadingCache.localCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
