package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractSortedMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractSortedMultiset extends com.google.common.collect.AbstractMultiset implements com.google.common.collect.SortedMultiset {

    // ========== ПОЛЯ ==========
    final java.util.Comparator comparator;
    private transient com.google.common.collect.SortedMultiset descendingMultiset;

    // ========== МЕТОДЫ ==========

    AbstractSortedMultiset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.AbstractSortedMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractSortedMultiset(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.AbstractMultiset.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.AbstractSortedMultiset.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.NavigableSet elementSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.NavigableSet createElementSet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.SortedMultisets$NavigableElementSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractSortedMultiset.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry firstEntry() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.entryIterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry lastEntry() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.descendingEntryIterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollFirstEntry() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.entryIterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getElement, com.google.common.collect.Multiset$Entry.getCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollLastEntry() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.descendingEntryIterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getElement, com.google.common.collect.Multiset$Entry.getCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset subMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.AbstractSortedMultiset.tailMultiset, com.google.common.collect.SortedMultiset.headMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Iterator descendingEntryIterator();

    java.util.Iterator descendingIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.descendingMultiset, com.google.common.collect.Multisets.iteratorImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset descendingMultiset() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.createDescendingMultiset
        // Доступ к полям: com.google.common.collect.AbstractSortedMultiset.descendingMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.SortedMultiset createDescendingMultiset() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset$1DescendingMultisetImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createElementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.createElementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
