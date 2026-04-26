package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeRangeSet$ComplementRangesByLowerBound.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TreeRangeSet$ComplementRangesByLowerBound extends com.google.common.collect.AbstractNavigableMap {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableMap positiveRangesByLowerBound;
    private final java.util.NavigableMap positiveRangesByUpperBound;
    private final com.google.common.collect.Range complementLowerBoundWindow;

    // ========== МЕТОДЫ ==========

    TreeRangeSet$ComplementRangesByLowerBound(java.util.NavigableMap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Range.all, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TreeRangeSet$ComplementRangesByLowerBound(java.util.NavigableMap arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractNavigableMap.<init>, com.google.common.collect.TreeRangeSet$RangesByUpperBound.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.positiveRangesByLowerBound, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.positiveRangesByUpperBound, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.complementLowerBoundWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.NavigableMap subMap(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Range.isConnected, com.google.common.collect.ImmutableSortedMap.of, com.google.common.collect.Range.intersection, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.complementLowerBoundWindow, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.positiveRangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(com.google.common.collect.Cut arg0, boolean arg1, com.google.common.collect.Cut arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.range, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(com.google.common.collect.Cut arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.upTo, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(com.google.common.collect.Cut arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.downTo, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.Ordering.natural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 72
        // Вызовы методов: com.google.common.collect.Range.hasLowerBound, com.google.common.collect.Range.lowerEndpoint, com.google.common.collect.Range.lowerBoundType, java.util.NavigableMap.tailMap, java.util.NavigableMap.values и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.complementLowerBoundWindow, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.positiveRangesByUpperBound, com.google.common.collect.BoundType.CLOSED, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator descendingEntryIterator() {
        // Байткод инструкций: 98
        // Вызовы методов: com.google.common.collect.Range.hasUpperBound, com.google.common.collect.Range.upperEndpoint, com.google.common.collect.Cut.aboveAll, com.google.common.collect.Range.upperBoundType, java.util.NavigableMap.headMap и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.complementLowerBoundWindow, com.google.common.collect.BoundType.CLOSED, com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.positiveRangesByUpperBound, com.google.common.collect.Range.upperBound, com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.entryIterator, com.google.common.collect.Iterators.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.Range get(java.lang.Object arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.tailMap, java.util.NavigableMap.firstEntry, java.util.Map$Entry.getKey, com.google.common.collect.Cut.equals, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Range access$100(com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeRangeSet$ComplementRangesByLowerBound.complementLowerBoundWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
