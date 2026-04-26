package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableRangeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ImmutableRangeSet extends com.google.common.collect.AbstractRangeSet implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final com.google.common.collect.ImmutableRangeSet EMPTY;
    private static final com.google.common.collect.ImmutableRangeSet ALL;
    private final transient com.google.common.collect.ImmutableList ranges;
    private transient com.google.common.collect.ImmutableRangeSet complement;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.ImmutableRangeSet method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableRangeSet all() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableRangeSet method7(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Range.isEmpty, com.google.common.collect.ImmutableRangeSet.of, com.google.common.collect.Range.all, com.google.common.collect.Range.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableRangeSet copyOf(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RangeSet.isEmpty, com.google.common.collect.ImmutableRangeSet.of, com.google.common.collect.Range.all, com.google.common.collect.RangeSet.encloses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableRangeSet unionOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet.create, com.google.common.collect.ImmutableRangeSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableRangeSet copyOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet$Builder.<init>, com.google.common.collect.ImmutableRangeSet$Builder.addAll, com.google.common.collect.ImmutableRangeSet$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableRangeSet(com.google.common.collect.ImmutableList arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ImmutableRangeSet(com.google.common.collect.ImmutableList arg0, com.google.common.collect.ImmutableRangeSet arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.ImmutableRangeSet.complement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean intersects(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.collect.Range.lowerBoundFn, com.google.common.collect.Ordering.natural, com.google.common.collect.SortedLists.binarySearch, com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.get и другие...
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.Range.lowerBound, com.google.common.collect.SortedLists$KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_HIGHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean encloses(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.Range.lowerBoundFn, com.google.common.collect.Ordering.natural, com.google.common.collect.SortedLists.binarySearch, com.google.common.collect.ImmutableList.get, com.google.common.collect.Range.encloses
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.Range.lowerBound, com.google.common.collect.SortedLists$KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_LOWER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Range rangeContaining(java.lang.Comparable arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.collect.Range.lowerBoundFn, com.google.common.collect.Cut.belowValue, com.google.common.collect.Ordering.natural, com.google.common.collect.SortedLists.binarySearch, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.SortedLists$KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_LOWER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range span() {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, java.util.NoSuchElementException.<init>, com.google.common.collect.ImmutableList.get, com.google.common.collect.ImmutableList.size, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void add(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(java.lang.Iterable arg0) {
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

    public void removeAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableSet asRanges() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.ImmutableSet.of, com.google.common.collect.RegularImmutableSortedSet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.Range.RANGE_LEX_ORDERING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet asDescendingSetOfRanges() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableList.reverse, com.google.common.collect.Ordering.reverse, com.google.common.collect.RegularImmutableSortedSet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.Range.RANGE_LEX_ORDERING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet complement() {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.ImmutableRangeSet.all, com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.get, com.google.common.collect.Range.all и другие...
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.complement, com.google.common.collect.ImmutableRangeSet.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet union(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet.asRanges, com.google.common.collect.RangeSet.asRanges, com.google.common.collect.Iterables.concat, com.google.common.collect.ImmutableRangeSet.unionOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet intersection(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.TreeRangeSet.create, com.google.common.collect.RangeSet.complement, com.google.common.collect.RangeSet.removeAll, com.google.common.collect.ImmutableRangeSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet difference(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.TreeRangeSet.create, com.google.common.collect.RangeSet.removeAll, com.google.common.collect.ImmutableRangeSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.ImmutableList intersectRanges(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.Range.isEmpty, com.google.common.collect.ImmutableList.of, com.google.common.collect.ImmutableRangeSet.span, com.google.common.collect.Range.encloses и другие...
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges, com.google.common.collect.Range.lowerBound, com.google.common.collect.SortedLists$KeyPresentBehavior.FIRST_AFTER, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_HIGHER, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableRangeSet subRangeSet(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet.isEmpty, com.google.common.collect.ImmutableRangeSet.span, com.google.common.collect.Range.encloses, com.google.common.collect.Range.isConnected, com.google.common.collect.ImmutableRangeSet.intersectRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet asSet(com.google.common.collect.DiscreteDomain arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "Neither the DiscreteDomain nor...", "Neither the DiscreteDomain nor..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableRangeSet.isEmpty, com.google.common.collect.ImmutableSortedSet.of, com.google.common.collect.ImmutableRangeSet.span, com.google.common.collect.Range.canonical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isPartialView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.isPartialView
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.collect.ImmutableRangeSet$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet$SerializedForm.<init>
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enclosesAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.enclosesAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Comparable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.RangeSet subRangeSet(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet.subRangeSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.RangeSet complement() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet.complement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set asDescendingSetOfRanges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet.asDescendingSetOfRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set asRanges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableRangeSet.asRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableList access$000(com.google.common.collect.ImmutableRangeSet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableRangeSet.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
