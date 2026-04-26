package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingSortedSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingSortedSet extends com.google.common.collect.ForwardingSet implements java.util.SortedSet {

    // ========== МЕТОДЫ ==========

    protected ForwardingSortedSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.SortedSet delegate();

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate, java.util.SortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate, java.util.SortedSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate, java.util.SortedSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate, java.util.SortedSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate, java.util.SortedSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate, java.util.SortedSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int unsafeCompare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.comparator, java.lang.Comparable.compareTo, java.util.Comparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardContains(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.SortedSet.tailSet, java.util.SortedSet.first, com.google.common.collect.ForwardingSortedSet.unsafeCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardRemove(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.SortedSet.tailSet, java.util.SortedSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ForwardingSortedSet.unsafeCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.SortedSet standardSubSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.tailSet, java.util.SortedSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
