package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Table.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Table {

    // ========== МЕТОДЫ ==========

    public abstract boolean contains(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean containsRow(java.lang.Object arg0);

    public abstract boolean containsColumn(java.lang.Object arg0);

    public abstract boolean containsValue(java.lang.Object arg0);

    public abstract java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean isEmpty();

    public abstract int size();

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

    public abstract void clear();

    public abstract java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void putAll(com.google.common.collect.Table arg0);

    public abstract java.lang.Object remove(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.util.Map row(java.lang.Object arg0);

    public abstract java.util.Map column(java.lang.Object arg0);

    public abstract java.util.Set cellSet();

    public abstract java.util.Set rowKeySet();

    public abstract java.util.Set columnKeySet();

    public abstract java.util.Collection values();

    public abstract java.util.Map rowMap();

    public abstract java.util.Map columnMap();

}
