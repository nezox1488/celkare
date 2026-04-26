package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ImmutableTable extends com.google.common.collect.AbstractTable implements java.io.Serializable {

    // ========== МЕТОДЫ ==========

    public static java.util.stream.Collector toImmutableTable(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toImmutableTable(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Function arg2, java.util.function.BinaryOperator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableTable method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.SparseImmutableTable.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableTable method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.SingletonImmutableTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableTable copyOf(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Table.cellSet, com.google.common.collect.ImmutableTable.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableTable copyOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.ImmutableTable.builder, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ImmutableTable$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableTable$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Table$Cell cellOf(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Tables.immutableCell
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableTable() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableSet cellSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.cellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.collect.ImmutableSet createCellSet();

    final com.google.common.collect.UnmodifiableIterator cellIterator() {
        // Байткод инструкций: 5
        // Строковые константы: "should never be called"
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.Spliterator cellSpliterator() {
        // Байткод инструкций: 5
        // Строковые константы: "should never be called"
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection values() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.collect.ImmutableCollection createValues();

    final java.util.Iterator valuesIterator() {
        // Байткод инструкций: 5
        // Строковые константы: "should never be called"
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap column(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableTable.columnMap, com.google.common.collect.ImmutableMap.get, com.google.common.collect.ImmutableMap.of, com.google.common.base.MoreObjects.firstNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet columnKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable.columnMap, com.google.common.collect.ImmutableMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.ImmutableMap columnMap();

    public com.google.common.collect.ImmutableMap row(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableTable.rowMap, com.google.common.collect.ImmutableMap.get, com.google.common.collect.ImmutableMap.of, com.google.common.base.MoreObjects.firstNonNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet rowKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable.rowMap, com.google.common.collect.ImmutableMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.ImmutableMap rowMap();

    public boolean contains(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableTable.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableTable.values, com.google.common.collect.ImmutableCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void putAll(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.collect.ImmutableTable$SerializedForm createSerializedForm();

    final java.lang.Object writeReplace() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.createSerializedForm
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

    java.util.Collection createValues() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.createValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator cellIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.cellIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createCellSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.createCellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set cellSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.cellSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractTable.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractTable.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set columnKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.columnKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set rowKeySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.rowKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsColumn(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.containsColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsRow(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractTable.containsRow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.columnMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.rowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map column(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map row(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable.row
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableTable lambda$toImmutableTable$7(com.google.common.collect.ImmutableTable$CollectorState arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable$CollectorState.toTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableTable$CollectorState lambda$toImmutableTable$6(java.util.function.BinaryOperator arg0, com.google.common.collect.ImmutableTable$CollectorState arg1, com.google.common.collect.ImmutableTable$CollectorState arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableTable$CollectorState.combine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toImmutableTable$5(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Function arg2, java.util.function.BinaryOperator arg3, com.google.common.collect.ImmutableTable$CollectorState arg4, java.lang.Object arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.function.Function.apply, com.google.common.collect.ImmutableTable$CollectorState.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.google.common.collect.ImmutableTable$CollectorState lambda$toImmutableTable$4() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableTable$CollectorState.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableTable lambda$toImmutableTable$3(com.google.common.collect.ImmutableTable$Builder arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableTable$Builder lambda$toImmutableTable$2(com.google.common.collect.ImmutableTable$Builder arg0, com.google.common.collect.ImmutableTable$Builder arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable$Builder.combine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toImmutableTable$1(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Function arg2, com.google.common.collect.ImmutableTable$Builder arg3, java.lang.Object arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.function.Function.apply, com.google.common.collect.ImmutableTable$Builder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.google.common.collect.ImmutableTable$Builder lambda$toImmutableTable$0() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableTable$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableTable access$000(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableTable.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
