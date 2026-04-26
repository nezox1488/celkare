package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortArrayIndirectPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortArrayIndirectPriorityQueue implements it.unimi.dsi.fastutil.shorts.ShortIndirectPriorityQueue {

    // ========== ПОЛЯ ==========
    protected short[] refArray;
    protected int[] array;
    protected int size;
    protected it.unimi.dsi.fastutil.shorts.ShortComparator field10;
    protected int firstIndex;
    protected boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public ShortArrayIndirectPriorityQueue(short[] arg0, int arg1, it.unimi.dsi.fastutil.shorts.ShortComparator arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayIndirectPriorityQueue(short[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayIndirectPriorityQueue(short[] arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayIndirectPriorityQueue(short[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayIndirectPriorityQueue(short[] arg0, int[] arg1, int arg2, it.unimi.dsi.fastutil.shorts.ShortComparator arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayIndirectPriorityQueue(short[] arg0, int[] arg1, it.unimi.dsi.fastutil.shorts.ShortComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayIndirectPriorityQueue(short[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayIndirectPriorityQueue(short[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 84
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndex, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findLast() {
        // Байткод инструкций: 71
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureElement(int arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.ensureElement, it.unimi.dsi.fastutil.ints.IntArrays.grow, it.unimi.dsi.fastutil.shorts.ShortComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.c, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int dequeue() {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int first() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int last() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.findLast
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changed(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.ensureElement
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndex, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allChanged() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.ensureElement, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int front(int[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayIndirectPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
