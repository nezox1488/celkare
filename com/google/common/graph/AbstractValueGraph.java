package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/AbstractValueGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractValueGraph extends com.google.common.graph.AbstractGraph implements com.google.common.graph.ValueGraph {

    // ========== МЕТОДЫ ==========

    public AbstractValueGraph() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.AbstractGraph.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object edgeValue(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "Node %s is not an element of t...", "Node %s is not an element of t...", "Edge connecting %s to %s is no..."
        // Вызовы методов: com.google.common.graph.AbstractValueGraph.edgeValueOrDefault, com.google.common.graph.AbstractValueGraph.nodes, java.util.Set.contains, com.google.common.base.Preconditions.checkArgument, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "isDirected: %s, allowsSelfLoop...", "%s, nodes: %s, edges: %s"
        // Вызовы методов: com.google.common.graph.AbstractValueGraph.isDirected, java.lang.Boolean.valueOf, com.google.common.graph.AbstractValueGraph.allowsSelfLoops, java.lang.String.format, com.google.common.graph.AbstractValueGraph.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map edgeValueMap() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.graph.AbstractValueGraph$1.<init>, com.google.common.graph.AbstractValueGraph.edges, com.google.common.collect.Maps.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
