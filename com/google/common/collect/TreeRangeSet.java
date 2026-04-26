package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeRangeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TreeRangeSet extends com.google.common.collect.AbstractRangeSet implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.NavigableMap rangesByLowerBound;
    private transient java.util.Set asRanges;
    private transient java.util.Set asDescendingSetOfRanges;
    private transient com.google.common.collect.RangeSet complement;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.TreeRangeSet create() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.TreeMap.<init>, com.google.common.collect.TreeRangeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeRangeSet create(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.TreeRangeSet.create, com.google.common.collect.TreeRangeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeRangeSet create(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.TreeRangeSet.create, com.google.common.collect.TreeRangeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private TreeRangeSet(java.util.NavigableMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set asRanges() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.NavigableMap.values, com.google.common.collect.TreeRangeSet$AsRanges.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet.asRanges, com.google.common.collect.TreeRangeSet.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set asDescendingSetOfRanges() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.NavigableMap.descendingMap, java.util.NavigableMap.values, com.google.common.collect.TreeRangeSet$AsRanges.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet.asDescendingSetOfRanges, com.google.common.collect.TreeRangeSet.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range rangeContaining(java.lang.Comparable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Cut.belowValue, java.util.NavigableMap.floorEntry, java.util.Map$Entry.getValue, com.google.common.collect.Range.contains
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean intersects(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.NavigableMap.ceilingEntry, java.util.Map$Entry.getValue, com.google.common.collect.Range.isConnected, com.google.common.collect.Range.intersection и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound, com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean encloses(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.NavigableMap.floorEntry, java.util.Map$Entry.getValue, com.google.common.collect.Range.encloses
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound, com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.google.common.collect.Range rangeEnclosing(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.NavigableMap.floorEntry, java.util.Map$Entry.getValue, com.google.common.collect.Range.encloses
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound, com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range span() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.NavigableMap.firstEntry, java.util.NavigableMap.lastEntry, java.util.NoSuchElementException.<init>, java.util.Map$Entry.getValue, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Range.isEmpty, java.util.NavigableMap.lowerEntry, java.util.Map$Entry.getValue, com.google.common.collect.Cut.compareTo и другие...
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound, com.google.common.collect.TreeRangeSet.rangesByLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Range.isEmpty, java.util.NavigableMap.lowerEntry, java.util.Map$Entry.getValue, com.google.common.collect.Cut.compareTo и другие...
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound, com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void replaceRangeWithSameLowerBound(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Range.isEmpty, java.util.NavigableMap.remove, java.util.NavigableMap.put
        // Доступ к полям: com.google.common.collect.TreeRangeSet.rangesByLowerBound, com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.RangeSet complement() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.TreeRangeSet$Complement.<init>
        // Доступ к полям: com.google.common.collect.TreeRangeSet.complement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.RangeSet subRangeSet(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Range.all, com.google.common.collect.Range.equals, com.google.common.collect.TreeRangeSet$SubRangeSet.<init>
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

    public void removeAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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

    public boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Comparable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    TreeRangeSet(java.util.NavigableMap arg0, com.google.common.collect.TreeRangeSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.Range access$600(com.google.common.collect.TreeRangeSet arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeRangeSet.rangeEnclosing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
