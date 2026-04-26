package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/Graph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Graph {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Set nodes();

    public abstract java.util.Set edges();

    public abstract boolean isDirected();

    public abstract boolean allowsSelfLoops();

    public abstract com.google.common.graph.ElementOrder nodeOrder();

    public abstract java.util.Set adjacentNodes(java.lang.Object arg0);

    public abstract java.util.Set predecessors(java.lang.Object arg0);

    public abstract java.util.Set successors(java.lang.Object arg0);

    public abstract int degree(java.lang.Object arg0);

    public abstract int inDegree(java.lang.Object arg0);

    public abstract int outDegree(java.lang.Object arg0);

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

}
