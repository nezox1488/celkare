package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeBasedTable$TreeRow.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class TreeBasedTable$TreeRow extends com.google.common.collect.StandardTable$Row implements java.util.SortedMap {

    // ========== ПОЛЯ ==========
    final java.lang.Object lowerBound;
    final java.lang.Object upperBound;
    transient java.util.SortedMap wholeRow;
    final com.google.common.collect.TreeBasedTable this$0;

    // ========== МЕТОДЫ ==========

    TreeBasedTable$TreeRow(com.google.common.collect.TreeBasedTable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TreeBasedTable$TreeRow(com.google.common.collect.TreeBasedTable arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.StandardTable$Row.<init>, com.google.common.collect.TreeBasedTable$TreeRow.compare, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.this$0, com.google.common.collect.TreeBasedTable$TreeRow.lowerBound, com.google.common.collect.TreeBasedTable$TreeRow.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.SortedSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$SortedKeySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeBasedTable.columnComparator
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.comparator, java.util.Comparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean rangeContains(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.compare
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.lowerBound, com.google.common.collect.TreeBasedTable$TreeRow.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.TreeBasedTable$TreeRow.rangeContains, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeBasedTable$TreeRow.<init>
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.this$0, com.google.common.collect.TreeBasedTable$TreeRow.rowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.TreeBasedTable$TreeRow.rangeContains, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeBasedTable$TreeRow.<init>
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.this$0, com.google.common.collect.TreeBasedTable$TreeRow.rowKey, com.google.common.collect.TreeBasedTable$TreeRow.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.TreeBasedTable$TreeRow.rangeContains, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeBasedTable$TreeRow.<init>
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.this$0, com.google.common.collect.TreeBasedTable$TreeRow.rowKey, com.google.common.collect.TreeBasedTable$TreeRow.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.backingRowMap, java.util.NoSuchElementException.<init>, java.util.SortedMap.firstKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.backingRowMap, java.util.NoSuchElementException.<init>, java.util.SortedMap.lastKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.SortedMap wholeRow() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.SortedMap.isEmpty, java.util.Map.containsKey, java.util.Map.get
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.wholeRow, com.google.common.collect.TreeBasedTable$TreeRow.this$0, com.google.common.collect.TreeBasedTable.backingMap, com.google.common.collect.TreeBasedTable$TreeRow.rowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.SortedMap backingRowMap() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardTable$Row.backingRowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.SortedMap computeBackingRowMap() {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.wholeRow, java.util.SortedMap.tailMap, java.util.SortedMap.headMap
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.lowerBound, com.google.common.collect.TreeBasedTable$TreeRow.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void maintainEmptyInvariant() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.wholeRow, java.util.SortedMap.isEmpty, java.util.Map.remove
        // Доступ к полям: com.google.common.collect.TreeBasedTable$TreeRow.wholeRow, com.google.common.collect.TreeBasedTable$TreeRow.this$0, com.google.common.collect.TreeBasedTable.backingMap, com.google.common.collect.TreeBasedTable$TreeRow.rowKey, com.google.common.collect.TreeBasedTable$TreeRow.backingRowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.rangeContains, com.google.common.collect.StandardTable$Row.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.TreeBasedTable$TreeRow.rangeContains, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.StandardTable$Row.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map computeBackingRowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.computeBackingRowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map backingRowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.backingRowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeBasedTable$TreeRow.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
