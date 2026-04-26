package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableTable$SerializedForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ImmutableTable$SerializedForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] rowKeys;
    private final java.lang.Object[] columnKeys;
    private final java.lang.Object[] cellValues;
    private final int[] cellRowIndices;
    private final int[] cellColumnIndices;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    private ImmutableTable$SerializedForm(java.lang.Object[] arg0, java.lang.Object[] arg1, java.lang.Object[] arg2, int[] arg3, int[] arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.ImmutableTable$SerializedForm.rowKeys, com.google.common.collect.ImmutableTable$SerializedForm.columnKeys, com.google.common.collect.ImmutableTable$SerializedForm.cellValues, com.google.common.collect.ImmutableTable$SerializedForm.cellRowIndices, com.google.common.collect.ImmutableTable$SerializedForm.cellColumnIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.ImmutableTable$SerializedForm create(com.google.common.collect.ImmutableTable arg0, int[] arg1, int[] arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableTable.rowKeySet, com.google.common.collect.ImmutableSet.toArray, com.google.common.collect.ImmutableTable.columnKeySet, com.google.common.collect.ImmutableTable.values, com.google.common.collect.ImmutableCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 77
        // Вызовы методов: com.google.common.collect.ImmutableTable.of, com.google.common.collect.ImmutableList$Builder.<init>, com.google.common.collect.ImmutableTable.cellOf, com.google.common.collect.ImmutableList$Builder.add, com.google.common.collect.ImmutableList$Builder.build и другие...
        // Доступ к полям: com.google.common.collect.ImmutableTable$SerializedForm.cellValues, com.google.common.collect.ImmutableTable$SerializedForm.rowKeys, com.google.common.collect.ImmutableTable$SerializedForm.columnKeys, com.google.common.collect.ImmutableTable$SerializedForm.cellRowIndices, com.google.common.collect.ImmutableTable$SerializedForm.cellColumnIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
