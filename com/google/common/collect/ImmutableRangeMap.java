package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableRangeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ImmutableRangeMap implements com.google.common.collect.RangeMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final com.google.common.collect.ImmutableRangeMap EMPTY;
    private final transient com.google.common.collect.ImmutableList ranges;
    private final transient com.google.common.collect.ImmutableList values;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.ImmutableRangeMap method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableRangeMap method7(com.google.common.collect.Range arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.collect.ImmutableRangeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableRangeMap copyOf(com.google.common.collect.RangeMap arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.google.common.collect.RangeMap.asMapOfRanges, java.util.Map.size, com.google.common.collect.ImmutableList$Builder.<init>, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableRangeMap$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableRangeMap(com.google.common.collect.ImmutableList arg0, com.google.common.collect.ImmutableList arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges, com.google.common.collect.ImmutableRangeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Comparable arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.Range.lowerBoundFn, com.google.common.collect.Cut.belowValue, com.google.common.collect.SortedLists.binarySearch, com.google.common.collect.ImmutableList.get, com.google.common.collect.Range.contains
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges, com.google.common.collect.SortedLists$KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_LOWER, com.google.common.collect.ImmutableRangeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry getEntry(java.lang.Comparable arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.Range.lowerBoundFn, com.google.common.collect.Cut.belowValue, com.google.common.collect.SortedLists.binarySearch, com.google.common.collect.ImmutableList.get, com.google.common.collect.Range.contains
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges, com.google.common.collect.SortedLists$KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_LOWER, com.google.common.collect.ImmutableRangeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range span() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, java.util.NoSuchElementException.<init>, com.google.common.collect.ImmutableList.get, com.google.common.collect.ImmutableList.size, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(com.google.common.collect.Range arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(com.google.common.collect.RangeMap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableMap asMapOfRanges() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.ImmutableMap.of, com.google.common.collect.RegularImmutableSortedSet.<init>, com.google.common.collect.ImmutableSortedMap.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges, com.google.common.collect.Range.RANGE_LEX_ORDERING, com.google.common.collect.ImmutableRangeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap asDescendingMapOfRanges() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.ImmutableMap.of, com.google.common.collect.ImmutableList.reverse, com.google.common.collect.Ordering.reverse, com.google.common.collect.RegularImmutableSortedSet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges, com.google.common.collect.Range.RANGE_LEX_ORDERING, com.google.common.collect.ImmutableRangeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeMap subRangeMap(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Range.isEmpty, com.google.common.collect.ImmutableRangeMap.of, com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.ImmutableRangeMap.span и другие...
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges, com.google.common.collect.Range.lowerBound, com.google.common.collect.SortedLists$KeyPresentBehavior.FIRST_AFTER, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_HIGHER, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap.asMapOfRanges, com.google.common.collect.ImmutableMap.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap.asMapOfRanges, com.google.common.collect.RangeMap.asMapOfRanges, com.google.common.collect.ImmutableMap.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap.asMapOfRanges, com.google.common.collect.ImmutableMap.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap.asMapOfRanges, com.google.common.collect.ImmutableRangeMap$SerializedForm.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.RangeMap subRangeMap(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap.subRangeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asDescendingMapOfRanges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap.asDescendingMapOfRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asMapOfRanges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableRangeMap.asMapOfRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableList access$000(com.google.common.collect.ImmutableRangeMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableRangeMap.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
