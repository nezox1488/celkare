package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/AbstractNetwork.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractNetwork implements com.google.common.graph.Network {

    // ========== МЕТОДЫ ==========

    public AbstractNetwork() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.graph.Graph asGraph() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.AbstractNetwork$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int degree(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.graph.AbstractNetwork.isDirected, com.google.common.graph.AbstractNetwork.inEdges, java.util.Set.size, com.google.common.graph.AbstractNetwork.outEdges, com.google.common.math.IntMath.saturatedAdd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int inDegree(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.graph.AbstractNetwork.isDirected, com.google.common.graph.AbstractNetwork.inEdges, java.util.Set.size, com.google.common.graph.AbstractNetwork.degree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int outDegree(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.graph.AbstractNetwork.isDirected, com.google.common.graph.AbstractNetwork.outEdges, java.util.Set.size, com.google.common.graph.AbstractNetwork.degree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set adjacentEdges(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.graph.AbstractNetwork.incidentNodes, com.google.common.graph.EndpointPair.nodeU, com.google.common.graph.AbstractNetwork.incidentEdges, com.google.common.graph.EndpointPair.nodeV, com.google.common.collect.Sets.union
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "isDirected: %s, allowsParallel...", "%s, nodes: %s, edges: %s"
        // Вызовы методов: com.google.common.graph.AbstractNetwork.isDirected, java.lang.Boolean.valueOf, com.google.common.graph.AbstractNetwork.allowsParallelEdges, com.google.common.graph.AbstractNetwork.allowsSelfLoops, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map edgeIncidentNodesMap() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.graph.AbstractNetwork$2.<init>, com.google.common.graph.AbstractNetwork.edges, com.google.common.collect.Maps.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
