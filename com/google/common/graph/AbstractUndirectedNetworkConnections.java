package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/AbstractUndirectedNetworkConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractUndirectedNetworkConnections implements com.google.common.graph.NetworkConnections {

    // ========== ПОЛЯ ==========
    protected final java.util.Map incidentEdgeMap;

    // ========== МЕТОДЫ ==========

    protected AbstractUndirectedNetworkConnections(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.AbstractUndirectedNetworkConnections.incidentEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set predecessors() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set incidentEdges() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.graph.AbstractUndirectedNetworkConnections.incidentEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set inEdges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.incidentEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set outEdges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.incidentEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object oppositeNode(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.AbstractUndirectedNetworkConnections.incidentEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeInEdge(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.removeOutEdge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeOutEdge(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.remove, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.AbstractUndirectedNetworkConnections.incidentEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addInEdge(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.addOutEdge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addOutEdge(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.put, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.AbstractUndirectedNetworkConnections.incidentEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
