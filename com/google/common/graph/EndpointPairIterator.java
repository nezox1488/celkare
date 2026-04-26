package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/EndpointPairIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class EndpointPairIterator extends com.google.common.collect.AbstractIterator {

    // ========== ПОЛЯ ==========
    private final com.google.common.graph.Graph graph;
    private final java.util.Iterator nodeIterator;
    protected java.lang.Object node;
    protected java.util.Iterator successorIterator;

    // ========== МЕТОДЫ ==========

    static com.google.common.graph.EndpointPairIterator method7(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.graph.Graph.isDirected, com.google.common.graph.EndpointPairIterator$Directed.<init>, com.google.common.graph.EndpointPairIterator$Undirected.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private EndpointPairIterator(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractIterator.<init>, com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableSet.iterator, com.google.common.graph.Graph.nodes, java.util.Set.iterator
        // Доступ к полям: com.google.common.graph.EndpointPairIterator.node, com.google.common.graph.EndpointPairIterator.successorIterator, com.google.common.graph.EndpointPairIterator.graph, com.google.common.graph.EndpointPairIterator.nodeIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean advance() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Iterator.hasNext, com.google.common.base.Preconditions.checkState, java.util.Iterator.next, com.google.common.graph.Graph.successors, java.util.Set.iterator
        // Доступ к полям: com.google.common.graph.EndpointPairIterator.successorIterator, com.google.common.graph.EndpointPairIterator.nodeIterator, com.google.common.graph.EndpointPairIterator.node, com.google.common.graph.EndpointPairIterator.graph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    EndpointPairIterator(com.google.common.graph.Graph arg0, com.google.common.graph.EndpointPairIterator$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.EndpointPairIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
