package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Lists$ReverseList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Lists$ReverseList$1 implements java.util.ListIterator {

    // ========== ПОЛЯ ==========
    boolean canRemoveOrSet;
    final java.util.ListIterator val$forwardIterator;
    final com.google.common.collect.Lists$ReverseList this$0;

    // ========== МЕТОДЫ ==========

    Lists$ReverseList$1(com.google.common.collect.Lists$ReverseList arg0, java.util.ListIterator arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.this$0, com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.ListIterator.add, java.util.ListIterator.previous
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.val$forwardIterator, com.google.common.collect.Lists$ReverseList$1.canRemoveOrSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ListIterator.hasPrevious
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ListIterator.hasNext
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Lists$ReverseList$1.hasNext, java.util.NoSuchElementException.<init>, java.util.ListIterator.previous
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.canRemoveOrSet, com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.ListIterator.nextIndex, com.google.common.collect.Lists$ReverseList.access$000
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.this$0, com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Lists$ReverseList$1.hasPrevious, java.util.NoSuchElementException.<init>, java.util.ListIterator.next
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.canRemoveOrSet, com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Lists$ReverseList$1.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, java.util.ListIterator.remove
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.canRemoveOrSet, com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.util.ListIterator.set
        // Доступ к полям: com.google.common.collect.Lists$ReverseList$1.canRemoveOrSet, com.google.common.collect.Lists$ReverseList$1.val$forwardIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
