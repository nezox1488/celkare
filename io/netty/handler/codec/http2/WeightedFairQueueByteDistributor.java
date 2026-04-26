package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/WeightedFairQueueByteDistributor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class WeightedFairQueueByteDistributor implements io.netty.handler.codec.http2.StreamByteDistributor {

    // ========== ПОЛЯ ==========
    static final int INITIAL_CHILDREN_MAP_SIZE;
    private static final int DEFAULT_MAX_STATE_ONLY_SIZE = 5;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey stateKey;
    private final io.netty.util.collection.IntObjectMap stateOnlyMap;
    private final io.netty.util.internal.PriorityQueue stateOnlyRemovalQueue;
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private final io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State connectionState;
    private int allocationQuantum;
    private final int maxStateOnlySize;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public WeightedFairQueueByteDistributor(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WeightedFairQueueByteDistributor(io.netty.handler.codec.http2.Http2Connection arg0, int arg1) {
        // Байткод инструкций: 82
        // Строковые константы: "maxStateOnlySize: ", " (expected: >0)"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.allocationQuantum, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyMap, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyRemovalQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$StateOnlyComparator.INSTANCE, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.maxStateOnlySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateStreamableBytes(io.netty.handler.codec.http2.StreamByteDistributor$StreamState arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.StreamByteDistributor$StreamState.stream, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.state, io.netty.handler.codec.http2.Http2CodecUtil.streamableBytes, io.netty.handler.codec.http2.StreamByteDistributor$StreamState.hasFrame, io.netty.handler.codec.http2.StreamByteDistributor$StreamState.windowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateDependencyTree(int arg0, int arg1, short arg2, boolean arg3) {
        // Байткод инструкций: 181
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.state, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.<init>, io.netty.util.internal.PriorityQueue.add, io.netty.util.collection.IntObjectMap.put, java.util.ArrayList.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.maxStateOnlySize, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyRemovalQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyMap, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.connectionState, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountForTree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean distribute(int arg0, io.netty.handler.codec.http2.StreamByteDistributor$Writer arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.distributeToChildren
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.connectionState, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountForTree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void allocationQuantum(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "allocationQuantum must be > 0"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.allocationQuantum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int distribute(int arg0, io.netty.handler.codec.http2.StreamByteDistributor$Writer arg1, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.isActive, java.lang.Math.min, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.write, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.updateStreamableBytes, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.distributeToChildren
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int distributeToChildren(int arg0, io.netty.handler.codec.http2.StreamByteDistributor$Writer arg1, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 124
        // Строковые константы: "nextChildState[", "].pseudoTime(", ") <  childState[" и еще 2
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pollPseudoTimeQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.peekPseudoTimeQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.setDistributing, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.totalQueuedWeights, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.$assertionsDisabled, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeToWrite, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamId, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State state(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.getProperty
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State state(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.state, io.netty.util.collection.IntObjectMap.get
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.connection, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isChild(int arg0, int arg1, short arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.state, io.netty.util.collection.IntObjectMap.containsKey
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.parent, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int numChildren(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.state, io.netty.util.collection.IntObjectMap.size
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void notifyParentChanged(java.util.List arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.List.size, java.util.List.get, io.netty.util.internal.PriorityQueue.priorityChanged, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.offerAndInitializePseudoTime, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountChangeForTree
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyRemovalQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$ParentChangedEvent.state, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.parent, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountForTree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.collection.IntObjectMap access$000(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State access$100(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.connectionState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.PriorityQueue access$200(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateOnlyRemovalQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Connection$PropertyKey access$300(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State access$400(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$500(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.maxStateOnlySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
