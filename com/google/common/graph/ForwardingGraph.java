package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ForwardingGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ForwardingGraph extends com.google.common.graph.AbstractGraph {

    // ========== МЕТОДЫ ==========

    ForwardingGraph() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.AbstractGraph.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.google.common.graph.Graph delegate();

    public java.util.Set nodes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set edges() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.edges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirected() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.isDirected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean allowsSelfLoops() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.graph.ElementOrder nodeOrder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.nodeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.predecessors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.successors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int degree(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.degree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int inDegree(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.inDegree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int outDegree(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ForwardingGraph.delegate, com.google.common.graph.Graph.outDegree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
