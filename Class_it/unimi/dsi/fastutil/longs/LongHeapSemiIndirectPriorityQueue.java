package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongHeapSemiIndirectPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongHeapSemiIndirectPriorityQueue implements it.unimi.dsi.fastutil.longs.LongIndirectPriorityQueue {

    // ========== ПОЛЯ ==========
    protected final long[] refArray;
    protected int[] heap;
    protected int size;
    protected it.unimi.dsi.fastutil.longs.LongComparator field10;

    // ========== МЕТОДЫ ==========

    public LongHeapSemiIndirectPriorityQueue(long[] arg0, int arg1, it.unimi.dsi.fastutil.longs.LongComparator arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongHeapSemiIndirectPriorityQueue(long[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongHeapSemiIndirectPriorityQueue(long[] arg0, it.unimi.dsi.fastutil.longs.LongComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongHeapSemiIndirectPriorityQueue(long[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongHeapSemiIndirectPriorityQueue(long[] arg0, int[] arg1, int arg2, it.unimi.dsi.fastutil.longs.LongComparator arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.<init>, it.unimi.dsi.fastutil.longs.LongSemiIndirectHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongHeapSemiIndirectPriorityQueue(long[] arg0, int[] arg1, it.unimi.dsi.fastutil.longs.LongComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongHeapSemiIndirectPriorityQueue(long[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongHeapSemiIndirectPriorityQueue(long[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureElement(int arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.ensureElement, it.unimi.dsi.fastutil.ints.IntArrays.grow, it.unimi.dsi.fastutil.longs.LongSemiIndirectHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int dequeue() {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongSemiIndirectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int first() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongSemiIndirectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allChanged() {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongSemiIndirectHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int front(int[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongSemiIndirectHeaps.front
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.c, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHeapSemiIndirectPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
