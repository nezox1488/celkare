package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$Values.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LocalCache$Values extends java.util.AbstractCollection {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentMap map;
    final com.google.common.cache.LocalCache this$0;

    // ========== МЕТОДЫ ==========

    LocalCache$Values(com.google.common.cache.LocalCache arg0, java.util.concurrent.ConcurrentMap arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.AbstractCollection.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$Values.this$0, com.google.common.cache.LocalCache$Values.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.size
        // Доступ к полям: com.google.common.cache.LocalCache$Values.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.isEmpty
        // Доступ к полям: com.google.common.cache.LocalCache$Values.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.clear
        // Доступ к полям: com.google.common.cache.LocalCache$Values.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.LocalCache$ValueIterator.<init>
        // Доступ к полям: com.google.common.cache.LocalCache$Values.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.removeIf
        // Доступ к полям: com.google.common.cache.LocalCache$Values.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.containsValue
        // Доступ к полям: com.google.common.cache.LocalCache$Values.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache.access$200, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache.access$200, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
