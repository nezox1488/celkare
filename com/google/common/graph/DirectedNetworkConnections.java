package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/DirectedNetworkConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class DirectedNetworkConnections extends com.google.common.graph.AbstractDirectedNetworkConnections {

    // ========== МЕТОДЫ ==========

    protected DirectedNetworkConnections(java.util.Map arg0, java.util.Map arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.graph.DirectedNetworkConnections method7() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.HashBiMap.create, com.google.common.graph.DirectedNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.graph.DirectedNetworkConnections ofImmutable(java.util.Map arg0, java.util.Map arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableBiMap.copyOf, com.google.common.graph.DirectedNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.BiMap.values, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.graph.DirectedNetworkConnections.inEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.BiMap.values, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.graph.DirectedNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set edgesConnecting(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.BiMap.inverse, com.google.common.graph.EdgesConnecting.<init>
        // Доступ к полям: com.google.common.graph.DirectedNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
