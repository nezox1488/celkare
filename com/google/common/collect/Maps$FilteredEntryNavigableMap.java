package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$FilteredEntryNavigableMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$FilteredEntryNavigableMap extends com.google.common.collect.AbstractNavigableMap {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableMap unfiltered;
    private final com.google.common.base.Predicate entryPredicate;
    private final java.util.Map filteredDelegate;

    // ========== МЕТОДЫ ==========

    Maps$FilteredEntryNavigableMap(java.util.NavigableMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractNavigableMap.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$FilteredEntryMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate, com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableMap.comparator
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet navigableKeySet() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$FilteredEntryNavigableMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps$FilteredMapValues.<init>
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.NavigableMap.entrySet, java.util.Set.iterator, com.google.common.collect.Iterators.filter
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator descendingEntryIterator() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableMap.descendingMap, java.util.NavigableMap.entrySet, java.util.Set.iterator, com.google.common.collect.Iterators.filter
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NavigableMap.entrySet, com.google.common.collect.Iterables.any
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.putAll
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.entrySet
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.filteredDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry pollFirstEntry() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.NavigableMap.entrySet, com.google.common.collect.Iterables.removeFirstMatching
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry pollLastEntry() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableMap.descendingMap, java.util.NavigableMap.entrySet, com.google.common.collect.Iterables.removeFirstMatching
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap descendingMap() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableMap.descendingMap, com.google.common.collect.Maps.filterEntries
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.NavigableMap.subMap, com.google.common.collect.Maps.filterEntries
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableMap.headMap, com.google.common.collect.Maps.filterEntries
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableMap.tailMap, com.google.common.collect.Maps.filterEntries
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Predicate access$600(com.google.common.collect.Maps$FilteredEntryNavigableMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.entryPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.NavigableMap access$700(com.google.common.collect.Maps$FilteredEntryNavigableMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryNavigableMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
