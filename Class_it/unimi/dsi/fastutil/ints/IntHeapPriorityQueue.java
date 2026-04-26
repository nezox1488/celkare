package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntHeapPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntHeapPriorityQueue implements it.unimi.dsi.fastutil.ints.IntPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient int[] heap;
    protected int size;
    protected it.unimi.dsi.fastutil.ints.IntComparator field10;

    // ========== МЕТОДЫ ==========

    public IntHeapPriorityQueue(int arg0, it.unimi.dsi.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(it.unimi.dsi.fastutil.ints.IntComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(int[] arg0, int arg1, it.unimi.dsi.fastutil.ints.IntComparator arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>, it.unimi.dsi.fastutil.ints.IntHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(int[] arg0, it.unimi.dsi.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(int[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(it.unimi.dsi.fastutil.ints.IntCollection arg0, it.unimi.dsi.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.toIntArray, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(it.unimi.dsi.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(java.util.Collection arg0, it.unimi.dsi.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>, java.util.Collection.iterator, java.util.Iterator.next, java.lang.Integer.intValue
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntHeapPriorityQueue(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.grow, it.unimi.dsi.fastutil.ints.IntHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int dequeueInt() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int firstInt() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.heap, it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHeapPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
