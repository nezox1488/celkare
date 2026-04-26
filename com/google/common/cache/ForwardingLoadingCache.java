package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/ForwardingLoadingCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingLoadingCache extends com.google.common.cache.ForwardingCache implements com.google.common.cache.LoadingCache {

    // ========== МЕТОДЫ ==========

    protected ForwardingLoadingCache() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.ForwardingCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.google.common.cache.LoadingCache delegate();

    public java.lang.Object get(java.lang.Object arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingLoadingCache.delegate, com.google.common.cache.LoadingCache.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getUnchecked(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingLoadingCache.delegate, com.google.common.cache.LoadingCache.getUnchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap getAll(java.lang.Iterable arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingLoadingCache.delegate, com.google.common.cache.LoadingCache.getAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingLoadingCache.delegate, com.google.common.cache.LoadingCache.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void refresh(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.ForwardingLoadingCache.delegate, com.google.common.cache.LoadingCache.refresh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.google.common.cache.Cache delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.ForwardingLoadingCache.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.ForwardingLoadingCache.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
