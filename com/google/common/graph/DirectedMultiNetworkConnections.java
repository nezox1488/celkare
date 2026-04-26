package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/DirectedMultiNetworkConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class DirectedMultiNetworkConnections extends com.google.common.graph.AbstractDirectedNetworkConnections {

    // ========== ПОЛЯ ==========
    private transient java.lang.ref.Reference predecessorsReference;
    private transient java.lang.ref.Reference successorsReference;

    // ========== МЕТОДЫ ==========

    private DirectedMultiNetworkConnections(java.util.Map arg0, java.util.Map arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.graph.DirectedMultiNetworkConnections method7() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.HashMap.<init>, com.google.common.graph.DirectedMultiNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.graph.DirectedMultiNetworkConnections ofImmutable(java.util.Map arg0, java.util.Map arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableMap.copyOf, com.google.common.graph.DirectedMultiNetworkConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.DirectedMultiNetworkConnections.predecessorsMultiset, com.google.common.collect.Multiset.elementSet, java.util.Collections.unmodifiableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.Multiset predecessorsMultiset() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.graph.DirectedMultiNetworkConnections.getReference, java.util.Map.values, com.google.common.collect.HashMultiset.create, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.google.common.graph.DirectedMultiNetworkConnections.predecessorsReference, com.google.common.graph.DirectedMultiNetworkConnections.inEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.DirectedMultiNetworkConnections.successorsMultiset, com.google.common.collect.Multiset.elementSet, java.util.Collections.unmodifiableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.Multiset successorsMultiset() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.graph.DirectedMultiNetworkConnections.getReference, java.util.Map.values, com.google.common.collect.HashMultiset.create, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.google.common.graph.DirectedMultiNetworkConnections.successorsReference, com.google.common.graph.DirectedMultiNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set edgesConnecting(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.DirectedMultiNetworkConnections$1.<init>
        // Доступ к полям: com.google.common.graph.DirectedMultiNetworkConnections.outEdgeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeInEdge(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections.removeInEdge, com.google.common.graph.DirectedMultiNetworkConnections.getReference, com.google.common.collect.Multiset.remove, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.DirectedMultiNetworkConnections.predecessorsReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeOutEdge(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections.removeOutEdge, com.google.common.graph.DirectedMultiNetworkConnections.getReference, com.google.common.collect.Multiset.remove, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.DirectedMultiNetworkConnections.successorsReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addInEdge(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections.addInEdge, com.google.common.graph.DirectedMultiNetworkConnections.getReference, com.google.common.collect.Multiset.add, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.DirectedMultiNetworkConnections.predecessorsReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addOutEdge(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.graph.AbstractDirectedNetworkConnections.addOutEdge, com.google.common.graph.DirectedMultiNetworkConnections.getReference, com.google.common.collect.Multiset.add, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.DirectedMultiNetworkConnections.successorsReference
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

    static com.google.common.collect.Multiset access$000(com.google.common.graph.DirectedMultiNetworkConnections arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.DirectedMultiNetworkConnections.successorsMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
