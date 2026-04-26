package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractTable implements com.google.common.collect.Table {

    // ========== ПОЛЯ ==========
    private transient java.util.Set cellSet;
    private transient java.util.Collection values;

    // ========== МЕТОДЫ ==========

    AbstractTable() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsRow(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractTable.rowMap, com.google.common.collect.Maps.safeContainsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractTable.columnMap, com.google.common.collect.Maps.safeContainsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set rowKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.rowMap, java.util.Map.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set columnKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.columnMap, java.util.Map.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.AbstractTable.rowMap, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractTable.rowMap, com.google.common.collect.Maps.safeGet, com.google.common.collect.Maps.safeContainsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.AbstractTable.rowMap, com.google.common.collect.Maps.safeGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractTable.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractTable.cellSet, java.util.Set.iterator, com.google.common.collect.Iterators.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.AbstractTable.rowMap, com.google.common.collect.Maps.safeGet, com.google.common.collect.Maps.safeRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.AbstractTable.row, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.Table.cellSet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Table$Cell.getRowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set cellSet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractTable.createCellSet
        // Доступ к полям: com.google.common.collect.AbstractTable.cellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createCellSet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractTable$CellSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Iterator cellIterator();

    abstract java.util.Spliterator cellSpliterator();

    public java.util.Collection values() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractTable.createValues
        // Доступ к полям: com.google.common.collect.AbstractTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractTable$Values.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator valuesIterator() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.AbstractTable.cellSet, java.util.Set.iterator, com.google.common.collect.AbstractTable$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator valuesSpliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractTable.cellSpliterator, com.google.common.collect.CollectSpliterators.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Tables.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.cellSet, java.util.Set.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.rowMap, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
