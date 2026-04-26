package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/GraphConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface GraphConnections {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Set adjacentNodes();

    public abstract java.util.Set predecessors();

    public abstract java.util.Set successors();

    public abstract java.lang.Object value(java.lang.Object arg0);

    public abstract void removePredecessor(java.lang.Object arg0);

    public abstract java.lang.Object removeSuccessor(java.lang.Object arg0);

    public abstract void addPredecessor(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.lang.Object addSuccessor(java.lang.Object arg0, java.lang.Object arg1);

}
