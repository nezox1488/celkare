package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/DescendingMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class DescendingMultiset extends com.google.common.collect.ForwardingMultiset implements com.google.common.collect.SortedMultiset {

    // ========== ПОЛЯ ==========
    private transient java.util.Comparator comparator;
    private transient java.util.NavigableSet elementSet;
    private transient java.util.Set entrySet;

    // ========== МЕТОДЫ ==========

    DescendingMultiset() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.SortedMultiset forwardMultiset();

    public java.util.Comparator comparator() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.comparator, com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.reverse
        // Доступ к полям: com.google.common.collect.DescendingMultiset.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet elementSet() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.SortedMultisets$NavigableElementSet.<init>
        // Доступ к полям: com.google.common.collect.DescendingMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollFirstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.pollLastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollLastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.pollFirstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset headMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.tailMultiset, com.google.common.collect.SortedMultiset.descendingMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset subMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.subMultiset, com.google.common.collect.SortedMultiset.descendingMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset tailMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.headMultiset, com.google.common.collect.SortedMultiset.descendingMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.Multiset delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset descendingMultiset() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry firstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry lastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.DescendingMultiset.forwardMultiset, com.google.common.collect.SortedMultiset.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Iterator entryIterator();

    public java.util.Set entrySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.DescendingMultiset.createEntrySet
        // Доступ к полям: com.google.common.collect.DescendingMultiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createEntrySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.DescendingMultiset$1EntrySetImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multisets.iteratorImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DescendingMultiset.standardToArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.DescendingMultiset.standardToArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.DescendingMultiset.entrySet, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DescendingMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DescendingMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DescendingMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DescendingMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
