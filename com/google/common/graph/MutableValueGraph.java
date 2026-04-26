package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/MutableValueGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MutableValueGraph implements com.google.common.graph.ValueGraph {

    // ========== МЕТОДЫ ==========

    public abstract boolean addNode(java.lang.Object arg0);

    public abstract java.lang.Object putEdgeValue(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract boolean removeNode(java.lang.Object arg0);

    public abstract java.lang.Object removeEdge(java.lang.Object arg0, java.lang.Object arg1);

}
