package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeRangeSet$RangesByUpperBound.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TreeRangeSet$RangesByUpperBound extends com.google.common.collect.AbstractNavigableMap {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableMap rangesByLowerBound;
    private final com.google.common.collect.Range upperBoundWindow;

    // ========== МЕТОДЫ ==========

    TreeRangeSet$RangesByUpperBound(java.util.NavigableMap arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractNavigableMap.<init>, com.google.common.collect.Range.all
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound, com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TreeRangeSet$RangesByUpperBound(java.util.NavigableMap arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractNavigableMap.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound, com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.NavigableMap subMap(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Range.isConnected, com.google.common.collect.Range.intersection, com.google.common.collect.TreeRangeSet$RangesByUpperBound.<init>, com.google.common.collect.ImmutableSortedMap.of
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow, com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(com.google.common.collect.Cut arg0, boolean arg1, com.google.common.collect.Cut arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.range, com.google.common.collect.TreeRangeSet$RangesByUpperBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(com.google.common.collect.Cut arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.upTo, com.google.common.collect.TreeRangeSet$RangesByUpperBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(com.google.common.collect.Cut arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.downTo, com.google.common.collect.TreeRangeSet$RangesByUpperBound.subMap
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

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.TreeRangeSet$RangesByUpperBound.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Range get(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.collect.Range.contains, java.util.NavigableMap.lowerEntry, java.util.Map$Entry.getValue, com.google.common.collect.Cut.equals
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow, com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.collect.Range.hasLowerBound, java.util.NavigableMap.values, java.util.Collection.iterator, com.google.common.collect.Range.lowerEndpoint, java.util.NavigableMap.lowerEntry и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow, com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator descendingEntryIterator() {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.common.collect.Range.hasUpperBound, com.google.common.collect.Range.upperEndpoint, java.util.NavigableMap.headMap, java.util.NavigableMap.descendingMap, java.util.NavigableMap.values
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow, com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Range.all, com.google.common.collect.Range.equals, java.util.NavigableMap.size, com.google.common.collect.TreeRangeSet$RangesByUpperBound.entryIterator, com.google.common.collect.Iterators.size
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow, com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Range.all, com.google.common.collect.Range.equals, java.util.NavigableMap.isEmpty, com.google.common.collect.TreeRangeSet$RangesByUpperBound.entryIterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow, com.google.common.collect.TreeRangeSet$RangesByUpperBound.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet$RangesByUpperBound.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet$RangesByUpperBound.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet$RangesByUpperBound.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.TreeRangeSet$RangesByUpperBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Range access$000(com.google.common.collect.TreeRangeSet$RangesByUpperBound arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeRangeSet$RangesByUpperBound.upperBoundWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
