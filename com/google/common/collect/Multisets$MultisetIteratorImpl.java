package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multisets$MultisetIteratorImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Multisets$MultisetIteratorImpl implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.Multiset multiset;
    private final java.util.Iterator entryIterator;
    private com.google.common.collect.Multiset$Entry currentEntry;
    private int laterCount;
    private int totalCount;
    private boolean canRemove;

    // ========== МЕТОДЫ ==========

    Multisets$MultisetIteratorImpl(com.google.common.collect.Multiset arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.Multisets$MultisetIteratorImpl.multiset, com.google.common.collect.Multisets$MultisetIteratorImpl.entryIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.Multisets$MultisetIteratorImpl.laterCount, com.google.common.collect.Multisets$MultisetIteratorImpl.entryIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.collect.Multisets$MultisetIteratorImpl.hasNext, java.util.NoSuchElementException.<init>, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getCount, com.google.common.collect.Multiset$Entry.getElement
        // Доступ к полям: com.google.common.collect.Multisets$MultisetIteratorImpl.laterCount, com.google.common.collect.Multisets$MultisetIteratorImpl.entryIterator, com.google.common.collect.Multisets$MultisetIteratorImpl.currentEntry, com.google.common.collect.Multisets$MultisetIteratorImpl.totalCount, com.google.common.collect.Multisets$MultisetIteratorImpl.canRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, java.util.Iterator.remove, com.google.common.collect.Multiset$Entry.getElement, com.google.common.collect.Multiset.remove
        // Доступ к полям: com.google.common.collect.Multisets$MultisetIteratorImpl.canRemove, com.google.common.collect.Multisets$MultisetIteratorImpl.totalCount, com.google.common.collect.Multisets$MultisetIteratorImpl.entryIterator, com.google.common.collect.Multisets$MultisetIteratorImpl.multiset, com.google.common.collect.Multisets$MultisetIteratorImpl.currentEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
