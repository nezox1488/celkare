package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MinMaxPriorityQueue$Heap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MinMaxPriorityQueue$Heap {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Ordering ordering;
    com.google.common.collect.MinMaxPriorityQueue$Heap otherHeap;
    final com.google.common.collect.MinMaxPriorityQueue this$0;

    // ========== МЕТОДЫ ==========

    MinMaxPriorityQueue$Heap(com.google.common.collect.MinMaxPriorityQueue arg0, com.google.common.collect.Ordering arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0, com.google.common.collect.MinMaxPriorityQueue$Heap.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int compareElements(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.Ordering.compare
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.ordering, com.google.common.collect.MinMaxPriorityQueue$Heap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.MinMaxPriorityQueue$MoveDesc tryCrossOverAndBubbleUp(int arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.crossOver, com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.MinMaxPriorityQueue$Heap.getParentIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.bubbleUpAlternatingLevels, com.google.common.collect.MinMaxPriorityQueue$MoveDesc.<init>
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0, com.google.common.collect.MinMaxPriorityQueue$Heap.otherHeap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void bubbleUp(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.crossOverUp, com.google.common.collect.MinMaxPriorityQueue$Heap.bubbleUpAlternatingLevels
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.otherHeap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int bubbleUpAlternatingLevels(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.getGrandparentIndex, com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.Ordering.compare, com.google.common.collect.MinMaxPriorityQueue.access$500
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0, com.google.common.collect.MinMaxPriorityQueue$Heap.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findMin(int arg0, int arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.access$600, com.google.common.base.Preconditions.checkState, java.lang.Math.min, com.google.common.collect.MinMaxPriorityQueue$Heap.compareElements
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findMinChild(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.getLeftChildIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.findMin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findMinGrandChild(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.getLeftChildIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.findMin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int crossOverUp(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.access$500, com.google.common.collect.MinMaxPriorityQueue$Heap.getParentIndex, com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.MinMaxPriorityQueue$Heap.getRightChildIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.getLeftChildIndex и другие...
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0, com.google.common.collect.MinMaxPriorityQueue$Heap.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int swapWithConceptuallyLastElement(java.lang.Object arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.access$600, com.google.common.collect.MinMaxPriorityQueue$Heap.getParentIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.getRightChildIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.getLeftChildIndex, com.google.common.collect.MinMaxPriorityQueue.elementData и другие...
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0, com.google.common.collect.MinMaxPriorityQueue$Heap.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int crossOver(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.findMinChild, com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.Ordering.compare, com.google.common.collect.MinMaxPriorityQueue.access$500, com.google.common.collect.MinMaxPriorityQueue$Heap.crossOverUp
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.ordering, com.google.common.collect.MinMaxPriorityQueue$Heap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int fillHoleAt(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.findMinGrandChild, com.google.common.collect.MinMaxPriorityQueue.access$500, com.google.common.collect.MinMaxPriorityQueue.elementData
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean verifyIndex(int arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.getLeftChildIndex, com.google.common.collect.MinMaxPriorityQueue.access$600, com.google.common.collect.MinMaxPriorityQueue$Heap.compareElements, com.google.common.collect.MinMaxPriorityQueue$Heap.getRightChildIndex, com.google.common.collect.MinMaxPriorityQueue$Heap.getParentIndex и другие...
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$Heap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int getLeftChildIndex(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getRightChildIndex(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getParentIndex(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getGrandparentIndex(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.getParentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$400(com.google.common.collect.MinMaxPriorityQueue$Heap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$Heap.verifyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
