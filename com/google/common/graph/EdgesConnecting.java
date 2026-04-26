package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/EdgesConnecting.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class EdgesConnecting extends java.util.AbstractSet {

    // ========== ПОЛЯ ==========
    private final java.util.Map nodeToOutEdge;
    private final java.lang.Object targetNode;

    // ========== МЕТОДЫ ==========

    EdgesConnecting(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.AbstractSet.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.EdgesConnecting.nodeToOutEdge, com.google.common.graph.EdgesConnecting.targetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.EdgesConnecting.getConnectingEdge, com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableSet.iterator, com.google.common.collect.Iterators.singletonIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.graph.EdgesConnecting.getConnectingEdge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.graph.EdgesConnecting.getConnectingEdge, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Object getConnectingEdge() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.google.common.graph.EdgesConnecting.nodeToOutEdge, com.google.common.graph.EdgesConnecting.targetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.EdgesConnecting.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
