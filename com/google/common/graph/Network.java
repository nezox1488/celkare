package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/Network.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Network {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Set nodes();

    public abstract java.util.Set edges();

    public abstract com.google.common.graph.Graph asGraph();

    public abstract boolean isDirected();

    public abstract boolean allowsParallelEdges();

    public abstract boolean allowsSelfLoops();

    public abstract com.google.common.graph.ElementOrder nodeOrder();

    public abstract com.google.common.graph.ElementOrder edgeOrder();

    public abstract java.util.Set adjacentNodes(java.lang.Object arg0);

    public abstract java.util.Set predecessors(java.lang.Object arg0);

    public abstract java.util.Set successors(java.lang.Object arg0);

    public abstract java.util.Set incidentEdges(java.lang.Object arg0);

    public abstract java.util.Set inEdges(java.lang.Object arg0);

    public abstract java.util.Set outEdges(java.lang.Object arg0);

    public abstract int degree(java.lang.Object arg0);

    public abstract int inDegree(java.lang.Object arg0);

    public abstract int outDegree(java.lang.Object arg0);

    public abstract com.google.common.graph.EndpointPair incidentNodes(java.lang.Object arg0);

    public abstract java.util.Set adjacentEdges(java.lang.Object arg0);

    public abstract java.util.Set edgesConnecting(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

}
