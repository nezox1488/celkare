package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ImmutableNetwork.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ImmutableNetwork extends com.google.common.graph.ConfigurableNetwork {

    // ========== МЕТОДЫ ==========

    private ImmutableNetwork(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.NetworkBuilder.from, com.google.common.graph.ImmutableNetwork.getNodeConnections, com.google.common.graph.ImmutableNetwork.getEdgeToReferenceNode, com.google.common.graph.ConfigurableNetwork.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.graph.ImmutableNetwork copyOf(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.ImmutableNetwork.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.ImmutableNetwork copyOf(com.google.common.graph.ImmutableNetwork arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.ImmutableGraph asGraph() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.asGraph, com.google.common.graph.ImmutableNetwork$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map getNodeConnections(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, com.google.common.graph.Network.nodes, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map getEdgeToReferenceNode(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, com.google.common.graph.Network.edges, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.graph.NetworkConnections connectionsOf(com.google.common.graph.Network arg0, java.lang.Object arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: com.google.common.graph.Network.isDirected, com.google.common.graph.Network.inEdges, com.google.common.graph.ImmutableNetwork.sourceNodeFn, com.google.common.collect.Maps.asMap, com.google.common.graph.Network.outEdges и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.base.Function sourceNodeFn(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ImmutableNetwork$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.base.Function targetNodeFn(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ImmutableNetwork$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.base.Function adjacentNodeFn(com.google.common.graph.Network arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.ImmutableNetwork$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.successors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.predecessors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set outEdges(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.outEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set inEdges(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.inEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set edgesConnecting(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.edgesConnecting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.EndpointPair incidentNodes(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.incidentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set incidentEdges(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.incidentEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.ElementOrder edgeOrder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.edgeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.ElementOrder nodeOrder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.nodeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean allowsSelfLoops() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean allowsParallelEdges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.allowsParallelEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDirected() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.isDirected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set edges() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.edges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set nodes() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.Graph asGraph() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.ImmutableNetwork.asGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
