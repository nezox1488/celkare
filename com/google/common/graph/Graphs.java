package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/Graphs.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Graphs {

    // ========== МЕТОДЫ ==========

    private Graphs() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean hasCycle(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.google.common.graph.Graph.edges, java.util.Set.size, com.google.common.graph.Graph.isDirected, com.google.common.graph.Graph.nodes, com.google.common.collect.Maps.newHashMapWithExpectedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean hasCycle(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.graph.Network.isDirected, com.google.common.graph.Network.allowsParallelEdges, com.google.common.graph.Network.edges, java.util.Set.size, com.google.common.graph.Network.asGraph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean subgraphHasCycle(com.google.common.graph.Graph arg0, java.util.Map arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Map.get, java.util.Map.put, com.google.common.graph.Graph.successors, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.common.graph.Graphs$NodeVisitState.COMPLETE, com.google.common.graph.Graphs$NodeVisitState.PENDING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean canTraverseWithoutReusingEdge(com.google.common.graph.Graph arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.graph.Graph.isDirected, com.google.common.base.Objects.equal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.graph.Graph transitiveClosure(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 108
        // Вызовы методов: com.google.common.graph.GraphBuilder.from, com.google.common.graph.GraphBuilder.allowsSelfLoops, com.google.common.graph.GraphBuilder.build, com.google.common.graph.Graph.isDirected, com.google.common.graph.Graph.nodes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set reachableNodes(com.google.common.graph.Graph arg0, java.lang.Object arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "Node %s is not an element of t..."
        // Вызовы методов: com.google.common.graph.Graph.nodes, java.util.Set.contains, com.google.common.base.Preconditions.checkArgument, java.util.LinkedHashSet.<init>, java.util.ArrayDeque.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean equivalent(com.google.common.graph.Graph arg0, com.google.common.graph.Graph arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.graph.Graph.isDirected, com.google.common.graph.Graph.nodes, java.util.Set.equals, com.google.common.graph.Graph.edges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equivalent(com.google.common.graph.ValueGraph arg0, com.google.common.graph.ValueGraph arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: com.google.common.graph.ValueGraph.isDirected, com.google.common.graph.ValueGraph.nodes, java.util.Set.equals, com.google.common.graph.ValueGraph.edges, java.util.Set.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equivalent(com.google.common.graph.Network arg0, com.google.common.graph.Network arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: com.google.common.graph.Network.isDirected, com.google.common.graph.Network.nodes, java.util.Set.equals, com.google.common.graph.Network.edges, java.util.Set.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.graph.Graph transpose(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.graph.Graph.isDirected, com.google.common.graph.Graphs$TransposedGraph.access$000, com.google.common.graph.Graphs$TransposedGraph.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.ValueGraph transpose(com.google.common.graph.ValueGraph arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.graph.ValueGraph.isDirected, com.google.common.graph.Graphs$TransposedValueGraph.access$100, com.google.common.graph.Graphs$TransposedValueGraph.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.Network transpose(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.graph.Network.isDirected, com.google.common.graph.Graphs$TransposedNetwork.access$200, com.google.common.graph.Graphs$TransposedNetwork.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.MutableGraph inducedSubgraph(com.google.common.graph.Graph arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.google.common.graph.GraphBuilder.from, com.google.common.graph.GraphBuilder.build, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.MutableValueGraph inducedSubgraph(com.google.common.graph.ValueGraph arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.graph.ValueGraphBuilder.from, com.google.common.graph.ValueGraphBuilder.build, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.MutableNetwork inducedSubgraph(com.google.common.graph.Network arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: com.google.common.graph.NetworkBuilder.from, com.google.common.graph.NetworkBuilder.build, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.MutableGraph copyOf(com.google.common.graph.Graph arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.common.graph.GraphBuilder.from, com.google.common.graph.Graph.nodes, java.util.Set.size, com.google.common.graph.GraphBuilder.expectedNodeCount, com.google.common.graph.GraphBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.MutableValueGraph copyOf(com.google.common.graph.ValueGraph arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.google.common.graph.ValueGraphBuilder.from, com.google.common.graph.ValueGraph.nodes, java.util.Set.size, com.google.common.graph.ValueGraphBuilder.expectedNodeCount, com.google.common.graph.ValueGraphBuilder.build и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.graph.MutableNetwork copyOf(com.google.common.graph.Network arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.google.common.graph.NetworkBuilder.from, com.google.common.graph.Network.nodes, java.util.Set.size, com.google.common.graph.NetworkBuilder.expectedNodeCount, com.google.common.graph.Network.edges и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int checkNonNegative(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Not true that %s is non-negati..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int checkPositive(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Not true that %s is positive."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long checkNonNegative(long arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Not true that %s is non-negati..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long checkPositive(long arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Not true that %s is positive."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
