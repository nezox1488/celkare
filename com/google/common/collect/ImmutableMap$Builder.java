package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMap$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ImmutableMap$Builder {

    // ========== ПОЛЯ ==========
    java.util.Comparator valueComparator;
    com.google.common.collect.ImmutableMapEntry[] entries;
    int size;
    boolean entriesUsed;

    // ========== МЕТОДЫ ==========

    public ImmutableMap$Builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ImmutableMap$Builder(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.ImmutableMap$Builder.entries, com.google.common.collect.ImmutableMap$Builder.size, com.google.common.collect.ImmutableMap$Builder.entriesUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.ImmutableCollection$Builder.expandedCapacity, java.util.Arrays.copyOf
        // Доступ к полям: com.google.common.collect.ImmutableMap$Builder.entries, com.google.common.collect.ImmutableMap$Builder.entriesUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableMap$Builder put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.ImmutableMap$Builder.ensureCapacity, com.google.common.collect.ImmutableMap.entryOf
        // Доступ к полям: com.google.common.collect.ImmutableMap$Builder.size, com.google.common.collect.ImmutableMap$Builder.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap$Builder put(java.util.Map$Entry arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.common.collect.ImmutableMap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap$Builder putAll(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.entrySet, com.google.common.collect.ImmutableMap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap$Builder putAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Collection.size, com.google.common.collect.ImmutableMap$Builder.ensureCapacity, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.ImmutableMap$Builder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap$Builder orderEntriesByValue(java.util.Comparator arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "valueComparator was already se...", "valueComparator"
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ImmutableMap$Builder.valueComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableMap$Builder combine(com.google.common.collect.ImmutableMap$Builder arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableMap$Builder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.ImmutableMap$Builder.size, com.google.common.collect.ImmutableMap$Builder.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap build() {
        // Байткод инструкций: 66
        // Вызовы методов: com.google.common.collect.ImmutableMap.of, com.google.common.collect.ImmutableMapEntry.getKey, com.google.common.collect.ImmutableMapEntry.getValue, java.util.Arrays.copyOf, com.google.common.collect.Ordering.from и другие...
        // Доступ к полям: com.google.common.collect.ImmutableMap$Builder.size, com.google.common.collect.ImmutableMap$Builder.entries, com.google.common.collect.ImmutableMap$Builder.valueComparator, com.google.common.collect.ImmutableMap$Builder.entriesUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
