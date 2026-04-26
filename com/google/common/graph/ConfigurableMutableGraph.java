package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ConfigurableMutableGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ConfigurableMutableGraph extends com.google.common.graph.ForwardingGraph implements com.google.common.graph.MutableGraph {

    // ========== ПОЛЯ ==========
    private final com.google.common.graph.MutableValueGraph backingValueGraph;

    // ========== МЕТОДЫ ==========

    ConfigurableMutableGraph(com.google.common.graph.AbstractGraphBuilder arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.ForwardingGraph.<init>, com.google.common.graph.ConfigurableMutableValueGraph.<init>
        // Доступ к полям: com.google.common.graph.ConfigurableMutableGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.google.common.graph.Graph delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.ConfigurableMutableGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addNode(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.MutableValueGraph.addNode
        // Доступ к полям: com.google.common.graph.ConfigurableMutableGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putEdge(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.MutableValueGraph.putEdgeValue
        // Доступ к полям: com.google.common.graph.ConfigurableMutableGraph.backingValueGraph, com.google.common.graph.GraphConstants$Presence.EDGE_EXISTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeNode(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.MutableValueGraph.removeNode
        // Доступ к полям: com.google.common.graph.ConfigurableMutableGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeEdge(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.graph.MutableValueGraph.removeEdge
        // Доступ к полям: com.google.common.graph.ConfigurableMutableGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
