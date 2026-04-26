package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeRangeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class TreeRangeMap implements com.google.common.collect.RangeMap {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableMap entriesByLowerBound;
    private static final com.google.common.collect.RangeMap EMPTY_SUB_RANGE_MAP;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.TreeRangeMap create() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private TreeRangeMap() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Maps.newTreeMap
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Comparable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.TreeRangeMap.getEntry, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry getEntry(java.lang.Comparable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Cut.belowValue, java.util.NavigableMap.floorEntry, java.util.Map$Entry.getValue, com.google.common.collect.TreeRangeMap$RangeMapEntry.contains
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(com.google.common.collect.Range arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Range.isEmpty, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.TreeRangeMap.remove, com.google.common.collect.TreeRangeMap$RangeMapEntry.<init>, java.util.NavigableMap.put
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound, com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(com.google.common.collect.RangeMap arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.RangeMap.asMapOfRanges, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableMap.clear
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.Range span() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.NavigableMap.firstEntry, java.util.NavigableMap.lastEntry, java.util.NoSuchElementException.<init>, java.util.Map$Entry.getValue, com.google.common.collect.TreeRangeMap$RangeMapEntry.getKey
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void putRangeMapEntry(com.google.common.collect.Cut arg0, com.google.common.collect.Cut arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.TreeRangeMap$RangeMapEntry.<init>, java.util.NavigableMap.put
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: com.google.common.collect.Range.isEmpty, java.util.NavigableMap.lowerEntry, java.util.Map$Entry.getValue, com.google.common.collect.TreeRangeMap$RangeMapEntry.getUpperBound, com.google.common.collect.Cut.compareTo и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map asMapOfRanges() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.NavigableMap.values, com.google.common.collect.TreeRangeMap$AsMapOfRanges.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asDescendingMapOfRanges() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableMap.descendingMap, java.util.NavigableMap.values, com.google.common.collect.TreeRangeMap$AsMapOfRanges.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.RangeMap subRangeMap(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Range.all, com.google.common.collect.Range.equals, com.google.common.collect.TreeRangeMap$SubRangeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.RangeMap emptySubRangeMap() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.TreeRangeMap.EMPTY_SUB_RANGE_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.TreeRangeMap.asMapOfRanges, com.google.common.collect.RangeMap.asMapOfRanges, java.util.Map.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeMap.asMapOfRanges, java.util.Map.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.values, java.lang.Object.toString
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.NavigableMap access$000(com.google.common.collect.TreeRangeMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeRangeMap.entriesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RangeMap access$100(com.google.common.collect.TreeRangeMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeRangeMap.emptySubRangeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
