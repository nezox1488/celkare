package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ContiguousSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ContiguousSet extends com.google.common.collect.ImmutableSortedSet {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.DiscreteDomain domain;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.ContiguousSet create(com.google.common.collect.Range arg0, com.google.common.collect.DiscreteDomain arg1) {
        // Байткод инструкций: 73
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Range.hasLowerBound, com.google.common.collect.DiscreteDomain.minValue, com.google.common.collect.Range.atLeast, com.google.common.collect.Range.intersection и другие...
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ContiguousSet(com.google.common.collect.DiscreteDomain arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.<init>
        // Доступ к полям: com.google.common.collect.ContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ContiguousSet headSet(java.lang.Comparable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ContiguousSet.headSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ContiguousSet headSet(java.lang.Comparable arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ContiguousSet.headSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ContiguousSet subSet(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ContiguousSet.comparator, java.util.Comparator.compare, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.ContiguousSet.subSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ContiguousSet subSet(java.lang.Comparable arg0, boolean arg1, java.lang.Comparable arg2, boolean arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ContiguousSet.comparator, java.util.Comparator.compare, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.ContiguousSet.subSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ContiguousSet tailSet(java.lang.Comparable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ContiguousSet.tailSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ContiguousSet tailSet(java.lang.Comparable arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ContiguousSet.tailSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.collect.ContiguousSet headSetImpl(java.lang.Comparable arg0, boolean arg1);

    abstract com.google.common.collect.ContiguousSet subSetImpl(java.lang.Comparable arg0, boolean arg1, java.lang.Comparable arg2, boolean arg3);

    abstract com.google.common.collect.ContiguousSet tailSetImpl(java.lang.Comparable arg0, boolean arg1);

    public abstract com.google.common.collect.ContiguousSet intersection(com.google.common.collect.ContiguousSet arg0);

    public abstract com.google.common.collect.Range range();

    public abstract com.google.common.collect.Range range(com.google.common.collect.BoundType arg0, com.google.common.collect.BoundType arg1);

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ContiguousSet.range, com.google.common.collect.Range.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet tailSetImpl(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ContiguousSet.tailSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet subSetImpl(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ContiguousSet.subSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet headSetImpl(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ContiguousSet.headSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet tailSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ContiguousSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ContiguousSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet subSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ContiguousSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ContiguousSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet headSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ContiguousSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ContiguousSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ContiguousSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ContiguousSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ContiguousSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet tailSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ContiguousSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet headSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ContiguousSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet subSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ContiguousSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
