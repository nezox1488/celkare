package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/UndirectedMultiNetworkConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class UndirectedMultiNetworkConnections extends com.google.common.graph.AbstractUndirectedNetworkConnections {

    // ========== ПОЛЯ ==========
    private transient java.lang.ref.Reference adjacentNodesReference;

    // ========== МЕТОДЫ ==========

    private UndirectedMultiNetworkConnections(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.graph.UndirectedMultiNetworkConnections method7() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.HashMap.<init>, com.google.common.graph.UndirectedMultiNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.graph.UndirectedMultiNetworkConnections ofImmutable(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMap.copyOf, com.google.common.graph.UndirectedMultiNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.UndirectedMultiNetworkConnections.adjacentNodesMultiset, com.google.common.collect.Multiset.elementSet, java.util.Collections.unmodifiableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.Multiset adjacentNodesMultiset() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.graph.UndirectedMultiNetworkConnections.getReference, java.util.Map.values, com.google.common.collect.HashMultiset.create, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.google.common.graph.UndirectedMultiNetworkConnections.adjacentNodesReference, com.google.common.graph.UndirectedMultiNetworkConnections.incidentEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set edgesConnecting(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.UndirectedMultiNetworkConnections$1.<init>
        // Доступ к полям: com.google.common.graph.UndirectedMultiNetworkConnections.incidentEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeInEdge(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.UndirectedMultiNetworkConnections.removeOutEdge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeOutEdge(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.removeOutEdge, com.google.common.graph.UndirectedMultiNetworkConnections.getReference, com.google.common.collect.Multiset.remove, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.UndirectedMultiNetworkConnections.adjacentNodesReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addInEdge(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.graph.UndirectedMultiNetworkConnections.addOutEdge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addOutEdge(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.graph.AbstractUndirectedNetworkConnections.addOutEdge, com.google.common.graph.UndirectedMultiNetworkConnections.getReference, com.google.common.collect.Multiset.add, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.UndirectedMultiNetworkConnections.adjacentNodesReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object getReference(java.lang.ref.Reference arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.ref.Reference.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Multiset access$000(com.google.common.graph.UndirectedMultiNetworkConnections arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.UndirectedMultiNetworkConnections.adjacentNodesMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
