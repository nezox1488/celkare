package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredKeyMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FilteredKeyMultimap extends com.google.common.collect.AbstractMultimap implements com.google.common.collect.FilteredMultimap {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Multimap unfiltered;
    final com.google.common.base.Predicate keyPredicate;

    // ========== МЕТОДЫ ==========

    FilteredKeyMultimap(com.google.common.collect.Multimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractMultimap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered, com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.Multimap unfiltered() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Predicate entryPredicate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.keyPredicateOnEntries
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap.asMap, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Multimap.containsKey, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered, com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap.containsKey, com.google.common.collect.Multimap.removeAll, com.google.common.collect.FilteredKeyMultimap.unmodifiableEmptyCollection
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection unmodifiableEmptyCollection() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableList.of
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap.keySet, java.util.Set.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Set createKeySet() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multimap.keySet, com.google.common.collect.Sets.filter
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered, com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Predicate.apply, com.google.common.collect.Multimap.get, com.google.common.collect.FilteredKeyMultimap$AddRejectingSet.<init>, com.google.common.collect.FilteredKeyMultimap$AddRejectingList.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.keyPredicate, com.google.common.collect.FilteredKeyMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Строковые константы: "should never be called"
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createEntries() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$Entries.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FilteredMultimapValues.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map createAsMap() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multimap.asMap, com.google.common.collect.Maps.filterKeys
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered, com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Multiset createKeys() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multimap.keys, com.google.common.collect.Multisets.filter
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered, com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
