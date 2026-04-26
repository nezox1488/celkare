package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/UnmodifiableSortedMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class UnmodifiableSortedMultiset extends com.google.common.collect.Multisets$UnmodifiableMultiset implements com.google.common.collect.SortedMultiset {

    // ========== ПОЛЯ ==========
    private transient com.google.common.collect.UnmodifiableSortedMultiset descendingMultiset;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    UnmodifiableSortedMultiset(com.google.common.collect.SortedMultiset arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets$UnmodifiableMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.google.common.collect.SortedMultiset delegate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.NavigableSet createElementSet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.elementSet, com.google.common.collect.Sets.unmodifiableNavigableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet elementSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets$UnmodifiableMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset descendingMultiset() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.descendingMultiset, com.google.common.collect.UnmodifiableSortedMultiset.<init>
        // Доступ к полям: com.google.common.collect.UnmodifiableSortedMultiset.descendingMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry firstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry lastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollFirstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollLastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset headMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.headMultiset, com.google.common.collect.Multisets.unmodifiableSortedMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset subMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.subMultiset, com.google.common.collect.Multisets.unmodifiableSortedMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset tailMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate, com.google.common.collect.SortedMultiset.tailMultiset, com.google.common.collect.Multisets.unmodifiableSortedMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createElementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.createElementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.Multiset delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.UnmodifiableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
