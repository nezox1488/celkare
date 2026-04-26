package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortHeapPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortHeapPriorityQueue implements it.unimi.dsi.fastutil.shorts.ShortPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient short[] heap;
    protected int size;
    protected it.unimi.dsi.fastutil.shorts.ShortComparator field10;

    // ========== МЕТОДЫ ==========

    public ShortHeapPriorityQueue(int arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(it.unimi.dsi.fastutil.shorts.ShortComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(short[] arg0, int arg1, it.unimi.dsi.fastutil.shorts.ShortComparator arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>, it.unimi.dsi.fastutil.shorts.ShortHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(short[] arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(short[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(short[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(it.unimi.dsi.fastutil.shorts.ShortCollection arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.toShortArray, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(java.util.Collection arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>, java.util.Collection.iterator, java.util.Iterator.next, java.lang.Short.shortValue
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapPriorityQueue(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(short arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.grow, it.unimi.dsi.fastutil.shorts.ShortHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short dequeueShort() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short firstShort() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
