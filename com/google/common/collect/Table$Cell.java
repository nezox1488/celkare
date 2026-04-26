package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Table$Cell.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Table$Cell {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getRowKey();

    public abstract java.lang.Object getColumnKey();

    public abstract java.lang.Object getValue();

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

}
