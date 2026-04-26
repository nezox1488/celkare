package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredEntryMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FilteredEntryMultimap extends com.google.common.collect.AbstractMultimap implements com.google.common.collect.FilteredMultimap {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Multimap unfiltered;
    final com.google.common.base.Predicate predicate;

    // ========== МЕТОДЫ ==========

    FilteredEntryMultimap(com.google.common.collect.Multimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractMultimap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.unfiltered, com.google.common.collect.FilteredEntryMultimap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.Multimap unfiltered() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Predicate entryPredicate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap.entries, java.util.Collection.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean satisfies(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Maps.immutableEntry, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Collection filterCollection(java.util.Collection arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Sets.filter, com.google.common.collect.Collections2.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap.asMap, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap.asMap, java.util.Map.remove, com.google.common.collect.FilteredEntryMultimap.unmodifiableEmptyCollection, com.google.common.base.MoreObjects.firstNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection unmodifiableEmptyCollection() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collections.emptySet, java.util.Collections.emptyList
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap.entries, java.util.Collection.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Multimap.get, com.google.common.collect.FilteredEntryMultimap$ValuePredicate.<init>, com.google.common.collect.FilteredEntryMultimap.filterCollection
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createEntries() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multimap.entries, com.google.common.collect.FilteredEntryMultimap.filterCollection
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.unfiltered, com.google.common.collect.FilteredEntryMultimap.predicate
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

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Строковые константы: "should never be called"
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map createAsMap() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap$AsMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap.asMap, java.util.Map.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean removeEntriesIf(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.Multiset createKeys() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap$Keys.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000(com.google.common.collect.FilteredEntryMultimap arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap.satisfies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
