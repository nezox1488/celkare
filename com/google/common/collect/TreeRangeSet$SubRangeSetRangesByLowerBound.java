package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeRangeSet$SubRangeSetRangesByLowerBound.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TreeRangeSet$SubRangeSetRangesByLowerBound extends com.google.common.collect.AbstractNavigableMap {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.Range lowerBoundWindow;
    private final com.google.common.collect.Range restriction;
    private final java.util.NavigableMap rangesByLowerBound;
    private final java.util.NavigableMap rangesByUpperBound;

    // ========== МЕТОДЫ ==========

    private TreeRangeSet$SubRangeSetRangesByLowerBound(com.google.common.collect.Range arg0, com.google.common.collect.Range arg1, java.util.NavigableMap arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.AbstractNavigableMap.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.TreeRangeSet$RangesByUpperBound.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.lowerBoundWindow, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.restriction, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.rangesByLowerBound, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.rangesByUpperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.NavigableMap subMap(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Range.isConnected, com.google.common.collect.ImmutableSortedMap.of, com.google.common.collect.Range.intersection, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.lowerBoundWindow, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.restriction, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(com.google.common.collect.Cut arg0, boolean arg1, com.google.common.collect.Cut arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.range, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(com.google.common.collect.Cut arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.upTo, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(com.google.common.collect.Cut arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.downTo, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.subMap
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
        // Вызовы методов: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Range get(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.google.common.collect.Range.contains, com.google.common.collect.Cut.compareTo, com.google.common.collect.Cut.equals, java.util.NavigableMap.floorEntry, com.google.common.collect.Maps.valueOrNull и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.lowerBoundWindow, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.restriction, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 77
        // Вызовы методов: com.google.common.collect.Range.isEmpty, com.google.common.collect.Iterators.emptyIterator, com.google.common.collect.Cut.isLessThan, java.util.NavigableMap.tailMap, java.util.NavigableMap.values и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.restriction, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.lowerBoundWindow, com.google.common.collect.Range.upperBound, com.google.common.collect.Range.lowerBound, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.rangesByUpperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator descendingEntryIterator() {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.collect.Range.isEmpty, com.google.common.collect.Iterators.emptyIterator, com.google.common.collect.Ordering.natural, com.google.common.collect.Cut.belowValue, com.google.common.collect.Ordering.min
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.restriction, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.lowerBoundWindow, com.google.common.collect.Range.upperBound, com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.rangesByLowerBound, com.google.common.collect.BoundType.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.entryIterator, com.google.common.collect.Iterators.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Range access$300(com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.restriction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Range access$400(com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.lowerBoundWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TreeRangeSet$SubRangeSetRangesByLowerBound(com.google.common.collect.Range arg0, com.google.common.collect.Range arg1, java.util.NavigableMap arg2, com.google.common.collect.TreeRangeSet$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeRangeSet$SubRangeSetRangesByLowerBound.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
