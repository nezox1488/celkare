package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/CacheLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class CacheLoader {

    // ========== МЕТОДЫ ==========

    protected CacheLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object load(java.lang.Object arg0) throws java.lang.Exception;

    public com.google.common.util.concurrent.ListenableFuture reload(java.lang.Object arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.CacheLoader.load, com.google.common.util.concurrent.Futures.immediateFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map loadAll(java.lang.Iterable arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheLoader$UnsupportedLoadingOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.CacheLoader from(com.google.common.base.Function arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.CacheLoader$FunctionToCacheLoader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.CacheLoader from(com.google.common.base.Supplier arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.CacheLoader$SupplierToCacheLoader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.CacheLoader asyncReloading(com.google.common.cache.CacheLoader arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.CacheLoader$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
