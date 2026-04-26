package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapBasedMultiset$MapBasedMultisetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractMapBasedMultiset$MapBasedMultisetIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final java.util.Iterator entryIterator;
    java.util.Map$Entry currentEntry;
    int occurrencesLeft;
    boolean canRemove;
    final com.google.common.collect.AbstractMapBasedMultiset this$0;

    // ========== МЕТОДЫ ==========

    AbstractMapBasedMultiset$MapBasedMultisetIterator(com.google.common.collect.AbstractMapBasedMultiset arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.AbstractMapBasedMultiset.access$000, java.util.Map.entrySet, java.util.Set.iterator
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.this$0, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.entryIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.occurrencesLeft, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.entryIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Iterator.next, java.util.Map$Entry.getValue, com.google.common.collect.Count.get, java.util.Map$Entry.getKey
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.occurrencesLeft, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.entryIterator, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.currentEntry, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.canRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, java.util.Map$Entry.getValue, com.google.common.collect.Count.get, java.util.ConcurrentModificationException.<init>, com.google.common.collect.Count.addAndGet
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.canRemove, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.currentEntry, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.entryIterator, com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
