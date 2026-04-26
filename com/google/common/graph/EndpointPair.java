package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/EndpointPair.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class EndpointPair implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private final java.lang.Object nodeU;
    private final java.lang.Object nodeV;

    // ========== МЕТОДЫ ==========

    private EndpointPair(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.EndpointPair.nodeU, com.google.common.graph.EndpointPair.nodeV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.graph.EndpointPair ordered(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.graph.EndpointPair$Ordered.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.EndpointPair unordered(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.graph.EndpointPair$Unordered.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.graph.EndpointPair method7(com.google.common.graph.Graph arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.Graph.isDirected, com.google.common.graph.EndpointPair.ordered, com.google.common.graph.EndpointPair.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.graph.EndpointPair method7(com.google.common.graph.Network arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.Network.isDirected, com.google.common.graph.EndpointPair.ordered, com.google.common.graph.EndpointPair.unordered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object source();

    public abstract java.lang.Object target();

    public final java.lang.Object nodeU() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.EndpointPair.nodeU
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object nodeV() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.EndpointPair.nodeV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object adjacentNode(java.lang.Object arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "EndpointPair %s does not conta..."
        // Вызовы методов: java.lang.Object.equals, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.graph.EndpointPair.nodeU, com.google.common.graph.EndpointPair.nodeV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean isOrdered();

    public final com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Iterators.forArray
        // Доступ к полям: com.google.common.graph.EndpointPair.nodeU, com.google.common.graph.EndpointPair.nodeV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.EndpointPair.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    EndpointPair(java.lang.Object arg0, java.lang.Object arg1, com.google.common.graph.EndpointPair$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.EndpointPair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
