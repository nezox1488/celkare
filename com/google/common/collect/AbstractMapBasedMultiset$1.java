package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapBasedMultiset$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractMapBasedMultiset$1 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    java.util.Map$Entry toRemove;
    final java.util.Iterator val$backingEntries;
    final com.google.common.collect.AbstractMapBasedMultiset this$0;

    // ========== МЕТОДЫ ==========

    AbstractMapBasedMultiset$1(com.google.common.collect.AbstractMapBasedMultiset arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$1.this$0, com.google.common.collect.AbstractMapBasedMultiset$1.val$backingEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$1.val$backingEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Multiset$Entry next() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Iterator.next, com.google.common.collect.AbstractMapBasedMultiset$1$1.<init>
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$1.val$backingEntries, com.google.common.collect.AbstractMapBasedMultiset$1.toRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.AbstractMapBasedMultiset.access$100, java.util.Map$Entry.getValue, com.google.common.collect.Count.getAndSet, com.google.common.collect.AbstractMapBasedMultiset.access$102
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$1.toRemove, com.google.common.collect.AbstractMapBasedMultiset$1.this$0, com.google.common.collect.AbstractMapBasedMultiset$1.val$backingEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset$1.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
