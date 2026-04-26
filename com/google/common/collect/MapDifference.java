package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapDifference.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MapDifference {

    // ========== МЕТОДЫ ==========

    public abstract boolean areEqual();

    public abstract java.util.Map entriesOnlyOnLeft();

    public abstract java.util.Map entriesOnlyOnRight();

    public abstract java.util.Map entriesInCommon();

    public abstract java.util.Map entriesDiffering();

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

}
