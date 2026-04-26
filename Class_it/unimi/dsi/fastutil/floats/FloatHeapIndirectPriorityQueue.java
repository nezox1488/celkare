package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatHeapIndirectPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatHeapIndirectPriorityQueue extends it.unimi.dsi.fastutil.floats.FloatHeapSemiIndirectPriorityQueue {

    // ========== ПОЛЯ ==========
    protected final int[] inv;

    // ========== МЕТОДЫ ==========

    public FloatHeapIndirectPriorityQueue(float[] arg0, int arg1, it.unimi.dsi.fastutil.floats.FloatComparator arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapSemiIndirectPriorityQueue.<init>, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.c, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatHeapIndirectPriorityQueue(float[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatHeapIndirectPriorityQueue(float[] arg0, it.unimi.dsi.fastutil.floats.FloatComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatHeapIndirectPriorityQueue(float[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatHeapIndirectPriorityQueue(float[] arg0, int[] arg1, int arg2, it.unimi.dsi.fastutil.floats.FloatComparator arg3) {
        // Байткод инструкций: 59
        // Строковые константы: "Index ", " appears twice in the heap"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatHeapIndirectPriorityQueue(float[] arg0, int[] arg1, it.unimi.dsi.fastutil.floats.FloatComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatHeapIndirectPriorityQueue(float[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatHeapIndirectPriorityQueue(float[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "Index ", " belongs to the queue"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.ints.IntArrays.grow и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int dequeue() {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatIndirectHeaps.downHeap и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIndirectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changed(int arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "Index ", " does not belong to the queue"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.floats.FloatIndirectHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allChanged() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIndirectHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIndirectHeaps.upHeap, it.unimi.dsi.fastutil.floats.FloatIndirectHeaps.downHeap и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
