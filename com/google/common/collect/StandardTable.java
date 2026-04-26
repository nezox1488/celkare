package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/StandardTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class StandardTable extends com.google.common.collect.AbstractTable implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.Map backingMap;
    final com.google.common.base.Supplier factory;
    private transient java.util.Set columnKeySet;
    private transient java.util.Map rowMap;
    private transient com.google.common.collect.StandardTable$ColumnMap columnMap;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    StandardTable(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractTable.<init>
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap, com.google.common.collect.StandardTable.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractTable.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsColumn(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Maps.safeContainsKey
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsRow(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Maps.safeContainsKey
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.AbstractTable.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.AbstractTable.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.isEmpty
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map.size
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Map getOrCreate(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.get, com.google.common.base.Supplier.get, java.util.Map.put
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap, com.google.common.collect.StandardTable.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.StandardTable.getOrCreate, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.Maps.safeGet, java.util.Map.remove, java.util.Map.isEmpty
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map removeColumn(java.lang.Object arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean containsMapping(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.StandardTable.get, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeMapping(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.StandardTable.containsMapping, com.google.common.collect.StandardTable.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set cellSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractTable.cellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator cellIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardTable$CellIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator cellSpliterator() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.spliterator, com.google.common.collect.StandardTable.size, com.google.common.collect.CollectSpliterators.flatMap
        // Доступ к полям: com.google.common.collect.StandardTable.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map row(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardTable$Row.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map column(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardTable$Column.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set rowKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardTable.rowMap, java.util.Map.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set columnKeySet() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.StandardTable$ColumnKeySet.<init>
        // Доступ к полям: com.google.common.collect.StandardTable.columnKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator createColumnKeyIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardTable$ColumnKeyIterator.<init>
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

    public java.util.Map rowMap() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.StandardTable.createRowMap
        // Доступ к полям: com.google.common.collect.StandardTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map createRowMap() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.StandardTable$RowMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.StandardTable$ColumnMap.<init>
        // Доступ к полям: com.google.common.collect.StandardTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Spliterator lambda$cellSpliterator$1(java.util.Map$Entry arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getValue, java.util.Map.entrySet, java.util.Set.spliterator, com.google.common.collect.CollectSpliterators.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.Table$Cell lambda$null$0(java.util.Map$Entry arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.common.collect.Tables.immutableCell
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$300(com.google.common.collect.StandardTable arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardTable.containsMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$400(com.google.common.collect.StandardTable arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.StandardTable.removeMapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Map access$900(com.google.common.collect.StandardTable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.StandardTable.removeColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
