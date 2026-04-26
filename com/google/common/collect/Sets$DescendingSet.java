package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Sets$DescendingSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Sets$DescendingSet extends com.google.common.collect.ForwardingNavigableSet {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableSet forward;

    // ========== МЕТОДЫ ==========

    Sets$DescendingSet(java.util.NavigableSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.<init>
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.NavigableSet delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lower(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.higher
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floor(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.ceiling
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceiling(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.floor
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higher(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.lower
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollFirst() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.pollLast
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollLast() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.pollFirst
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet descendingSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator descendingIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.iterator
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet subSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableSet.subSet, java.util.NavigableSet.descendingSet
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet headSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableSet.tailSet, java.util.NavigableSet.descendingSet
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet tailSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableSet.headSet, java.util.NavigableSet.descendingSet
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.NavigableSet.comparator, com.google.common.collect.Ordering.natural, com.google.common.collect.Ordering.reverse, com.google.common.collect.Sets$DescendingSet.reverse
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.Ordering reverse(java.util.Comparator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.reverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.last
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.standardHeadSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.first
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.standardSubSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.standardTailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.descendingIterator
        // Доступ к полям: com.google.common.collect.Sets$DescendingSet.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.standardToArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.standardToArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.standardToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedSet delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$DescendingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
