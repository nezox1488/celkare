package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableEnumMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ImmutableEnumMap extends com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap {

    // ========== ПОЛЯ ==========
    private final transient java.util.EnumMap delegate;

    // ========== МЕТОДЫ ==========

    static com.google.common.collect.ImmutableMap asImmutable(java.util.EnumMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.EnumMap.size, com.google.common.collect.ImmutableMap.of, java.util.EnumMap.entrySet, com.google.common.collect.Iterables.getOnlyElement, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ImmutableEnumMap(java.util.EnumMap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap.<init>, java.util.EnumMap.isEmpty, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.UnmodifiableIterator keyIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.EnumMap.keySet, java.util.Set.iterator, com.google.common.collect.Iterators.unmodifiableIterator
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator keySpliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumMap.keySet, java.util.Set.spliterator
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumMap.size
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumMap.containsKey
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumMap.get
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.EnumMap.equals
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.UnmodifiableIterator entryIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.EnumMap.entrySet, java.util.Set.iterator, com.google.common.collect.Maps.unmodifiableEntryIterator
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.EnumMap.entrySet, java.util.Set.spliterator, com.google.common.collect.CollectSpliterators.map
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumMap.forEach
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableEnumMap$EnumSerializedForm.<init>
        // Доступ к полям: com.google.common.collect.ImmutableEnumMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableEnumMap(java.util.EnumMap arg0, com.google.common.collect.ImmutableEnumMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableEnumMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
