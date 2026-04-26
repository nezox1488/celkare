package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Tables$UnmodifiableTable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Tables$UnmodifiableTable extends com.google.common.collect.ForwardingTable implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Table delegate;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Tables$UnmodifiableTable(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingTable.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Tables$UnmodifiableTable.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.google.common.collect.Table delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Tables$UnmodifiableTable.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set cellSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingTable.cellSet, java.util.Collections.unmodifiableSet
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

    public java.util.Map column(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingTable.column, java.util.Collections.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set columnKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingTable.columnKeySet, java.util.Collections.unmodifiableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map columnMap() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Tables.access$000, com.google.common.collect.ForwardingTable.columnMap, com.google.common.collect.Maps.transformValues, java.util.Collections.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(com.google.common.collect.Table arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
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

    public java.util.Map row(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingTable.row, java.util.Collections.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set rowKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingTable.rowKeySet, java.util.Collections.unmodifiableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map rowMap() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Tables.access$000, com.google.common.collect.ForwardingTable.rowMap, com.google.common.collect.Maps.transformValues, java.util.Collections.unmodifiableMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingTable.values, java.util.Collections.unmodifiableCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Tables$UnmodifiableTable.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
