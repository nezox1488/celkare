package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingNavigableSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingNavigableSet extends com.google.common.collect.ForwardingSortedSet implements java.util.NavigableSet {

    // ========== МЕТОДЫ ==========

    protected ForwardingNavigableSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.NavigableSet delegate();

    public java.lang.Object lower(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.lower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardLower(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.headSet, java.util.NavigableSet.descendingIterator, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floor(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.floor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardFloor(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.headSet, java.util.NavigableSet.descendingIterator, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceiling(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.ceiling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardCeiling(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.tailSet, java.util.NavigableSet.iterator, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higher(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.higher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardHigher(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.tailSet, java.util.NavigableSet.iterator, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollFirst() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.pollFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardPollFirst() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.iterator, com.google.common.collect.Iterators.pollNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollLast() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.pollLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardPollLast() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.descendingIterator, com.google.common.collect.Iterators.pollNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardFirst() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.iterator, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object standardLast() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.descendingIterator, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet descendingSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.descendingSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator descendingIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.descendingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet subSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.NavigableSet standardSubSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.tailSet, java.util.NavigableSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedSet standardSubSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet headSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedSet standardHeadSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet tailSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate, java.util.NavigableSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedSet standardTailSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.SortedSet delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
