package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ValueGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ValueGraph implements com.google.common.graph.Graph {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object edgeValue(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.lang.Object edgeValueOrDefault(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

}
