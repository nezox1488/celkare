package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MinMaxPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MinMaxPriorityQueue extends java.util.AbstractQueue {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.MinMaxPriorityQueue$Heap minHeap;
    private final com.google.common.collect.MinMaxPriorityQueue$Heap maxHeap;
    final int maximumSize;
    private java.lang.Object[] queue;
    private int size;
    private int modCount;
    private static final int EVEN_POWERS_OF_TWO = 1431655765;
    private static final int ODD_POWERS_OF_TWO = -1431655766;
    private static final int DEFAULT_CAPACITY = 11;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.MinMaxPriorityQueue create() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.MinMaxPriorityQueue$Builder.<init>, com.google.common.collect.MinMaxPriorityQueue$Builder.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MinMaxPriorityQueue create(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.MinMaxPriorityQueue$Builder.<init>, com.google.common.collect.MinMaxPriorityQueue$Builder.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MinMaxPriorityQueue$Builder orderedBy(java.util.Comparator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MinMaxPriorityQueue$Builder expectedSize(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.MinMaxPriorityQueue$Builder.<init>, com.google.common.collect.MinMaxPriorityQueue$Builder.expectedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.MinMaxPriorityQueue$Builder maximumSize(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.MinMaxPriorityQueue$Builder.<init>, com.google.common.collect.MinMaxPriorityQueue$Builder.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MinMaxPriorityQueue(com.google.common.collect.MinMaxPriorityQueue$Builder arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.AbstractQueue.<init>, com.google.common.collect.MinMaxPriorityQueue$Builder.access$200, com.google.common.collect.MinMaxPriorityQueue$Heap.<init>, com.google.common.collect.Ordering.reverse, com.google.common.collect.MinMaxPriorityQueue$Builder.access$300
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.minHeap, com.google.common.collect.MinMaxPriorityQueue.maxHeap, com.google.common.collect.MinMaxPriorityQueue$Heap.otherHeap, com.google.common.collect.MinMaxPriorityQueue.maximumSize, com.google.common.collect.MinMaxPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.MinMaxPriorityQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MinMaxPriorityQueue.growIfNeeded, com.google.common.collect.MinMaxPriorityQueue.heapForIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.bubbleUp, com.google.common.collect.MinMaxPriorityQueue.pollLast
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.modCount, com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.isEmpty, com.google.common.collect.MinMaxPriorityQueue.removeAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object elementData(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.isEmpty, com.google.common.collect.MinMaxPriorityQueue.elementData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getMaxElementIndex() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.compareElements
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.maxHeap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object pollFirst() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeFirst() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekFirst() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollLast() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.isEmpty, com.google.common.collect.MinMaxPriorityQueue.getMaxElementIndex, com.google.common.collect.MinMaxPriorityQueue.removeAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeLast() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.isEmpty, java.util.NoSuchElementException.<init>, com.google.common.collect.MinMaxPriorityQueue.getMaxElementIndex, com.google.common.collect.MinMaxPriorityQueue.removeAndGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekLast() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.isEmpty, com.google.common.collect.MinMaxPriorityQueue.getMaxElementIndex, com.google.common.collect.MinMaxPriorityQueue.elementData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MinMaxPriorityQueue$MoveDesc removeAt(int arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndex, com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.MinMaxPriorityQueue.heapForIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.swapWithConceptuallyLastElement, com.google.common.collect.MinMaxPriorityQueue.fillHole и другие...
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.modCount, com.google.common.collect.MinMaxPriorityQueue.queue, com.google.common.collect.MinMaxPriorityQueue$MoveDesc.replaced
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.MinMaxPriorityQueue$MoveDesc fillHole(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.heapForIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.fillHoleAt, com.google.common.collect.MinMaxPriorityQueue$Heap.bubbleUpAlternatingLevels, com.google.common.collect.MinMaxPriorityQueue$Heap.tryCrossOverAndBubbleUp, com.google.common.collect.MinMaxPriorityQueue.elementData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeAndGet(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.MinMaxPriorityQueue.removeAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.MinMaxPriorityQueue$Heap heapForIndex(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.isEvenLevel
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.minHeap, com.google.common.collect.MinMaxPriorityQueue.maxHeap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isEvenLevel(int arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "negative index"
        // Числовые константы: 1431655765, -1431655766
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isIntact() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.heapForIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.access$400
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 19
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.minHeap, com.google.common.collect.MinMaxPriorityQueue$Heap.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int capacity() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int initialQueueSize(int arg0, int arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Collection.size, java.lang.Math.max, com.google.common.collect.MinMaxPriorityQueue.capAtMaximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void growIfNeeded() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.calculateNewCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int calculateNewCapacity() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.math.IntMath.checkedMultiply, com.google.common.collect.MinMaxPriorityQueue.capAtMaximumSize
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.queue, com.google.common.collect.MinMaxPriorityQueue.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int capAtMaximumSize(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    MinMaxPriorityQueue(com.google.common.collect.MinMaxPriorityQueue$Builder arg0, int arg1, com.google.common.collect.MinMaxPriorityQueue$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Object[] access$500(com.google.common.collect.MinMaxPriorityQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$600(com.google.common.collect.MinMaxPriorityQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$700(com.google.common.collect.MinMaxPriorityQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
