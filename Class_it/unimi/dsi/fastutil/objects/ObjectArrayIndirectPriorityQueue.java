package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectArrayIndirectPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectArrayIndirectPriorityQueue implements it.unimi.dsi.fastutil.IndirectPriorityQueue {

    // ========== ПОЛЯ ==========
    protected java.lang.Object[] refArray;
    protected int[] array;
    protected int size;
    protected java.util.Comparator field10;
    protected int firstIndex;
    protected boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0, int arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayIndirectPriorityQueue(java.lang.Object[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndex, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findLast() {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureElement(int arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Index (", ") is negative", "Index (" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.ensureElement, it.unimi.dsi.fastutil.ints.IntArrays.grow, java.lang.Comparable.compareTo, java.util.Comparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.c, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.refArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int dequeue() {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int first() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int last() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.findLast
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changed(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.ensureElement
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndex, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allChanged() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.ensureElement, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int front(int[] arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.findFirst, java.lang.Object.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.objects.ObjectArrayIndirectPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
