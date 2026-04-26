package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ConfigurableMutableNetwork.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ConfigurableMutableNetwork extends com.google.common.graph.ConfigurableNetwork implements com.google.common.graph.MutableNetwork {

    // ========== МЕТОДЫ ==========

    ConfigurableMutableNetwork(com.google.common.graph.NetworkBuilder arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.ConfigurableNetwork.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addNode(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "node"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.ConfigurableMutableNetwork.containsNode, com.google.common.graph.ConfigurableMutableNetwork.addNodeInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.google.common.graph.NetworkConnections addNodeInternal(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.graph.ConfigurableMutableNetwork.newConnections, com.google.common.graph.MapIteratorCache.put, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.ConfigurableMutableNetwork.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addEdge(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 118
        // Строковые константы: "nodeU", "nodeV", "edge" и еще 3
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.ConfigurableMutableNetwork.containsEdge, com.google.common.graph.ConfigurableMutableNetwork.incidentNodes, com.google.common.graph.EndpointPair.of, com.google.common.graph.EndpointPair.equals и другие...
        // Доступ к полям: com.google.common.graph.ConfigurableMutableNetwork.nodeConnections, com.google.common.graph.ConfigurableMutableNetwork.edgeToReferenceNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeNode(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "node"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.MapIteratorCache.get, com.google.common.graph.NetworkConnections.incidentEdges, com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.ImmutableList.iterator
        // Доступ к полям: com.google.common.graph.ConfigurableMutableNetwork.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeEdge(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "edge"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.MapIteratorCache.get, com.google.common.graph.NetworkConnections.oppositeNode, com.google.common.graph.NetworkConnections.removeOutEdge, com.google.common.graph.ConfigurableMutableNetwork.allowsSelfLoops и другие...
        // Доступ к полям: com.google.common.graph.ConfigurableMutableNetwork.edgeToReferenceNode, com.google.common.graph.ConfigurableMutableNetwork.nodeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.google.common.graph.NetworkConnections newConnections() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.graph.ConfigurableMutableNetwork.isDirected, com.google.common.graph.ConfigurableMutableNetwork.allowsParallelEdges, com.google.common.graph.DirectedMultiNetworkConnections.of, com.google.common.graph.DirectedNetworkConnections.of, com.google.common.graph.UndirectedMultiNetworkConnections.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
