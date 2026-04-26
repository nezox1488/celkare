package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/NetworkConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface NetworkConnections {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Set adjacentNodes();

    public abstract java.util.Set predecessors();

    public abstract java.util.Set successors();

    public abstract java.util.Set incidentEdges();

    public abstract java.util.Set inEdges();

    public abstract java.util.Set outEdges();

    public abstract java.util.Set edgesConnecting(java.lang.Object arg0);

    public abstract java.lang.Object oppositeNode(java.lang.Object arg0);

    public abstract java.lang.Object removeInEdge(java.lang.Object arg0, boolean arg1);

    public abstract java.lang.Object removeOutEdge(java.lang.Object arg0);

    public abstract void addInEdge(java.lang.Object arg0, java.lang.Object arg1, boolean arg2);

    public abstract void addOutEdge(java.lang.Object arg0, java.lang.Object arg1);

}
