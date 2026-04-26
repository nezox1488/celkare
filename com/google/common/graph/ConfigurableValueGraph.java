package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ConfigurableValueGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ConfigurableValueGraph extends com.google.common.graph.AbstractValueGraph {

    // ========== ПОЛЯ ==========
    private final boolean isDirected;
    private final boolean allowsSelfLoops;
    private final com.google.common.graph.ElementOrder nodeOrder;
    protected final com.google.common.graph.MapIteratorCache nodeConnections;
    protected long edgeCount;

    // ========== МЕТОДЫ ==========

    ConfigurableValueGraph(com.google.common.graph.AbstractGraphBuilder arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.valueOf, com.google.common.base.Optional.or, java.lang.Integer.intValue, com.google.common.graph.ElementOrder.createMap, com.google.common.graph.ConfigurableValueGraph.<init>
        // Доступ к полям: com.google.common.graph.AbstractGraphBuilder.nodeOrder, com.google.common.graph.AbstractGraphBuilder.expectedNodeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ConfigurableValueGraph(com.google.common.graph.AbstractGraphBuilder arg0, java.util.Map arg1, long arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.graph.AbstractValueGraph.<init>, com.google.common.graph.ElementOrder.cast, com.google.common.graph.MapRetrievalCache.<init>, com.google.common.graph.MapIteratorCache.<init>, com.google.common.graph.Graphs.checkNonNegative
        // Доступ к полям: com.google.common.graph.AbstractGraphBuilder.directed, com.google.common.graph.ConfigurableValueGraph.isDirected, com.google.common.graph.AbstractGraphBuilder.allowsSelfLoops, com.google.common.graph.ConfigurableValueGraph.allowsSelfLoops, com.google.common.graph.AbstractGraphBuilder.nodeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set nodes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.MapIteratorCache.unmodifiableKeySet
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirected() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.isDirected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean allowsSelfLoops() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.graph.ElementOrder nodeOrder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.nodeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableValueGraph.checkedConnections, com.google.common.graph.GraphConnections.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableValueGraph.checkedConnections, com.google.common.graph.GraphConnections.predecessors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableValueGraph.checkedConnections, com.google.common.graph.GraphConnections.successors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object edgeValueOrDefault(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.graph.MapIteratorCache.get, com.google.common.graph.GraphConnections.value
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long edgeCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.edgeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected final com.google.common.graph.GraphConnections checkedConnections(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Node %s is not an element of t..."
        // Вызовы методов: com.google.common.graph.MapIteratorCache.get, com.google.common.base.Preconditions.checkNotNull, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final boolean containsNode(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.MapIteratorCache.containsKey
        // Доступ к полям: com.google.common.graph.ConfigurableValueGraph.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
