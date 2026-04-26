package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntArrayPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntArrayPriorityQueue implements it.unimi.dsi.fastutil.ints.IntPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient int[] array;
    protected int size;
    protected it.unimi.dsi.fastutil.ints.IntComparator field10;
    protected transient int firstIndex;
    protected transient boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public IntArrayPriorityQueue(int arg0, it.unimi.dsi.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayPriorityQueue(it.unimi.dsi.fastutil.ints.IntComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayPriorityQueue(int[] arg0, int arg1, it.unimi.dsi.fastutil.ints.IntComparator arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayPriorityQueue(int[] arg0, it.unimi.dsi.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayPriorityQueue(int[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayPriorityQueue(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 69
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.firstIndex, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.grow, it.unimi.dsi.fastutil.ints.IntComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.c, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.firstIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int dequeueInt() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int firstInt() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.array, it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
