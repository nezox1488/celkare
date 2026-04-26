package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedListMultimap$NodeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LinkedListMultimap$NodeIterator implements java.util.ListIterator {

    // ========== ПОЛЯ ==========
    int nextIndex;
    com.google.common.collect.LinkedListMultimap$Node next;
    com.google.common.collect.LinkedListMultimap$Node current;
    com.google.common.collect.LinkedListMultimap$Node previous;
    int expectedModCount;
    final com.google.common.collect.LinkedListMultimap this$0;

    // ========== МЕТОДЫ ==========

    LinkedListMultimap$NodeIterator(com.google.common.collect.LinkedListMultimap arg0, int arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.LinkedListMultimap.access$000, com.google.common.collect.LinkedListMultimap.size, com.google.common.base.Preconditions.checkPositionIndex, com.google.common.collect.LinkedListMultimap.access$100 и другие...
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.this$0, com.google.common.collect.LinkedListMultimap$NodeIterator.expectedModCount, com.google.common.collect.LinkedListMultimap$NodeIterator.previous, com.google.common.collect.LinkedListMultimap$NodeIterator.nextIndex, com.google.common.collect.LinkedListMultimap$NodeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkForConcurrentModification() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.access$000, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.this$0, com.google.common.collect.LinkedListMultimap$NodeIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.checkForConcurrentModification
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.LinkedListMultimap$Node next() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.checkForConcurrentModification, com.google.common.collect.LinkedListMultimap.access$300
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.next, com.google.common.collect.LinkedListMultimap$NodeIterator.current, com.google.common.collect.LinkedListMultimap$NodeIterator.previous, com.google.common.collect.LinkedListMultimap$Node.next, com.google.common.collect.LinkedListMultimap$NodeIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 49
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.checkForConcurrentModification, com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.LinkedListMultimap.access$400, com.google.common.collect.LinkedListMultimap.access$000
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.current, com.google.common.collect.LinkedListMultimap$NodeIterator.next, com.google.common.collect.LinkedListMultimap$Node.previous, com.google.common.collect.LinkedListMultimap$NodeIterator.previous, com.google.common.collect.LinkedListMultimap$NodeIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.checkForConcurrentModification
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.LinkedListMultimap$Node previous() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.checkForConcurrentModification, com.google.common.collect.LinkedListMultimap.access$300
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.previous, com.google.common.collect.LinkedListMultimap$NodeIterator.current, com.google.common.collect.LinkedListMultimap$NodeIterator.next, com.google.common.collect.LinkedListMultimap$Node.previous, com.google.common.collect.LinkedListMultimap$NodeIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(java.util.Map$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.util.Map$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setValue(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$NodeIterator.current, com.google.common.collect.LinkedListMultimap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$NodeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
