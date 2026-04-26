package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeBasedTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TreeBasedTable extends com.google.common.collect.StandardRowSortedTable {

    // ========== ПОЛЯ ==========
    private final java.util.Comparator columnComparator;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.TreeBasedTable create() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.TreeBasedTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeBasedTable create(java.util.Comparator arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.TreeBasedTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeBasedTable create(com.google.common.collect.TreeBasedTable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.TreeBasedTable.rowComparator, com.google.common.collect.TreeBasedTable.columnComparator, com.google.common.collect.TreeBasedTable.<init>, com.google.common.collect.TreeBasedTable.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TreeBasedTable(java.util.Comparator arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.TreeMap.<init>, com.google.common.collect.TreeBasedTable$Factory.<init>, com.google.common.collect.StandardRowSortedTable.<init>
        // Доступ к полям: com.google.common.collect.TreeBasedTable.columnComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator rowComparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeBasedTable.rowKeySet, java.util.SortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator columnComparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeBasedTable.columnComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap row(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet rowKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.rowKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap rowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator createColumnKeyIterator() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.TreeBasedTable.columnComparator, java.util.Map.values, com.google.common.collect.TreeBasedTable$1.<init>, com.google.common.collect.Iterables.transform, com.google.common.collect.Iterators.mergeSorted
        // Доступ к полям: com.google.common.collect.TreeBasedTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeBasedTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set rowKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeBasedTable.rowKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map row(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeBasedTable.row
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set columnKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.columnKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map column(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set cellSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.cellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsRow(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.containsRow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsColumn(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.containsColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardRowSortedTable.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
