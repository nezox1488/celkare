package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatArrayIndirectPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatArrayIndirectPriorityQueue implements it.unimi.dsi.fastutil.floats.FloatIndirectPriorityQueue {

    // ========== ПОЛЯ ==========
    protected float[] refArray;
    protected int[] array;
    protected int size;
    protected it.unimi.dsi.fastutil.floats.FloatComparator field10;
    protected int firstIndex;
    protected boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public FloatArrayIndirectPriorityQueue(float[] arg0, int arg1, it.unimi.dsi.fastutil.floats.FloatComparator arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayIndirectPriorityQueue(float[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayIndirectPriorityQueue(float[] arg0, it.unimi.dsi.fastutil.floats.FloatComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayIndirectPriorityQueue(float[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayIndirectPriorityQueue(float[] arg0, int[] arg1, int arg2, it.unimi.dsi.fastutil.floats.FloatComparator arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayIndirectPriorityQueue(float[] arg0, int[] arg1, it.unimi.dsi.fastutil.floats.FloatComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayIndirectPriorityQueue(float[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayIndirectPriorityQueue(float[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndex, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findLast() {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureElement(int arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.ensureElement, it.unimi.dsi.fastutil.ints.IntArrays.grow, java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.c, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int dequeue() {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int first() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int last() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.findLast
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changed(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.ensureElement
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndex, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allChanged() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.ensureElement, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int front(int[] arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.findFirst, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayIndirectPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
