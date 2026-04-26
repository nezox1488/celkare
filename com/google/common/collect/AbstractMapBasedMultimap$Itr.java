package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapBasedMultimap$Itr.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractMapBasedMultimap$Itr implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final java.util.Iterator keyIterator;
    java.lang.Object key;
    java.util.Collection collection;
    java.util.Iterator valueIterator;
    final com.google.common.collect.AbstractMapBasedMultimap this$0;

    // ========== МЕТОДЫ ==========

    AbstractMapBasedMultimap$Itr(com.google.common.collect.AbstractMapBasedMultimap arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.AbstractMapBasedMultimap.access$000, java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.Iterators.emptyModifiableIterator
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$Itr.this$0, com.google.common.collect.AbstractMapBasedMultimap$Itr.keyIterator, com.google.common.collect.AbstractMapBasedMultimap$Itr.key, com.google.common.collect.AbstractMapBasedMultimap$Itr.collection, com.google.common.collect.AbstractMapBasedMultimap$Itr.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object output(java.lang.Object arg0, java.lang.Object arg1);

    public boolean hasNext() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$Itr.keyIterator, com.google.common.collect.AbstractMapBasedMultimap$Itr.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, java.util.Collection.iterator
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$Itr.valueIterator, com.google.common.collect.AbstractMapBasedMultimap$Itr.keyIterator, com.google.common.collect.AbstractMapBasedMultimap$Itr.key, com.google.common.collect.AbstractMapBasedMultimap$Itr.collection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Iterator.remove, java.util.Collection.isEmpty, com.google.common.collect.AbstractMapBasedMultimap.access$210
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$Itr.valueIterator, com.google.common.collect.AbstractMapBasedMultimap$Itr.collection, com.google.common.collect.AbstractMapBasedMultimap$Itr.keyIterator, com.google.common.collect.AbstractMapBasedMultimap$Itr.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
