package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$EntrySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$EntrySet extends com.google.common.cache.LocalCache$AbstractCacheSet {

    // ========== ПОЛЯ ==========
    final com.google.common.cache.LocalCache this$0;

    // ========== МЕТОДЫ ==========

    LocalCache$EntrySet(com.google.common.cache.LocalCache arg0, java.util.concurrent.ConcurrentMap arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.LocalCache$AbstractCacheSet.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$EntrySet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.LocalCache$EntryIterator.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$EntrySet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.removeIf
        // Доступ к полям: com.google.common.cache.LocalCache$EntrySet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Map$Entry.getKey, com.google.common.cache.LocalCache.get, java.util.Map$Entry.getValue, com.google.common.base.Equivalence.equivalent
        // Доступ к полям: com.google.common.cache.LocalCache$EntrySet.this$0, com.google.common.cache.LocalCache.valueEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.common.cache.LocalCache.remove
        // Доступ к полям: com.google.common.cache.LocalCache$EntrySet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps.immutableEntry, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
