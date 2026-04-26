package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMultimap$Itr.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ImmutableMultimap$Itr extends com.google.common.collect.UnmodifiableIterator {

    // ========== ПОЛЯ ==========
    final java.util.Iterator mapIterator;
    java.lang.Object key;
    java.util.Iterator valueIterator;
    final com.google.common.collect.ImmutableMultimap this$0;

    // ========== МЕТОДЫ ==========

    private ImmutableMultimap$Itr(com.google.common.collect.ImmutableMultimap arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>, com.google.common.collect.ImmutableMultimap.asMap, com.google.common.collect.ImmutableMap.entrySet, com.google.common.collect.ImmutableSet.iterator, com.google.common.collect.Iterators.emptyIterator
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Itr.this$0, com.google.common.collect.ImmutableMultimap$Itr.mapIterator, com.google.common.collect.ImmutableMultimap$Itr.key, com.google.common.collect.ImmutableMultimap$Itr.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object output(java.lang.Object arg0, java.lang.Object arg1);

    public boolean hasNext() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Itr.mapIterator, com.google.common.collect.ImmutableMultimap$Itr.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, java.util.Collection.iterator
        // Доступ к полям: com.google.common.collect.ImmutableMultimap$Itr.valueIterator, com.google.common.collect.ImmutableMultimap$Itr.mapIterator, com.google.common.collect.ImmutableMultimap$Itr.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableMultimap$Itr(com.google.common.collect.ImmutableMultimap arg0, com.google.common.collect.ImmutableMultimap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMultimap$Itr.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
