package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/DefaultPriorityQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultPriorityQueue extends java.util.AbstractQueue implements io.netty.util.internal.PriorityQueue {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.PriorityQueueNode[] EMPTY_ARRAY;
    private final java.util.Comparator comparator;
    private io.netty.util.internal.PriorityQueueNode[] queue;
    private int size;

    // ========== МЕТОДЫ ==========

    public DefaultPriorityQueue(java.util.Comparator arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "comparator"
        // Вызовы методов: java.util.AbstractQueue.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.comparator, io.netty.util.internal.DefaultPriorityQueue.EMPTY_ARRAY, io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.internal.PriorityQueueNode.priorityQueueIndex, io.netty.util.internal.DefaultPriorityQueue.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsTyped(io.netty.util.internal.PriorityQueueNode arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.PriorityQueueNode.priorityQueueIndex, io.netty.util.internal.DefaultPriorityQueue.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.PriorityQueueNode.priorityQueueIndex
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearIgnoringIndexes() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offer(io.netty.util.internal.PriorityQueueNode arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "e.priorityQueueIndex(): ", " (expected: ", ") + e: "
        // Вызовы методов: io.netty.util.internal.PriorityQueueNode.priorityQueueIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.internal.PriorityQueueNode poll() {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.util.internal.PriorityQueueNode.priorityQueueIndex, io.netty.util.internal.DefaultPriorityQueue.bubbleDown
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.internal.PriorityQueueNode peek() {
        // Байткод инструкций: 12
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.removeTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeTyped(io.netty.util.internal.PriorityQueueNode arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: io.netty.util.internal.PriorityQueueNode.priorityQueueIndex, io.netty.util.internal.DefaultPriorityQueue.contains, java.util.Comparator.compare, io.netty.util.internal.DefaultPriorityQueue.bubbleDown, io.netty.util.internal.DefaultPriorityQueue.bubbleUp и другие...
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue, io.netty.util.internal.DefaultPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void priorityChanged(io.netty.util.internal.PriorityQueueNode arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.util.internal.PriorityQueueNode.priorityQueueIndex, io.netty.util.internal.DefaultPriorityQueue.contains, io.netty.util.internal.DefaultPriorityQueue.bubbleDown, java.util.Comparator.compare, io.netty.util.internal.DefaultPriorityQueue.bubbleUp
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.queue, io.netty.util.internal.DefaultPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.queue, io.netty.util.internal.DefaultPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.getClass, java.util.Arrays.copyOf, java.lang.System.arraycopy
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue$PriorityQueueIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean contains(io.netty.util.internal.PriorityQueueNode arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void bubbleDown(int arg0, io.netty.util.internal.PriorityQueueNode arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: java.util.Comparator.compare, io.netty.util.internal.PriorityQueueNode.priorityQueueIndex и другие...
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size, io.netty.util.internal.DefaultPriorityQueue.queue, io.netty.util.internal.DefaultPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bubbleUp(int arg0, io.netty.util.internal.PriorityQueueNode arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Comparator.compare, io.netty.util.internal.PriorityQueueNode.priorityQueueIndex
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.queue, io.netty.util.internal.DefaultPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object poll() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void priorityChanged(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.priorityChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsTyped(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.containsTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeTyped(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.DefaultPriorityQueue.removeTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$100(io.netty.util.internal.DefaultPriorityQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.util.internal.PriorityQueueNode[] access$200(io.netty.util.internal.DefaultPriorityQueue arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.DefaultPriorityQueue.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
