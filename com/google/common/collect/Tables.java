package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Tables.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Tables {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.Function UNMODIFIABLE_WRAPPER;

    // ========== МЕТОДЫ ==========

    private Tables() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.stream.Collector toTable(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Function arg2, java.util.function.Supplier arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Tables.toTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toTable(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Function arg2, java.util.function.BinaryOperator arg3, java.util.function.Supplier arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void merge(com.google.common.collect.Table arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.util.function.BinaryOperator arg4) {
        // Байткод инструкций: 40
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Table.get, com.google.common.collect.Table.put, java.util.function.BinaryOperator.apply, com.google.common.collect.Table.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.collect.Table$Cell immutableCell(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Tables$ImmutableCell.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Table transpose(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Tables$TransposeTable.<init>
        // Доступ к полям: com.google.common.collect.Tables$TransposeTable.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Table newCustomTable(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.isEmpty, com.google.common.base.Preconditions.checkArgument, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.StandardTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Table transformValues(com.google.common.collect.Table arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Tables$TransformedTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Table unmodifiableTable(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Tables$UnmodifiableTable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.RowSortedTable unmodifiableRowSortedTable(com.google.common.collect.RowSortedTable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Tables$UnmodifiableRowSortedMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.base.Function unmodifiableWrapper() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Tables.UNMODIFIABLE_WRAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean equalsImpl(com.google.common.collect.Table arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Table.cellSet, java.util.Set.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.google.common.collect.Table lambda$toTable$2(java.util.function.BinaryOperator arg0, com.google.common.collect.Table arg1, com.google.common.collect.Table arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.Table.cellSet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Table$Cell.getRowKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toTable$1(java.util.function.Function arg0, java.util.function.Function arg1, java.util.function.Function arg2, java.util.function.BinaryOperator arg3, com.google.common.collect.Table arg4, java.lang.Object arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.function.Function.apply, com.google.common.collect.Tables.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object lambda$toTable$0(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Conflicting values ", " and "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.Tables.unmodifiableWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
