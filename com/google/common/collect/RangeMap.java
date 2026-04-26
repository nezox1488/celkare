package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RangeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface RangeMap {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(java.lang.Comparable arg0);

    public abstract java.util.Map$Entry getEntry(java.lang.Comparable arg0);

    public abstract com.google.common.collect.Range span();

    public abstract void put(com.google.common.collect.Range arg0, java.lang.Object arg1);

    public abstract void putAll(com.google.common.collect.RangeMap arg0);

    public abstract void clear();

    public abstract void remove(com.google.common.collect.Range arg0);

    public abstract java.util.Map asMapOfRanges();

    public abstract java.util.Map asDescendingMapOfRanges();

    public abstract com.google.common.collect.RangeMap subRangeMap(com.google.common.collect.Range arg0);

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

    public abstract java.lang.String toString();

}
