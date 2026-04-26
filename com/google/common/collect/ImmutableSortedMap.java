package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSortedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ImmutableSortedMap extends com.google.common.collect.ImmutableSortedMapFauxverideShim implements java.util.NavigableMap {

    // ========== ПОЛЯ ==========
    private static final java.util.Comparator NATURAL_ORDER;
    private static final com.google.common.collect.ImmutableSortedMap NATURAL_EMPTY_MAP;
    private final transient com.google.common.collect.RegularImmutableSortedSet keySet;
    private final transient com.google.common.collect.ImmutableList valueList;
    private transient com.google.common.collect.ImmutableSortedMap descendingMap;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static java.util.stream.Collector toImmutableSortedMap(java.util.Comparator arg0, java.util.function.Function arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.CollectCollectors.toImmutableSortedMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toImmutableSortedMap(java.util.Comparator arg0, java.util.function.Function arg1, java.util.function.Function arg2, java.util.function.BinaryOperator arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collectors.toMap, java.util.stream.Collectors.collectingAndThen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableSortedMap emptyMap(java.util.Comparator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Ordering.natural, java.lang.Object.equals, com.google.common.collect.ImmutableSortedMap.of, com.google.common.collect.ImmutableSortedSet.emptySet, com.google.common.collect.ImmutableList.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.NATURAL_EMPTY_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap method7(java.lang.Comparable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedMap.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSortedMap method7(java.util.Comparator arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.<init>, com.google.common.collect.ImmutableSortedMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSortedMap ofEntries(com.google.common.collect.ImmutableMapEntry[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedMap.fromEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap method7(java.lang.Comparable arg0, java.lang.Object arg1, java.lang.Comparable arg2, java.lang.Object arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.entryOf, com.google.common.collect.ImmutableSortedMap.ofEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap method7(java.lang.Comparable arg0, java.lang.Object arg1, java.lang.Comparable arg2, java.lang.Object arg3, java.lang.Comparable arg4, java.lang.Object arg5) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.entryOf, com.google.common.collect.ImmutableSortedMap.ofEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap method7(java.lang.Comparable arg0, java.lang.Object arg1, java.lang.Comparable arg2, java.lang.Object arg3, java.lang.Comparable arg4, java.lang.Object arg5, java.lang.Comparable arg6, java.lang.Object arg7) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.entryOf, com.google.common.collect.ImmutableSortedMap.ofEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap method7(java.lang.Comparable arg0, java.lang.Object arg1, java.lang.Comparable arg2, java.lang.Object arg3, java.lang.Comparable arg4, java.lang.Object arg5, java.lang.Comparable arg6, java.lang.Object arg7, java.lang.Comparable arg8, java.lang.Object arg9) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.entryOf, com.google.common.collect.ImmutableSortedMap.ofEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap copyOf(java.util.Map arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.copyOfInternal
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap copyOf(java.util.Map arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSortedMap.copyOfInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap copyOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.copyOf
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap copyOf(java.lang.Iterable arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSortedMap.fromEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap copyOfSorted(java.util.SortedMap arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.SortedMap.comparator, com.google.common.collect.ImmutableSortedMap.isPartialView, java.util.SortedMap.entrySet, com.google.common.collect.ImmutableSortedMap.fromEntries
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSortedMap copyOfInternal(java.util.Map arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.SortedMap.comparator, java.util.Comparator.equals, com.google.common.collect.ImmutableSortedMap.isPartialView, java.util.Map.entrySet, com.google.common.collect.ImmutableSortedMap.fromEntries
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSortedMap fromEntries(java.util.Comparator arg0, boolean arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Iterables.toArray, com.google.common.collect.ImmutableSortedMap.fromEntries
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.EMPTY_ENTRY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableSortedMap fromEntries(java.util.Comparator arg0, boolean arg1, java.util.Map$Entry[] arg2, int arg3) {
        // Байткод инструкций: 150
        // Строковые константы: "key"
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.emptyMap, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.common.collect.ImmutableSortedMap.of, com.google.common.collect.CollectPreconditions.checkEntryNotNull и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap$Builder naturalOrder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedMap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap$Builder orderedBy(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedMap$Builder reverseOrder() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.Ordering.reverse, com.google.common.collect.ImmutableSortedMap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableSortedMap(com.google.common.collect.RegularImmutableSortedSet arg0, com.google.common.collect.ImmutableList arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ImmutableSortedMap(com.google.common.collect.RegularImmutableSortedSet arg0, com.google.common.collect.ImmutableList arg1, com.google.common.collect.ImmutableSortedMap arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.ImmutableSortedMapFauxverideShim.<init>
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedMap.valueList, com.google.common.collect.ImmutableSortedMap.descendingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.size
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.asList, com.google.common.collect.ImmutableSortedMap.size, com.google.common.collect.ImmutableList.get, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.indexOf, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isPartialView() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.isPartialView, com.google.common.collect.ImmutableList.isPartialView
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.ImmutableSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMapFauxverideShim.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSet createEntrySet() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.isEmpty, com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableSortedMap$1EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet keySet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection values() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.ImmutableSortedMap getSubMap(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.size, com.google.common.collect.ImmutableSortedMap.comparator, com.google.common.collect.ImmutableSortedMap.emptyMap, com.google.common.collect.RegularImmutableSortedSet.getSubSet, com.google.common.collect.ImmutableList.subList
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.headIndex, com.google.common.collect.ImmutableSortedMap.getSubMap
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 29
        // Строковые константы: "expected fromKey <= toKey but ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSortedMap.comparator, java.util.Comparator.compare, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.ImmutableSortedMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.tailIndex, com.google.common.collect.ImmutableSortedMap.size, com.google.common.collect.ImmutableSortedMap.getSubMap
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry lowerEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.headMap, com.google.common.collect.ImmutableSortedMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lowerKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.lowerEntry, com.google.common.collect.Maps.keyOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry floorEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.headMap, com.google.common.collect.ImmutableSortedMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floorKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.floorEntry, com.google.common.collect.Maps.keyOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry ceilingEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.tailMap, com.google.common.collect.ImmutableSortedMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceilingKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.ceilingEntry, com.google.common.collect.Maps.keyOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry higherEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.tailMap, com.google.common.collect.ImmutableSortedMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higherKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.higherEntry, com.google.common.collect.Maps.keyOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry firstEntry() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.isEmpty, com.google.common.collect.ImmutableSortedMap.entrySet, com.google.common.collect.ImmutableSet.asList, com.google.common.collect.ImmutableList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry lastEntry() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.isEmpty, com.google.common.collect.ImmutableSortedMap.entrySet, com.google.common.collect.ImmutableSet.asList, com.google.common.collect.ImmutableSortedMap.size, com.google.common.collect.ImmutableList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Map$Entry pollFirstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Map$Entry pollLastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMap descendingMap() {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.isEmpty, com.google.common.collect.ImmutableSortedMap.comparator, com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.reverse, com.google.common.collect.ImmutableSortedMap.emptyMap
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.descendingMap, com.google.common.collect.ImmutableSortedMap.keySet, com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet navigableKeySet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet descendingKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.descendingSet
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap$SerializedForm.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet descendingKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.descendingKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet navigableKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.navigableKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap descendingMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.descendingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.TreeMap lambda$toImmutableSortedMap$0(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.TreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableSortedMap access$000(java.util.Comparator arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableSortedMap access$100(java.util.Comparator arg0, boolean arg1, java.util.Map$Entry[] arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedMap.fromEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RegularImmutableSortedSet access$200(com.google.common.collect.ImmutableSortedMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableList access$300(com.google.common.collect.ImmutableSortedMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableSortedMap.valueList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
