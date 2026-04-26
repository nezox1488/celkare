package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/NetworkBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class NetworkBuilder extends com.google.common.graph.AbstractGraphBuilder {

    // ========== ПОЛЯ ==========
    boolean allowsParallelEdges;
    com.google.common.graph.ElementOrder edgeOrder;
    com.google.common.base.Optional expectedEdgeCount;

    // ========== МЕТОДЫ ==========

    private NetworkBuilder(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.AbstractGraphBuilder.<init>, com.google.common.graph.ElementOrder.insertion, com.google.common.base.Optional.absent
        // Доступ к полям: com.google.common.graph.NetworkBuilder.allowsParallelEdges, com.google.common.graph.NetworkBuilder.edgeOrder, com.google.common.graph.NetworkBuilder.expectedEdgeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.graph.NetworkBuilder directed() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.NetworkBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.NetworkBuilder undirected() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.NetworkBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.NetworkBuilder from(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.graph.Network.isDirected, com.google.common.graph.NetworkBuilder.<init>, com.google.common.graph.Network.allowsParallelEdges, com.google.common.graph.NetworkBuilder.allowsParallelEdges, com.google.common.graph.Network.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.NetworkBuilder allowsParallelEdges(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.graph.NetworkBuilder.allowsParallelEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.NetworkBuilder allowsSelfLoops(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.graph.NetworkBuilder.allowsSelfLoops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.NetworkBuilder expectedNodeCount(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.graph.Graphs.checkNonNegative, java.lang.Integer.valueOf, com.google.common.base.Optional.of
        // Доступ к полям: com.google.common.graph.NetworkBuilder.expectedNodeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.NetworkBuilder expectedEdgeCount(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.graph.Graphs.checkNonNegative, java.lang.Integer.valueOf, com.google.common.base.Optional.of
        // Доступ к полям: com.google.common.graph.NetworkBuilder.expectedEdgeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.NetworkBuilder nodeOrder(com.google.common.graph.ElementOrder arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.graph.NetworkBuilder.cast, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.NetworkBuilder.nodeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.NetworkBuilder edgeOrder(com.google.common.graph.ElementOrder arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.graph.NetworkBuilder.cast, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.NetworkBuilder.edgeOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.graph.MutableNetwork build() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.ConfigurableMutableNetwork.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.graph.NetworkBuilder cast() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
