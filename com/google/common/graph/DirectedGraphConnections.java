package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/DirectedGraphConnections.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class DirectedGraphConnections implements com.google.common.graph.GraphConnections {

    // ========== ПОЛЯ ==========
    private static final java.lang.Object PRED;
    private final java.util.Map adjacentNodeValues;
    private int predecessorCount;
    private int successorCount;

    // ========== МЕТОДЫ ==========

    private DirectedGraphConnections(java.util.Map arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.graph.Graphs.checkNonNegative, java.util.Map.size, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues, com.google.common.graph.DirectedGraphConnections.predecessorCount, com.google.common.graph.DirectedGraphConnections.successorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.graph.DirectedGraphConnections method7() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.HashMap.<init>, com.google.common.graph.DirectedGraphConnections.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.graph.DirectedGraphConnections ofImmutable(java.util.Set arg0, java.util.Map arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.putAll, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.PRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set adjacentNodes() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set predecessors() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.DirectedGraphConnections$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set successors() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.DirectedGraphConnections$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object value(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, com.google.common.graph.DirectedGraphConnections$PredAndSucc.access$500
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues, com.google.common.graph.DirectedGraphConnections.PRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removePredecessor(java.lang.Object arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.Map.get, java.util.Map.remove, com.google.common.graph.Graphs.checkNonNegative, com.google.common.graph.DirectedGraphConnections$PredAndSucc.access$500, java.util.Map.put
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues, com.google.common.graph.DirectedGraphConnections.PRED, com.google.common.graph.DirectedGraphConnections.predecessorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object removeSuccessor(java.lang.Object arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Map.get, java.util.Map.put, com.google.common.graph.Graphs.checkNonNegative, com.google.common.graph.DirectedGraphConnections$PredAndSucc.access$500, java.util.Map.remove и другие...
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues, com.google.common.graph.DirectedGraphConnections.PRED, com.google.common.graph.DirectedGraphConnections.successorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addPredecessor(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Map.put, com.google.common.graph.Graphs.checkPositive, com.google.common.graph.DirectedGraphConnections$PredAndSucc.<init> и другие...
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues, com.google.common.graph.DirectedGraphConnections.PRED, com.google.common.graph.DirectedGraphConnections.predecessorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object addSuccessor(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.Map.put, com.google.common.graph.Graphs.checkPositive, com.google.common.graph.DirectedGraphConnections$PredAndSucc.<init>, com.google.common.graph.DirectedGraphConnections$PredAndSucc.access$500 и другие...
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues, com.google.common.graph.DirectedGraphConnections.successorCount, com.google.common.graph.DirectedGraphConnections.PRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isPredecessor(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.PRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isSuccessor(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.PRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Map access$000(com.google.common.graph.DirectedGraphConnections arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.adjacentNodeValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.DirectedGraphConnections.isPredecessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$200(com.google.common.graph.DirectedGraphConnections arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.predecessorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$300(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.graph.DirectedGraphConnections.isSuccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$400(com.google.common.graph.DirectedGraphConnections arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.DirectedGraphConnections.successorCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
