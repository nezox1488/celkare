package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortHeapIndirectPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortHeapIndirectPriorityQueue extends it.unimi.dsi.fastutil.shorts.ShortHeapSemiIndirectPriorityQueue {

    // ========== ПОЛЯ ==========
    protected final int[] inv;

    // ========== МЕТОДЫ ==========

    public ShortHeapIndirectPriorityQueue(short[] arg0, int arg1, it.unimi.dsi.fastutil.shorts.ShortComparator arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapSemiIndirectPriorityQueue.<init>, java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.c, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapIndirectPriorityQueue(short[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapIndirectPriorityQueue(short[] arg0, it.unimi.dsi.fastutil.shorts.ShortComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapIndirectPriorityQueue(short[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapIndirectPriorityQueue(short[] arg0, int[] arg1, int arg2, it.unimi.dsi.fastutil.shorts.ShortComparator arg3) {
        // Байткод инструкций: 59
        // Строковые константы: "Index ", " appears twice in the heap"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapIndirectPriorityQueue(short[] arg0, int[] arg1, it.unimi.dsi.fastutil.shorts.ShortComparator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapIndirectPriorityQueue(short[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortHeapIndirectPriorityQueue(short[] arg0, int[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(int arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "Index ", " belongs to the queue"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.ints.IntArrays.grow и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int dequeue() {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortIndirectHeaps.downHeap и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIndirectHeaps.downHeap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changed(int arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "Index ", " does not belong to the queue"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.shorts.ShortIndirectHeaps.upHeap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void allChanged() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIndirectHeaps.makeHeap
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIndirectHeaps.upHeap, it.unimi.dsi.fastutil.shorts.ShortIndirectHeaps.downHeap и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.heap, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.refArray, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.size, it.unimi.dsi.fastutil.shorts.ShortHeapIndirectPriorityQueue.inv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
