package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteHeapPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteHeapPriorityQueue implements it.unimi.dsi.fastutil.bytes.BytePriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient byte[] heap;
    protected int size;
    protected it.unimi.dsi.fastutil.bytes.ByteComparator field10;

    // ========== МЕТОДЫ ==========

    public ByteHeapPriorityQueue(int arg0, it.unimi.dsi.fastutil.bytes.ByteComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(it.unimi.dsi.fastutil.bytes.ByteComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(byte[] arg0, int arg1, it.unimi.dsi.fastutil.bytes.ByteComparator arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>, it.unimi.dsi.fastutil.bytes.ByteHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(byte[] arg0, it.unimi.dsi.fastutil.bytes.ByteComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(byte[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(it.unimi.dsi.fastutil.bytes.ByteCollection arg0, it.unimi.dsi.fastutil.bytes.ByteComparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.toByteArray, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(java.util.Collection arg0, it.unimi.dsi.fastutil.bytes.ByteComparator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>, java.util.Collection.iterator, java.util.Iterator.next, java.lang.Byte.byteValue
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteHeapPriorityQueue(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(byte arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.grow, it.unimi.dsi.fastutil.bytes.ByteHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte dequeueByte() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte firstByte() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.heap, it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHeapPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
