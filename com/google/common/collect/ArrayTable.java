package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ArrayTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ArrayTable extends com.google.common.collect.AbstractTable implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.ImmutableList rowList;
    private final com.google.common.collect.ImmutableList columnList;
    private final com.google.common.collect.ImmutableMap rowKeyToIndex;
    private final com.google.common.collect.ImmutableMap columnKeyToIndex;
    private final java.lang.Object[][] array;
    private transient com.google.common.collect.ArrayTable$ColumnMap columnMap;
    private transient com.google.common.collect.ArrayTable$RowMap rowMap;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.ArrayTable create(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ArrayTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ArrayTable create(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ArrayTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ArrayTable(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: com.google.common.collect.AbstractTable.<init>, com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.ImmutableList.isEmpty, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Maps.indexMap и другие...
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList, com.google.common.collect.ArrayTable.columnList, com.google.common.collect.ArrayTable.rowKeyToIndex, com.google.common.collect.ArrayTable.columnKeyToIndex, com.google.common.collect.ArrayTable.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ArrayTable(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Table.rowKeySet, com.google.common.collect.Table.columnKeySet, com.google.common.collect.ArrayTable.<init>, com.google.common.collect.ArrayTable.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ArrayTable(com.google.common.collect.ArrayTable arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.google.common.collect.AbstractTable.<init>, com.google.common.collect.ImmutableList.size, com.google.common.collect.ArrayTable.eraseAll, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList, com.google.common.collect.ArrayTable.columnList, com.google.common.collect.ArrayTable.rowKeyToIndex, com.google.common.collect.ArrayTable.columnKeyToIndex, com.google.common.collect.ArrayTable.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableList rowKeyList() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableList columnKeyList() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ArrayTable.columnList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object method9(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.base.Preconditions.checkElementIndex
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList, com.google.common.collect.ArrayTable.columnList, com.google.common.collect.ArrayTable.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object set(int arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.base.Preconditions.checkElementIndex
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList, com.google.common.collect.ArrayTable.columnList, com.google.common.collect.ArrayTable.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[][] toArray(java.lang.Class arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.google.common.collect.ImmutableList.size, java.lang.reflect.Array.newInstance, java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList, com.google.common.collect.ArrayTable.columnList, com.google.common.collect.ArrayTable.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void eraseAll() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.google.common.collect.ArrayTable.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.ArrayTable.containsRow, com.google.common.collect.ArrayTable.containsColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableMap.containsKey
        // Доступ к полям: com.google.common.collect.ArrayTable.columnKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsRow(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableMap.containsKey
        // Доступ к полям: com.google.common.collect.ArrayTable.rowKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: com.google.common.base.Objects.equal
        // Доступ к полям: com.google.common.collect.ArrayTable.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, java.lang.Integer.intValue, com.google.common.collect.ArrayTable.at
        // Доступ к полям: com.google.common.collect.ArrayTable.rowKeyToIndex, com.google.common.collect.ArrayTable.columnKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "Row %s not in %s", "Column %s not in %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableMap.get, com.google.common.base.Preconditions.checkArgument, java.lang.Integer.intValue, com.google.common.collect.ArrayTable.set
        // Доступ к полям: com.google.common.collect.ArrayTable.rowKeyToIndex, com.google.common.collect.ArrayTable.rowList, com.google.common.collect.ArrayTable.columnKeyToIndex, com.google.common.collect.ArrayTable.columnList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object erase(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, java.lang.Integer.intValue, com.google.common.collect.ArrayTable.set
        // Доступ к полям: com.google.common.collect.ArrayTable.rowKeyToIndex, com.google.common.collect.ArrayTable.columnKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableList.size
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList, com.google.common.collect.ArrayTable.columnList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set cellSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractTable.cellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator cellIterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ArrayTable.size, com.google.common.collect.ArrayTable$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator cellSpliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ArrayTable.size, com.google.common.collect.CollectSpliterators.indexed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.Table$Cell getCell(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ArrayTable$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object getValue(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.collect.ArrayTable.at
        // Доступ к полям: com.google.common.collect.ArrayTable.columnList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map column(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableMap.get, com.google.common.collect.ImmutableMap.of, java.lang.Integer.intValue, com.google.common.collect.ArrayTable$Column.<init>
        // Доступ к полям: com.google.common.collect.ArrayTable.columnKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet columnKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.keySet
        // Доступ к полям: com.google.common.collect.ArrayTable.columnKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.ArrayTable$ColumnMap.<init>
        // Доступ к полям: com.google.common.collect.ArrayTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map row(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableMap.get, com.google.common.collect.ImmutableMap.of, java.lang.Integer.intValue, com.google.common.collect.ArrayTable$Row.<init>
        // Доступ к полям: com.google.common.collect.ArrayTable.rowKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet rowKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.keySet
        // Доступ к полям: com.google.common.collect.ArrayTable.rowKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.ArrayTable$RowMap.<init>
        // Доступ к полям: com.google.common.collect.ArrayTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator valuesIterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ArrayTable.size, com.google.common.collect.ArrayTable$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator valuesSpliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ArrayTable.size, com.google.common.collect.CollectSpliterators.indexed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractTable.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractTable.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set columnKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ArrayTable.columnKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set rowKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ArrayTable.rowKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Table$Cell access$000(com.google.common.collect.ArrayTable arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ArrayTable.getCell
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableList access$100(com.google.common.collect.ArrayTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ArrayTable.columnList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableList access$200(com.google.common.collect.ArrayTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ArrayTable.rowList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMap access$300(com.google.common.collect.ArrayTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ArrayTable.rowKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMap access$600(com.google.common.collect.ArrayTable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ArrayTable.columnKeyToIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$800(com.google.common.collect.ArrayTable arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ArrayTable.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
