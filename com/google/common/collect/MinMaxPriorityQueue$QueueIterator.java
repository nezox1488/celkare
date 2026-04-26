package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MinMaxPriorityQueue$QueueIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MinMaxPriorityQueue$QueueIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private int cursor;
    private int nextCursor;
    private int expectedModCount;
    private java.util.Queue forgetMeNot;
    private java.util.List skipMe;
    private java.lang.Object lastFromForgetMeNot;
    private boolean canRemove;
    final com.google.common.collect.MinMaxPriorityQueue this$0;

    // ========== МЕТОДЫ ==========

    private MinMaxPriorityQueue$QueueIterator(com.google.common.collect.MinMaxPriorityQueue arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.MinMaxPriorityQueue.access$700
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.this$0, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.cursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.nextCursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.checkModCount, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.nextNotInSkipMe, com.google.common.collect.MinMaxPriorityQueue.size, java.util.Queue.isEmpty
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.cursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.nextCursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.this$0, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.forgetMeNot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 56
        // Строковые константы: "iterator moved past last eleme..."
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.checkModCount, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.nextNotInSkipMe, com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.elementData, java.util.Queue.poll и другие...
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.cursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.nextCursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.this$0, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.canRemove, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.forgetMeNot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 95
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.checkModCount, com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.removeAt, java.util.ArrayDeque.<init> и другие...
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.canRemove, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.expectedModCount, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.cursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.this$0, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.forgetMeNot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean foundAndRemovedExactReference(java.lang.Iterable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Iterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeExact(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.access$600, com.google.common.collect.MinMaxPriorityQueue.access$500, com.google.common.collect.MinMaxPriorityQueue.removeAt
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void checkModCount() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.access$700, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.this$0, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void nextNotInSkipMe(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue.size, com.google.common.collect.MinMaxPriorityQueue.elementData, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.foundAndRemovedExactReference
        // Доступ к полям: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.nextCursor, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.skipMe, com.google.common.collect.MinMaxPriorityQueue$QueueIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    MinMaxPriorityQueue$QueueIterator(com.google.common.collect.MinMaxPriorityQueue arg0, com.google.common.collect.MinMaxPriorityQueue$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MinMaxPriorityQueue$QueueIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
