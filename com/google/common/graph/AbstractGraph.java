package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/AbstractGraph.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractGraph implements com.google.common.graph.Graph {

    // ========== МЕТОДЫ ==========

    public AbstractGraph() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected long edgeCount() {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.graph.AbstractGraph.nodes, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.graph.AbstractGraph.degree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Set edges() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.AbstractGraph$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int degree(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.graph.AbstractGraph.isDirected, com.google.common.graph.AbstractGraph.predecessors, java.util.Set.size, com.google.common.graph.AbstractGraph.successors, com.google.common.math.IntMath.saturatedAdd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int inDegree(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.graph.AbstractGraph.isDirected, com.google.common.graph.AbstractGraph.predecessors, java.util.Set.size, com.google.common.graph.AbstractGraph.degree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int outDegree(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.graph.AbstractGraph.isDirected, com.google.common.graph.AbstractGraph.successors, java.util.Set.size, com.google.common.graph.AbstractGraph.degree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "isDirected: %s, allowsSelfLoop...", "%s, nodes: %s, edges: %s"
        // Вызовы методов: com.google.common.graph.AbstractGraph.isDirected, java.lang.Boolean.valueOf, com.google.common.graph.AbstractGraph.allowsSelfLoops, java.lang.String.format, com.google.common.graph.AbstractGraph.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
