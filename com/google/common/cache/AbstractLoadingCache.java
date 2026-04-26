package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/AbstractLoadingCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractLoadingCache extends com.google.common.cache.AbstractCache implements com.google.common.cache.LoadingCache {

    // ========== МЕТОДЫ ==========

    protected AbstractLoadingCache() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.AbstractCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getUnchecked(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.AbstractLoadingCache.get, java.util.concurrent.ExecutionException.getCause, com.google.common.util.concurrent.UncheckedExecutionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap getAll(java.lang.Iterable arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.Maps.newLinkedHashMap, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object apply(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.AbstractLoadingCache.getUnchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void refresh(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
