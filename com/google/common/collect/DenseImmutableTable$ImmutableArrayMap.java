package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/DenseImmutableTable$ImmutableArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class DenseImmutableTable$ImmutableArrayMap extends com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap {

    // ========== ПОЛЯ ==========
    private final int size;

    // ========== МЕТОДЫ ==========

    DenseImmutableTable$ImmutableArrayMap(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap.<init>
        // Доступ к полям: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.ImmutableMap keyToIndex();

    private boolean isFull() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.keyToIndex, com.google.common.collect.ImmutableMap.size
        // Доступ к полям: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object getKey(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.keyToIndex, com.google.common.collect.ImmutableMap.keySet, com.google.common.collect.ImmutableSet.asList, com.google.common.collect.ImmutableList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.Object getValue(int arg0);

    com.google.common.collect.ImmutableSet createKeySet() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.isFull, com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.keyToIndex, com.google.common.collect.ImmutableMap.keySet, com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap.createKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.keyToIndex, com.google.common.collect.ImmutableMap.get, java.lang.Integer.intValue, com.google.common.collect.DenseImmutableTable$ImmutableArrayMap.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.UnmodifiableIterator entryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.DenseImmutableTable$ImmutableArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
