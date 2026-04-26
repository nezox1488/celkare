package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ConfigurableMutableValueGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ConfigurableMutableValueGraph extends com.google.common.graph.ConfigurableValueGraph implements com.google.common.graph.MutableValueGraph {

    // ========== МЕТОДЫ ==========

    ConfigurableMutableValueGraph(com.google.common.graph.AbstractGraphBuilder arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableValueGraph.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addNode(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "node"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.ConfigurableMutableValueGraph.containsNode, com.google.common.graph.ConfigurableMutableValueGraph.addNodeInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.google.common.graph.GraphConnections addNodeInternal(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.graph.ConfigurableMutableValueGraph.newConnections, com.google.common.graph.MapIteratorCache.put, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.ConfigurableMutableValueGraph.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putEdgeValue(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 77
        // Строковые константы: "nodeU", "nodeV", "value" и еще 1
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.ConfigurableMutableValueGraph.allowsSelfLoops, java.lang.Object.equals, com.google.common.base.Preconditions.checkArgument, com.google.common.graph.MapIteratorCache.get и другие...
        // Доступ к полям: com.google.common.graph.ConfigurableMutableValueGraph.nodeConnections, com.google.common.graph.ConfigurableMutableValueGraph.edgeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeNode(java.lang.Object arg0) {
        // Байткод инструкций: 105
        // Строковые константы: "node"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.MapIteratorCache.get, com.google.common.graph.ConfigurableMutableValueGraph.allowsSelfLoops, com.google.common.graph.GraphConnections.removeSuccessor, com.google.common.graph.GraphConnections.removePredecessor и другие...
        // Доступ к полям: com.google.common.graph.ConfigurableMutableValueGraph.nodeConnections, com.google.common.graph.ConfigurableMutableValueGraph.edgeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object removeEdge(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "nodeU", "nodeV"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.MapIteratorCache.get, com.google.common.graph.GraphConnections.removeSuccessor, com.google.common.graph.GraphConnections.removePredecessor, com.google.common.graph.Graphs.checkNonNegative
        // Доступ к полям: com.google.common.graph.ConfigurableMutableValueGraph.nodeConnections, com.google.common.graph.ConfigurableMutableValueGraph.edgeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.graph.GraphConnections newConnections() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.ConfigurableMutableValueGraph.isDirected, com.google.common.graph.DirectedGraphConnections.of, com.google.common.graph.UndirectedGraphConnections.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
