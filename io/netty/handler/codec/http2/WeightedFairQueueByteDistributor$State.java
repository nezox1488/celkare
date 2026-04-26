package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/WeightedFairQueueByteDistributor$State.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class WeightedFairQueueByteDistributor$State implements io.netty.util.internal.PriorityQueueNode {

    // ========== ПОЛЯ ==========
    private static final byte STATE_IS_ACTIVE = 1;
    private static final byte STATE_IS_DISTRIBUTING = 2;
    private static final byte STATE_STREAM_ACTIVATED = 4;
    io.netty.handler.codec.http2.Http2Stream stream;
    io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State parent;
    io.netty.util.collection.IntObjectMap children;
    private final io.netty.util.internal.PriorityQueue pseudoTimeQueue;
    final int streamId;
    int streamableBytes;
    int dependencyTreeDepth;
    int activeCountForTree;
    private int pseudoTimeQueueIndex;
    private int stateOnlyQueueIndex;
    long pseudoTimeToWrite;
    long pseudoTime;
    long totalQueuedWeights;
    private byte flags;
    short weight;
    static final boolean $assertionsDisabled;
    final io.netty.handler.codec.http2.WeightedFairQueueByteDistributor this$0;

    // ========== МЕТОДЫ ==========

    WeightedFairQueueByteDistributor$State(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WeightedFairQueueByteDistributor$State(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WeightedFairQueueByteDistributor$State(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0, io.netty.handler.codec.http2.Http2Stream arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.id, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WeightedFairQueueByteDistributor$State(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor arg0, int arg1, io.netty.handler.codec.http2.Http2Stream arg2, int arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.collection.IntCollections.emptyMap, io.netty.util.internal.DefaultPriorityQueue.<init>
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.this$0, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueueIndex, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.stateOnlyQueueIndex, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isDescendantOf(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void takeChild(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0, boolean arg1, java.util.List arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.takeChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void takeChild(java.util.Iterator arg0, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg1, boolean arg2, java.util.List arg3) {
        // Байткод инструкций: 81
        // Строковые константы: "A stream with the same stream ..."
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$ParentChangedEvent.<init>, java.util.List.add, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.setParent, java.util.Iterator.remove, io.netty.util.collection.IntObjectMap.remove и другие...
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.parent, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamId, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeChild(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.util.collection.IntObjectMap.remove, io.netty.util.collection.IntObjectMap.size, java.util.ArrayList.<init>, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$ParentChangedEvent.<init>, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamId, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.parent, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.util.collection.IntObjectMap removeAllChildrenExcept(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.util.collection.IntObjectMap.remove, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.initChildren, io.netty.util.collection.IntObjectMap.put
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setParent(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0) {
        // Байткод инструкций: 33
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.removePseudoTimeQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountChangeForTree
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountForTree, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.parent, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.dependencyTreeDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initChildrenIfEmpty() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.collection.IntCollections.emptyMap, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.initChildren
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initChildren() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.<init>
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.INITIAL_CHILDREN_MAP_SIZE, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void write(int arg0, io.netty.handler.codec.http2.StreamByteDistributor$Writer arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 28
        // Строковые константы: "byte distribution write error"
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.codec.http2.StreamByteDistributor$Writer.write, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.$assertionsDisabled, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.stream, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void activeCountChangeForTree(int arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "State[", "].activeCountForTree changed f...", " is in a pseudoTimeQueue, but ..." и еще 1
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.util.internal.PriorityQueue.containsTyped, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.$assertionsDisabled, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountForTree, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.parent, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueueIndex, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateStreamableBytes(int arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.isActive, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountChangeForTree, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.setActive, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.unsetActive
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePseudoTime(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0, int arg1, long arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.$assertionsDisabled, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamId, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeToWrite, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTime, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void offerAndInitializePseudoTime(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.offerPseudoTimeQueue
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTime, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeToWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void offerPseudoTimeQueue(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.PriorityQueue.offer
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.totalQueuedWeights, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State pollPseudoTimeQueue() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.PriorityQueue.poll
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.totalQueuedWeights, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void removePseudoTimeQueue(io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.PriorityQueue.removeTyped
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueue, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.totalQueuedWeights, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.weight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State peekPseudoTimeQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.PriorityQueue.peek
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void close() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.updateStreamableBytes
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean wasStreamReservedOrActivated() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setStreamReservedOrActivated() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isActive() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setActive() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unsetActive() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isDistributing() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setDistributing() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void unsetDistributing() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int priorityQueueIndex(io.netty.util.internal.DefaultPriorityQueue arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.access$200
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.this$0, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.stateOnlyQueueIndex, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueueIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void priorityQueueIndex(io.netty.util.internal.DefaultPriorityQueue arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.access$200
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.this$0, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.stateOnlyQueueIndex, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueueIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.toString, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountForTree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void toString(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 100
        // Строковые константы: "{streamId ", " streamableBytes ", " activeCountForTree " и еще 9
        // Вызовы методов: java.lang.StringBuilder.append, io.netty.util.internal.PriorityQueue.size, io.netty.util.internal.PriorityQueue.isEmpty, io.netty.util.internal.PriorityQueue.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamId, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.streamableBytes, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.activeCountForTree, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeQueueIndex, io.netty.handler.codec.http2.WeightedFairQueueByteDistributor$State.pseudoTimeToWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
