package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Maps {

    // ========== ПОЛЯ ==========
    static final com.google.common.base.Joiner$MapJoiner STANDARD_JOINER;

    // ========== МЕТОДЫ ==========

    private Maps() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.base.Function keyFunction() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Maps$EntryFunction.KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function valueFunction() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Maps$EntryFunction.VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Iterator keyIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.keyFunction, com.google.common.collect.Iterators.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Iterator valueIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.valueFunction, com.google.common.collect.Iterators.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMap immutableEnumMap(java.util.Map arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Map.isEmpty, com.google.common.collect.ImmutableMap.of, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toImmutableEnumMap(java.util.function.Function arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // Доступ к полям: java.util.stream.Collector$Characteristics.UNORDERED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toImmutableEnumMap(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.BinaryOperator arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.HashMap newHashMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.HashMap newHashMapWithExpectedSize(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps.capacity, java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int capacity(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "expectedSize"
        // Числовые константы: 1073741824, 0.75, 2147483647
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.HashMap newHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedHashMap newLinkedHashMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedHashMap newLinkedHashMapWithExpectedSize(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps.capacity, java.util.LinkedHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedHashMap newLinkedHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.ConcurrentMap newConcurrentMap() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.MapMaker.<init>, com.google.common.collect.MapMaker.makeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeMap newTreeMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeMap newTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.TreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeMap newTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.TreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.EnumMap newEnumMap(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.EnumMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.EnumMap newEnumMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.IdentityHashMap newIdentityHashMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.IdentityHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MapDifference difference(java.util.Map arg0, java.util.Map arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Maps.difference, com.google.common.base.Equivalence.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MapDifference difference(java.util.Map arg0, java.util.Map arg1, com.google.common.base.Equivalence arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.newLinkedHashMap, java.util.LinkedHashMap.<init>, com.google.common.collect.Maps.doDifference, com.google.common.collect.Maps$MapDifferenceImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void doDifference(java.util.Map arg0, java.util.Map arg1, com.google.common.base.Equivalence arg2, java.util.Map arg3, java.util.Map arg4, java.util.Map arg5, java.util.Map arg6) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Map unmodifiableMap(java.util.Map arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.unmodifiableSortedMap, java.util.Collections.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SortedMapDifference difference(java.util.SortedMap arg0, java.util.Map arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.SortedMap.comparator, com.google.common.collect.Maps.orNaturalOrder, com.google.common.collect.Maps.newTreeMap, java.util.SortedMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Comparator orNaturalOrder(java.util.Comparator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Ordering.natural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map asMap(java.util.Set arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$AsMapView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.SortedMap asMap(java.util.SortedSet arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$SortedAsMapView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap asMap(java.util.NavigableSet arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$NavigableAsMapView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Iterator asMapEntryIterator(java.util.Set arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Set.iterator, com.google.common.collect.Maps$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set removeOnlySet(java.util.Set arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.SortedSet removeOnlySortedSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.NavigableSet removeOnlyNavigableSet(java.util.NavigableSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMap toMap(java.lang.Iterable arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Maps.toMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMap toMap(java.util.Iterator arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.newLinkedHashMap, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMap uniqueIndex(java.lang.Iterable arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Maps.uniqueIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMap uniqueIndex(java.util.Iterator arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 40
        // Строковые константы: ". To index multiple values und..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableMap.builder, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMap fromProperties(java.util.Properties arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, java.util.Properties.propertyNames, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, java.util.Properties.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map$Entry immutableEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set unmodifiableEntrySet(java.util.Set arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.unmodifiableSet, com.google.common.collect.Maps$UnmodifiableEntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map$Entry unmodifiableEntry(java.util.Map$Entry arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.UnmodifiableIterator unmodifiableEntryIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Converter asConverter(com.google.common.collect.BiMap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$BiMapConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.BiMap synchronizedBiMap(com.google.common.collect.BiMap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Synchronized.biMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.BiMap unmodifiableBiMap(com.google.common.collect.BiMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableBiMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map transformValues(java.util.Map arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.asEntryTransformer, com.google.common.collect.Maps.transformEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.SortedMap transformValues(java.util.SortedMap arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.asEntryTransformer, com.google.common.collect.Maps.transformEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap transformValues(java.util.NavigableMap arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.asEntryTransformer, com.google.common.collect.Maps.transformEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map transformEntries(java.util.Map arg0, com.google.common.collect.Maps$EntryTransformer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$TransformedEntriesMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.SortedMap transformEntries(java.util.SortedMap arg0, com.google.common.collect.Maps$EntryTransformer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$TransformedEntriesSortedMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap transformEntries(java.util.NavigableMap arg0, com.google.common.collect.Maps$EntryTransformer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$TransformedEntriesNavigableMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Maps$EntryTransformer asEntryTransformer(com.google.common.base.Function arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$7.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function asValueToValueFunction(com.google.common.collect.Maps$EntryTransformer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$8.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function asEntryToValueFunction(com.google.common.collect.Maps$EntryTransformer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$9.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map$Entry transformEntry(com.google.common.collect.Maps$EntryTransformer arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$10.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function asEntryToEntryFunction(com.google.common.collect.Maps$EntryTransformer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$11.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Predicate keyPredicateOnEntries(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.keyFunction, com.google.common.base.Predicates.compose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Predicate valuePredicateOnEntries(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.valueFunction, com.google.common.base.Predicates.compose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map filterKeys(java.util.Map arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.keyPredicateOnEntries, com.google.common.collect.Maps.filterFiltered, com.google.common.collect.Maps$FilteredKeyMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.SortedMap filterKeys(java.util.SortedMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.keyPredicateOnEntries, com.google.common.collect.Maps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap filterKeys(java.util.NavigableMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.keyPredicateOnEntries, com.google.common.collect.Maps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.BiMap filterKeys(com.google.common.collect.BiMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.keyPredicateOnEntries, com.google.common.collect.Maps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map filterValues(java.util.Map arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.collect.Maps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.SortedMap filterValues(java.util.SortedMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.collect.Maps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap filterValues(java.util.NavigableMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.collect.Maps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.BiMap filterValues(com.google.common.collect.BiMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.collect.Maps.filterEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map filterEntries(java.util.Map arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.filterFiltered, com.google.common.collect.Maps$FilteredEntryMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.SortedMap filterEntries(java.util.SortedMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.filterFiltered, com.google.common.collect.Maps$FilteredEntrySortedMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap filterEntries(java.util.NavigableMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.filterFiltered, com.google.common.collect.Maps$FilteredEntryNavigableMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.BiMap filterEntries(com.google.common.collect.BiMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps.filterFiltered, com.google.common.collect.Maps$FilteredEntryBiMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map filterFiltered(com.google.common.collect.Maps$AbstractFilteredMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Predicates.and, com.google.common.collect.Maps$FilteredEntryMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered, com.google.common.collect.Maps$AbstractFilteredMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.SortedMap filterFiltered(com.google.common.collect.Maps$FilteredEntrySortedMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Predicates.and, com.google.common.collect.Maps$FilteredEntrySortedMap.sortedMap, com.google.common.collect.Maps$FilteredEntrySortedMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntrySortedMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.NavigableMap filterFiltered(com.google.common.collect.Maps$FilteredEntryNavigableMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Maps$FilteredEntryNavigableMap.access$600, com.google.common.base.Predicates.and, com.google.common.collect.Maps$FilteredEntryNavigableMap.access$700, com.google.common.collect.Maps$FilteredEntryNavigableMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.BiMap filterFiltered(com.google.common.collect.Maps$FilteredEntryBiMap arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Predicates.and, com.google.common.collect.Maps$FilteredEntryBiMap.unfiltered, com.google.common.collect.Maps$FilteredEntryBiMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryBiMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap unmodifiableNavigableMap(java.util.NavigableMap arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$UnmodifiableNavigableMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map$Entry unmodifiableOrNull(java.util.Map$Entry arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps.unmodifiableEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap synchronizedNavigableMap(java.util.NavigableMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Synchronized.navigableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object safeGet(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean safeContainsKey(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Object safeRemove(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean containsKeyImpl(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.Maps.keyIterator, com.google.common.collect.Iterators.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean containsValueImpl(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.Maps.valueIterator, com.google.common.collect.Iterators.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean containsEntryImpl(java.util.Collection arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Maps.unmodifiableEntry, java.util.Collection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean removeEntryImpl(java.util.Collection arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Maps.unmodifiableEntry, java.util.Collection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean equalsImpl(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String toStringImpl(java.util.Map arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.size, com.google.common.collect.Collections2.newStringBuilderForCollection, java.lang.StringBuilder.append, com.google.common.base.Joiner$MapJoiner.appendTo, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.Maps.STANDARD_JOINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void putAllImpl(java.util.Map arg0, java.util.Map arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Object keyOrNull(java.util.Map$Entry arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object valueOrNull(java.util.Map$Entry arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMap indexMap(java.util.Collection arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Collection.size, com.google.common.collect.ImmutableMap$Builder.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableMap subMap(java.util.NavigableMap arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 101
        // Строковые константы: "map is using a custom comparat..."
        // Вызовы методов: java.util.NavigableMap.comparator, com.google.common.collect.Ordering.natural, com.google.common.collect.Range.hasLowerBound, com.google.common.collect.Range.hasUpperBound, com.google.common.collect.Range.lowerEndpoint и другие...
        // Доступ к полям: com.google.common.collect.BoundType.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toImmutableEnumMap$4(java.util.function.Function arg0, java.util.function.Function arg1, com.google.common.collect.Maps$Accumulator arg2, java.lang.Object arg3) {
        // Байткод инструкций: 20
        // Строковые константы: "Null key for input %s", "Null value for input %s"
        // Вызовы методов: java.util.function.Function.apply, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$Accumulator.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.google.common.collect.Maps$Accumulator lambda$toImmutableEnumMap$3(java.util.function.BinaryOperator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$Accumulator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toImmutableEnumMap$2(java.util.function.Function arg0, java.util.function.Function arg1, com.google.common.collect.Maps$Accumulator arg2, java.lang.Object arg3) {
        // Байткод инструкций: 20
        // Строковые константы: "Null key for input %s", "Null value for input %s"
        // Вызовы методов: java.util.function.Function.apply, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Maps$Accumulator.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.google.common.collect.Maps$Accumulator lambda$toImmutableEnumMap$1() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$Accumulator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$0(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Multiple values for key: ", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$100(java.util.Map arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set access$200(java.util.Set arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps.removeOnlySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.SortedSet access$300(java.util.SortedSet arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps.removeOnlySortedSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.NavigableSet access$400(java.util.NavigableSet arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps.removeOnlyNavigableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map$Entry access$800(java.util.Map$Entry arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps.unmodifiableOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
