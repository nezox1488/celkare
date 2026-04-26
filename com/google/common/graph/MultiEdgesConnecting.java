package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/MultiEdgesConnecting.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class MultiEdgesConnecting extends java.util.AbstractSet {

    // ========== ПОЛЯ ==========
    private final java.util.Map outEdgeToNode;
    private final java.lang.Object targetNode;

    // ========== МЕТОДЫ ==========

    MultiEdgesConnecting(java.util.Map arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.AbstractSet.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.MultiEdgesConnecting.outEdgeToNode, com.google.common.graph.MultiEdgesConnecting.targetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, com.google.common.graph.MultiEdgesConnecting$1.<init>
        // Доступ к полям: com.google.common.graph.MultiEdgesConnecting.outEdgeToNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.get, java.lang.Object.equals
        // Доступ к полям: com.google.common.graph.MultiEdgesConnecting.targetNode, com.google.common.graph.MultiEdgesConnecting.outEdgeToNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.MultiEdgesConnecting.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$000(com.google.common.graph.MultiEdgesConnecting arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.MultiEdgesConnecting.targetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
