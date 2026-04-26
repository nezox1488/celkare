package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMultimap$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ImmutableMultimap$Builder {

    // ========== ПОЛЯ ==========
    com.google.common.collect.Multimap builderMultimap;
    java.util.Comparator keyComparator;
    java.util.Comparator valueComparator;

    // ========== МЕТОДЫ ==========

    public ImmutableMultimap$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MultimapBuilder.linkedHashKeys, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.arrayListValues, com.google.common.collect.MultimapBuilder$ListMultimapBuilder.build, com.google.common.collect.ImmutableMultimap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ImmutableMultimap$Builder(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Builder.builderMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableMultimap$Builder put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkEntryNotNull, com.google.common.collect.Multimap.put
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Builder.builderMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder put(java.util.Map$Entry arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.common.collect.ImmutableMultimap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ImmutableMultimap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "null key in entry: null="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.collect.Iterables.toString, java.lang.StringBuilder.toString, java.lang.NullPointerException.<init>
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Builder.builderMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Arrays.asList, com.google.common.collect.ImmutableMultimap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder orderKeysBy(java.util.Comparator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Builder.keyComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder orderValuesBy(java.util.Comparator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Builder.valueComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableMultimap$Builder combine(com.google.common.collect.ImmutableMultimap$Builder arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableMultimap$Builder.putAll
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Builder.builderMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap build() {
        // Байткод инструкций: 72
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Builder.valueComparator, com.google.common.collect.ImmutableMultimap$Builder.builderMultimap, com.google.common.collect.ImmutableMultimap$Builder.keyComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
