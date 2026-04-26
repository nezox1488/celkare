package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredMultimapValues.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class FilteredMultimapValues extends java.util.AbstractCollection {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.FilteredMultimap multimap;

    // ========== МЕТОДЫ ==========

    FilteredMultimapValues(com.google.common.collect.FilteredMultimap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.AbstractCollection.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FilteredMultimap.entries, java.util.Collection.iterator, com.google.common.collect.Maps.valueIterator
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FilteredMultimap.containsValue
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FilteredMultimap.size
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.FilteredMultimap.entryPredicate, com.google.common.collect.FilteredMultimap.unfiltered, com.google.common.collect.Multimap.entries, java.util.Collection.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.FilteredMultimap.unfiltered, com.google.common.collect.Multimap.entries, com.google.common.collect.FilteredMultimap.entryPredicate, com.google.common.base.Predicates.in, com.google.common.collect.Maps.valuePredicateOnEntries
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.FilteredMultimap.unfiltered, com.google.common.collect.Multimap.entries, com.google.common.collect.FilteredMultimap.entryPredicate, com.google.common.base.Predicates.in, com.google.common.base.Predicates.not
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FilteredMultimap.clear
        // Доступ к полям: com.google.common.collect.FilteredMultimapValues.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
