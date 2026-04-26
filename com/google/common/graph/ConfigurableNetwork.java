package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ConfigurableNetwork.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ConfigurableNetwork extends com.google.common.graph.AbstractNetwork {

    // ========== ПОЛЯ ==========
    private final boolean isDirected;
    private final boolean allowsParallelEdges;
    private final boolean allowsSelfLoops;
    private final com.google.common.graph.ElementOrder nodeOrder;
    private final com.google.common.graph.ElementOrder edgeOrder;
    protected final com.google.common.graph.MapIteratorCache nodeConnections;
    protected final com.google.common.graph.MapIteratorCache edgeToReferenceNode;

    // ========== МЕТОДЫ ==========

    ConfigurableNetwork(com.google.common.graph.NetworkBuilder arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Integer.valueOf, com.google.common.base.Optional.or, java.lang.Integer.intValue, com.google.common.graph.ElementOrder.createMap, com.google.common.graph.ConfigurableNetwork.<init>
        // Доступ к полям: com.google.common.graph.NetworkBuilder.nodeOrder, com.google.common.graph.NetworkBuilder.expectedNodeCount, com.google.common.graph.NetworkBuilder.edgeOrder, com.google.common.graph.NetworkBuilder.expectedEdgeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ConfigurableNetwork(com.google.common.graph.NetworkBuilder arg0, java.util.Map arg1, java.util.Map arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: com.google.common.graph.AbstractNetwork.<init>, com.google.common.graph.ElementOrder.cast, com.google.common.graph.MapRetrievalCache.<init>, com.google.common.graph.MapIteratorCache.<init>
        // Доступ к полям: com.google.common.graph.NetworkBuilder.directed, com.google.common.graph.ConfigurableNetwork.isDirected, com.google.common.graph.NetworkBuilder.allowsParallelEdges, com.google.common.graph.ConfigurableNetwork.allowsParallelEdges, com.google.common.graph.NetworkBuilder.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set nodes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.MapIteratorCache.unmodifiableKeySet
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set edges() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.MapIteratorCache.unmodifiableKeySet
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.edgeToReferenceNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirected() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.isDirected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean allowsParallelEdges() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.allowsParallelEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean allowsSelfLoops() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.graph.ElementOrder nodeOrder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.nodeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.ElementOrder edgeOrder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.edgeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set incidentEdges(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedConnections, com.google.common.graph.NetworkConnections.incidentEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.EndpointPair incidentNodes(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedReferenceNode, com.google.common.graph.MapIteratorCache.get, com.google.common.graph.NetworkConnections.oppositeNode, com.google.common.graph.EndpointPair.of
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedConnections, com.google.common.graph.NetworkConnections.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set edgesConnecting(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Node %s is not an element of t..."
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedConnections, com.google.common.collect.ImmutableSet.of, com.google.common.graph.ConfigurableNetwork.containsNode, com.google.common.base.Preconditions.checkArgument, com.google.common.graph.NetworkConnections.edgesConnecting
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set inEdges(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedConnections, com.google.common.graph.NetworkConnections.inEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set outEdges(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedConnections, com.google.common.graph.NetworkConnections.outEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedConnections, com.google.common.graph.NetworkConnections.predecessors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.checkedConnections, com.google.common.graph.NetworkConnections.successors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final com.google.common.graph.NetworkConnections checkedConnections(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Node %s is not an element of t..."
        // Вызовы методов: com.google.common.graph.MapIteratorCache.get, com.google.common.base.Preconditions.checkNotNull, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.Object checkedReferenceNode(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Edge %s is not an element of t..."
        // Вызовы методов: com.google.common.graph.MapIteratorCache.get, com.google.common.base.Preconditions.checkNotNull, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.edgeToReferenceNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final boolean containsNode(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.MapIteratorCache.containsKey
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final boolean containsEdge(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.MapIteratorCache.containsKey
        // Доступ к полям: com.google.common.graph.ConfigurableNetwork.edgeToReferenceNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
