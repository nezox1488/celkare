package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSetMultimap$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ImmutableSetMultimap$Builder extends com.google.common.collect.ImmutableMultimap$Builder {

    // ========== МЕТОДЫ ==========

    public ImmutableSetMultimap$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MultimapBuilder.linkedHashKeys, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.linkedHashSetValues, com.google.common.collect.MultimapBuilder$SetMultimapBuilder.build, com.google.common.collect.ImmutableMultimap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimap.put
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap$Builder.builderMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder put(java.util.Map$Entry arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map$Entry.getKey, com.google.common.base.Preconditions.checkNotNull, java.util.Map$Entry.getValue, com.google.common.collect.Multimap.put
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap$Builder.builderMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder putAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMultimap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimap.get, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap$Builder.builderMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder putAll(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Arrays.asList, com.google.common.collect.ImmutableSetMultimap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSetMultimap$Builder combine(com.google.common.collect.ImmutableMultimap$Builder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMultimap$Builder.combine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder orderKeysBy(java.util.Comparator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap$Builder.keyComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap$Builder orderValuesBy(java.util.Comparator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMultimap$Builder.orderValuesBy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSetMultimap build() {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.common.collect.MultimapBuilder.linkedHashKeys, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.linkedHashSetValues, com.google.common.collect.MultimapBuilder$SetMultimapBuilder.build, com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.onKeys
        // Доступ к полям: com.google.common.collect.ImmutableSetMultimap$Builder.keyComparator, com.google.common.collect.ImmutableSetMultimap$Builder.builderMultimap, com.google.common.collect.ImmutableSetMultimap$Builder.valueComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableMultimap$Builder combine(com.google.common.collect.ImmutableMultimap$Builder arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.combine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder orderValuesBy(java.util.Comparator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.orderValuesBy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder orderKeysBy(java.util.Comparator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.orderKeysBy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder putAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder put(java.util.Map$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMultimap$Builder put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSetMultimap$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
