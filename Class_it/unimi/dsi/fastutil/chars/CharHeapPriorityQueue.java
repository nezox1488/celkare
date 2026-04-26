package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharHeapPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CharHeapPriorityQueue implements it.unimi.dsi.fastutil.chars.CharPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient char[] heap;
    protected int size;
    protected it.unimi.dsi.fastutil.chars.CharComparator field10;

    // ========== МЕТОДЫ ==========

    public CharHeapPriorityQueue(int arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(it.unimi.dsi.fastutil.chars.CharComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(char[] arg0, int arg1, it.unimi.dsi.fastutil.chars.CharComparator arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>, it.unimi.dsi.fastutil.chars.CharHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(char[] arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(char[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(it.unimi.dsi.fastutil.chars.CharCollection arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.toCharArray, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(it.unimi.dsi.fastutil.chars.CharCollection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(java.util.Collection arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>, java.util.Collection.iterator, java.util.Iterator.next, java.lang.Character.charValue
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharHeapPriorityQueue(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(char arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.grow, it.unimi.dsi.fastutil.chars.CharHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char dequeueChar() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char firstChar() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void changed() {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.heap, it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHeapPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
