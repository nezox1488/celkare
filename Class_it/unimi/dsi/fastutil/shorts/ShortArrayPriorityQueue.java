package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortArrayPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortArrayPriorityQueue implements it.unimi.dsi.fastutil.shorts.ShortPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient short[] array;
    protected int size;
    protected it.unimi.dsi.fastutil.shorts.ShortComparator field10;
    protected transient int firstIndex;
    protected transient boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public ShortArrayPriorityQueue(int arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayPriorityQueue(it.unimi.dsi.fastutil.shorts.ShortComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayPriorityQueue(short[] arg0, int arg1, it.unimi.dsi.fastutil.shorts.ShortComparator arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayPriorityQueue(short[] arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayPriorityQueue(short[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayPriorityQueue(short[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 69
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.firstIndex, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(short arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.grow, it.unimi.dsi.fastutil.shorts.ShortComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.c, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.firstIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short dequeueShort() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short firstShort() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
