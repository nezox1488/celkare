package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/GraphConstants.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class GraphConstants {

    // ========== ПОЛЯ ==========
    static final int EXPECTED_DEGREE = 2;
    static final int DEFAULT_NODE_COUNT = 10;
    static final int DEFAULT_EDGE_COUNT = 20;
    static final float INNER_LOAD_FACTOR = 1.0;
    static final int INNER_CAPACITY = 2;
    static final java.lang.String NODE_NOT_IN_GRAPH = "Node %s is not an element of this graph.";
    static final java.lang.String EDGE_NOT_IN_GRAPH = "Edge %s is not an element of this graph.";
    static final java.lang.String EDGE_CONNECTING_NOT_IN_GRAPH = "Edge connecting %s to %s is not present in this graph.";
    static final java.lang.String REUSING_EDGE = "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.";
    static final java.lang.String PARALLEL_EDGES_NOT_ALLOWED = "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.";
    static final java.lang.String SELF_LOOPS_NOT_ALLOWED = "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.";
    static final java.lang.String NOT_AVAILABLE_ON_UNDIRECTED = "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.";
    static final java.lang.String EDGE_ALREADY_EXISTS = "Edge %s already exists in the graph.";
    static final java.lang.String GRAPH_STRING_FORMAT = "%s, nodes: %s, edges: %s";

    // ========== МЕТОДЫ ==========

    private GraphConstants() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
