package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimaps.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Multimaps {

    // ========== МЕТОДЫ ==========

    private Multimaps() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.stream.Collector toMultimap(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector flatteningToMultimap(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap newMultimap(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$CustomMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ListMultimap newListMultimap(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$CustomListMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap newSetMultimap(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$CustomSetMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SortedSetMultimap newSortedSetMultimap(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$CustomSortedSetMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap invertFrom(com.google.common.collect.Multimap arg0, com.google.common.collect.Multimap arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimap.entries, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap synchronizedMultimap(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Synchronized.multimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap unmodifiableMultimap(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Multimaps$UnmodifiableMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap unmodifiableMultimap(com.google.common.collect.ImmutableMultimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap synchronizedSetMultimap(com.google.common.collect.SetMultimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Synchronized.setMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap unmodifiableSetMultimap(com.google.common.collect.SetMultimap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Multimaps$UnmodifiableSetMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap unmodifiableSetMultimap(com.google.common.collect.ImmutableSetMultimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SortedSetMultimap synchronizedSortedSetMultimap(com.google.common.collect.SortedSetMultimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Synchronized.sortedSetMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SortedSetMultimap unmodifiableSortedSetMultimap(com.google.common.collect.SortedSetMultimap arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Multimaps$UnmodifiableSortedSetMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ListMultimap synchronizedListMultimap(com.google.common.collect.ListMultimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Synchronized.listMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ListMultimap unmodifiableListMultimap(com.google.common.collect.ListMultimap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Multimaps$UnmodifiableListMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ListMultimap unmodifiableListMultimap(com.google.common.collect.ImmutableListMultimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection unmodifiableValueCollection(java.util.Collection arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Collections.unmodifiableSortedSet, java.util.Collections.unmodifiableSet, java.util.Collections.unmodifiableList, java.util.Collections.unmodifiableCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection unmodifiableEntries(java.util.Collection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Maps.unmodifiableEntrySet, java.util.Collections.unmodifiableCollection, com.google.common.collect.Maps$UnmodifiableEntries.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map asMap(com.google.common.collect.ListMultimap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ListMultimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map asMap(com.google.common.collect.SetMultimap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SetMultimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map asMap(com.google.common.collect.SortedSetMultimap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SortedSetMultimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map asMap(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap forMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimaps$MapMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap transformValues(com.google.common.collect.Multimap arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.asEntryTransformer, com.google.common.collect.Multimaps.transformEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap transformEntries(com.google.common.collect.Multimap arg0, com.google.common.collect.Maps$EntryTransformer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$TransformedEntriesMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ListMultimap transformValues(com.google.common.collect.ListMultimap arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.asEntryTransformer, com.google.common.collect.Multimaps.transformEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ListMultimap transformEntries(com.google.common.collect.ListMultimap arg0, com.google.common.collect.Maps$EntryTransformer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$TransformedEntriesListMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableListMultimap index(java.lang.Iterable arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Multimaps.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableListMultimap index(java.util.Iterator arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableListMultimap.builder, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap filterKeys(com.google.common.collect.Multimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.collect.Multimaps.filterKeys, com.google.common.base.Predicates.and, com.google.common.collect.FilteredKeyMultimap.<init>, com.google.common.collect.Maps.keyPredicateOnEntries, com.google.common.collect.Multimaps.filterFiltered и другие...
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap.unfiltered, com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap filterKeys(com.google.common.collect.SetMultimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.FilteredKeySetMultimap.unfiltered, com.google.common.base.Predicates.and, com.google.common.collect.FilteredKeySetMultimap.<init>, com.google.common.collect.Maps.keyPredicateOnEntries, com.google.common.collect.Multimaps.filterFiltered
        // Доступ к полям: com.google.common.collect.FilteredKeySetMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ListMultimap filterKeys(com.google.common.collect.ListMultimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.FilteredKeyListMultimap.unfiltered, com.google.common.base.Predicates.and, com.google.common.collect.FilteredKeyListMultimap.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyListMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap filterValues(com.google.common.collect.Multimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.collect.Multimaps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap filterValues(com.google.common.collect.SetMultimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.collect.Multimaps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multimap filterEntries(com.google.common.collect.Multimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimaps.filterEntries, com.google.common.collect.Multimaps.filterFiltered, com.google.common.collect.FilteredEntryMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SetMultimap filterEntries(com.google.common.collect.SetMultimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multimaps.filterFiltered, com.google.common.collect.FilteredEntrySetMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.Multimap filterFiltered(com.google.common.collect.FilteredMultimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.FilteredMultimap.entryPredicate, com.google.common.base.Predicates.and, com.google.common.collect.FilteredMultimap.unfiltered, com.google.common.collect.FilteredEntryMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.SetMultimap filterFiltered(com.google.common.collect.FilteredSetMultimap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.FilteredSetMultimap.entryPredicate, com.google.common.base.Predicates.and, com.google.common.collect.FilteredSetMultimap.unfiltered, com.google.common.collect.FilteredEntrySetMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean equalsImpl(com.google.common.collect.Multimap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.google.common.collect.Multimap lambda$flatteningToMultimap$3(com.google.common.collect.Multimap arg0, com.google.common.collect.Multimap arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$flatteningToMultimap$2(java.util.function.Function arg0, java.util.function.Function arg1, com.google.common.collect.Multimap arg2, java.lang.Object arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.function.Function.apply, com.google.common.collect.Multimap.get, java.lang.Object.getClass, java.util.stream.Stream.forEachOrdered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.google.common.collect.Multimap lambda$toMultimap$1(com.google.common.collect.Multimap arg0, com.google.common.collect.Multimap arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toMultimap$0(java.util.function.Function arg0, java.util.function.Function arg1, com.google.common.collect.Multimap arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.apply, com.google.common.collect.Multimap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Collection access$000(java.util.Collection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimaps.unmodifiableValueCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Collection access$100(java.util.Collection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimaps.unmodifiableEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
