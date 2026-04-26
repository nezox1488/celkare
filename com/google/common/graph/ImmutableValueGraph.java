package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/ImmutableValueGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ImmutableValueGraph extends com.google.common.graph.ImmutableGraph$ValueBackedImpl implements com.google.common.graph.ValueGraph {

    // ========== МЕТОДЫ ==========

    private ImmutableValueGraph(com.google.common.graph.ValueGraph arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.graph.ValueGraphBuilder.from, com.google.common.graph.ImmutableValueGraph.getNodeConnections, com.google.common.graph.ValueGraph.edges, java.util.Set.size, com.google.common.graph.ImmutableGraph$ValueBackedImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.graph.ImmutableValueGraph copyOf(com.google.common.graph.ValueGraph arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.ImmutableValueGraph.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.ImmutableValueGraph copyOf(com.google.common.graph.ImmutableValueGraph arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableMap getNodeConnections(com.google.common.graph.ValueGraph arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ImmutableMap.builder, com.google.common.graph.ValueGraph.nodes, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.graph.GraphConnections connectionsOf(com.google.common.graph.ValueGraph arg0, java.lang.Object arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.graph.ImmutableValueGraph$1.<init>, com.google.common.graph.ValueGraph.isDirected, com.google.common.graph.ValueGraph.predecessors, com.google.common.graph.ValueGraph.successors, com.google.common.collect.Maps.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object edgeValue(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.ValueGraph.edgeValue
        // Доступ к полям: com.google.common.graph.ImmutableValueGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object edgeValueOrDefault(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.graph.ValueGraph.edgeValueOrDefault
        // Доступ к полям: com.google.common.graph.ImmutableValueGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.google.common.graph.ImmutableValueGraph.backingValueGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
