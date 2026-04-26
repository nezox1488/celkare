package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedListMultimap$ValueForKeyIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LinkedListMultimap$ValueForKeyIterator implements java.util.ListIterator {

    // ========== ПОЛЯ ==========
    final java.lang.Object key;
    int nextIndex;
    com.google.common.collect.LinkedListMultimap$Node next;
    com.google.common.collect.LinkedListMultimap$Node current;
    com.google.common.collect.LinkedListMultimap$Node previous;
    final com.google.common.collect.LinkedListMultimap this$0;

    // ========== МЕТОДЫ ==========

    LinkedListMultimap$ValueForKeyIterator(com.google.common.collect.LinkedListMultimap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.LinkedListMultimap.access$600, java.util.Map.get
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.this$0, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.key, com.google.common.collect.LinkedListMultimap$KeyList.head, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinkedListMultimap$ValueForKeyIterator(com.google.common.collect.LinkedListMultimap arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.LinkedListMultimap.access$600, java.util.Map.get, com.google.common.base.Preconditions.checkPositionIndex, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.previous и другие...
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.this$0, com.google.common.collect.LinkedListMultimap$KeyList.count, com.google.common.collect.LinkedListMultimap$KeyList.tail, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.previous, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.access$300
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.next, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.current, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.previous, com.google.common.collect.LinkedListMultimap$Node.nextSibling, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.access$300
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.previous, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.current, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.next, com.google.common.collect.LinkedListMultimap$Node.previousSibling, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.LinkedListMultimap.access$400
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.current, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.next, com.google.common.collect.LinkedListMultimap$Node.previousSibling, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.previous, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.current, com.google.common.collect.LinkedListMultimap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.access$700
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.this$0, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.key, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.next, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.previous, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
