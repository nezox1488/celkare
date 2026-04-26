package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/SortedMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface SortedMultiset implements com.google.common.collect.SortedMultisetBridge, com.google.common.collect.SortedIterable {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Comparator comparator();

    public abstract com.google.common.collect.Multiset$Entry firstEntry();

    public abstract com.google.common.collect.Multiset$Entry lastEntry();

    public abstract com.google.common.collect.Multiset$Entry pollFirstEntry();

    public abstract com.google.common.collect.Multiset$Entry pollLastEntry();

    public abstract java.util.NavigableSet elementSet();

    public abstract java.util.Set entrySet();

    public abstract java.util.Iterator iterator();

    public abstract com.google.common.collect.SortedMultiset descendingMultiset();

    public abstract com.google.common.collect.SortedMultiset headMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1);

    public abstract com.google.common.collect.SortedMultiset subMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3);

    public abstract com.google.common.collect.SortedMultiset tailMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1);

    public java.util.SortedSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
