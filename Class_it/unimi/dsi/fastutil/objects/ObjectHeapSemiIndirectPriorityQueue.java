package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectHeapSemiIndirectPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectHeapSemiIndirectPriorityQueue implements it.unimi.dsi.fastutil.IndirectPriorityQueue {

    // ========== ПОЛЯ ==========
    protected final java.lang.Object[] refArray;
    protected int[] heap;
    protected int size;
    protected java.util.Comparator field10;

    // ========== МЕТОДЫ ==========

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0, int arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.<init>, it.unimi.dsi.fastutil.objects.ObjectSemiIndirectHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapSemiIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureElement(int arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.ensureElement, it.unimi.dsi.fastutil.ints.IntArrays.grow, it.unimi.dsi.fastutil.objects.ObjectSemiIndirectHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int dequeue() {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectSemiIndirectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int first() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectSemiIndirectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allChanged() {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectSemiIndirectHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int front(int[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectSemiIndirectHeaps.front
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.c, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectHeapSemiIndirectPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
