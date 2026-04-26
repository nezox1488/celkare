package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/AbstractDirectedNetworkConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractDirectedNetworkConnections implements com.google.common.graph.NetworkConnections {

    // ========== ПОЛЯ ==========
    protected final java.util.Map inEdgeMap;
    protected final java.util.Map outEdgeMap;
    private int selfLoopCount;

    // ========== МЕТОДЫ ==========

    protected AbstractDirectedNetworkConnections(java.util.Map arg0, java.util.Map arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.Graphs.checkNonNegative, java.util.Map.size, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.inEdgeMap, com.google.common.graph.AbstractDirectedNetworkConnections.outEdgeMap, com.google.common.graph.AbstractDirectedNetworkConnections.selfLoopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set adjacentNodes() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections.predecessors, com.google.common.graph.AbstractDirectedNetworkConnections.successors, com.google.common.collect.Sets.union
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set incidentEdges() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set inEdges() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.inEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set outEdges() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object oppositeNode(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeInEdge(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.graph.Graphs.checkNonNegative, java.util.Map.remove, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.selfLoopCount, com.google.common.graph.AbstractDirectedNetworkConnections.inEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeOutEdge(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.remove, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addInEdge(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.graph.Graphs.checkPositive, java.util.Map.put, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.selfLoopCount, com.google.common.graph.AbstractDirectedNetworkConnections.inEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addOutEdge(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.put, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$000(com.google.common.graph.AbstractDirectedNetworkConnections arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.AbstractDirectedNetworkConnections.selfLoopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
