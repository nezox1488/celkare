package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Sets$UnmodifiableNavigableSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Sets$UnmodifiableNavigableSet extends com.google.common.collect.ForwardingSortedSet implements java.util.NavigableSet, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableSet delegate;
    private transient com.google.common.collect.Sets$UnmodifiableNavigableSet descendingSet;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Sets$UnmodifiableNavigableSet(java.util.NavigableSet arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingSortedSet.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.SortedSet delegate() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSortedSet
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lower(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.lower
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floor(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.floor
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceiling(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.ceiling
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higher(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.higher
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollFirst() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object pollLast() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet descendingSet() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.NavigableSet.descendingSet, com.google.common.collect.Sets$UnmodifiableNavigableSet.<init>
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.descendingSet, com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator descendingIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableSet.descendingIterator, com.google.common.collect.Iterators.unmodifiableIterator
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet subSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableSet.subSet, com.google.common.collect.Sets.unmodifiableNavigableSet
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet headSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableSet.headSet, com.google.common.collect.Sets.unmodifiableNavigableSet
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet tailSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableSet.tailSet, com.google.common.collect.Sets.unmodifiableNavigableSet
        // Доступ к полям: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$UnmodifiableNavigableSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
