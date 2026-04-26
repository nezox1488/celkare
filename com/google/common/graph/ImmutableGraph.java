package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ImmutableGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ImmutableGraph extends com.google.common.graph.ForwardingGraph {

    // ========== МЕТОДЫ ==========

    ImmutableGraph() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ForwardingGraph.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.graph.ImmutableGraph copyOf(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.graph.GraphBuilder.from, com.google.common.graph.ImmutableGraph.getNodeConnections, com.google.common.graph.Graph.edges, java.util.Set.size, com.google.common.graph.ImmutableGraph$ValueBackedImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.ImmutableGraph copyOf(com.google.common.graph.ImmutableGraph arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableMap getNodeConnections(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, com.google.common.graph.Graph.nodes, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.graph.GraphConnections connectionsOf(com.google.common.graph.Graph arg0, java.lang.Object arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Functions.constant, com.google.common.graph.Graph.isDirected, com.google.common.graph.Graph.predecessors, com.google.common.graph.Graph.successors, com.google.common.collect.Maps.asMap
        // Доступ к полям: com.google.common.graph.GraphConstants$Presence.EDGE_EXISTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int outDegree(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.outDegree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int inDegree(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.inDegree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int degree(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.degree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set successors(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.successors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.predecessors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ForwardingGraph.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.ElementOrder nodeOrder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ForwardingGraph.nodeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean allowsSelfLoops() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ForwardingGraph.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDirected() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ForwardingGraph.isDirected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set edges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ForwardingGraph.edges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set nodes() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ForwardingGraph.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
