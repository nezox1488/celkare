package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingSortedMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingSortedMultiset extends com.google.common.collect.ForwardingMultiset implements com.google.common.collect.SortedMultiset {

    // ========== МЕТОДЫ ==========

    protected ForwardingSortedMultiset() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.google.common.collect.SortedMultiset delegate();

    public java.util.NavigableSet elementSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset descendingMultiset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.descendingMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry firstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.Multiset$Entry standardFirstEntry() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry lastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.Multiset$Entry standardLastEntry() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.descendingMultiset, com.google.common.collect.SortedMultiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollFirstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.pollFirstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.Multiset$Entry standardPollFirstEntry() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollLastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.pollLastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.Multiset$Entry standardPollLastEntry() {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.descendingMultiset, com.google.common.collect.SortedMultiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset headMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.headMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset subMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.subMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.SortedMultiset standardSubMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.tailMultiset, com.google.common.collect.SortedMultiset.headMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset tailMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate, com.google.common.collect.SortedMultiset.tailMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.collect.Multiset delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
