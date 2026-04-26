package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectHeapPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectHeapPriorityQueue implements it.unimi.dsi.fastutil.PriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient java.lang.Object[] heap;
    protected int size;
    protected java.util.Comparator field10;

    // ========== МЕТОДЫ ==========

    public ObjectHeapPriorityQueue(int arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(java.lang.Object[] arg0, int arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>, it.unimi.dsi.fastutil.objects.ObjectHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(java.util.Collection arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collection.toArray, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectHeapPriorityQueue(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.grow, it.unimi.dsi.fastutil.objects.ObjectHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object dequeue() {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void changed() {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.heap, it.unimi.dsi.fastutil.objects.ObjectHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
