package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/UndirectedGraphConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class UndirectedGraphConnections implements com.google.common.graph.GraphConnections {

    // ========== ПОЛЯ ==========
    private final java.util.Map adjacentNodeValues;

    // ========== МЕТОДЫ ==========

    private UndirectedGraphConnections(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.UndirectedGraphConnections.adjacentNodeValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.graph.UndirectedGraphConnections method7() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.HashMap.<init>, com.google.common.graph.UndirectedGraphConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.graph.UndirectedGraphConnections ofImmutable(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMap.copyOf, com.google.common.graph.UndirectedGraphConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.graph.UndirectedGraphConnections.adjacentNodeValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.UndirectedGraphConnections.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.UndirectedGraphConnections.adjacentNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object value(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.google.common.graph.UndirectedGraphConnections.adjacentNodeValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removePredecessor(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.UndirectedGraphConnections.removeSuccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object removeSuccessor(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.google.common.graph.UndirectedGraphConnections.adjacentNodeValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addPredecessor(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.UndirectedGraphConnections.addSuccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object addSuccessor(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.google.common.graph.UndirectedGraphConnections.adjacentNodeValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
