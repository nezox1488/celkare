package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeMultiset$3.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class TreeMultiset$3 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    com.google.common.collect.TreeMultiset$AvlNode current;
    com.google.common.collect.Multiset$Entry prevEntry;
    final com.google.common.collect.TreeMultiset this$0;

    // ========== МЕТОДЫ ==========

    TreeMultiset$3(com.google.common.collect.TreeMultiset arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.TreeMultiset.access$1600
        // Доступ к полям: com.google.common.collect.TreeMultiset$3.this$0, com.google.common.collect.TreeMultiset$3.current, com.google.common.collect.TreeMultiset$3.prevEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.TreeMultiset.access$1300, com.google.common.collect.TreeMultiset$AvlNode.getElement, com.google.common.collect.GeneralRange.tooLow
        // Доступ к полям: com.google.common.collect.TreeMultiset$3.current, com.google.common.collect.TreeMultiset$3.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Multiset$Entry next() {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.collect.TreeMultiset$3.hasNext, java.util.NoSuchElementException.<init>, com.google.common.collect.TreeMultiset.access$1400, com.google.common.collect.TreeMultiset$AvlNode.access$1100, com.google.common.collect.TreeMultiset.access$1500
        // Доступ к полям: com.google.common.collect.TreeMultiset$3.this$0, com.google.common.collect.TreeMultiset$3.current, com.google.common.collect.TreeMultiset$3.prevEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.Multiset$Entry.getElement, com.google.common.collect.TreeMultiset.setCount
        // Доступ к полям: com.google.common.collect.TreeMultiset$3.prevEntry, com.google.common.collect.TreeMultiset$3.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeMultiset$3.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
