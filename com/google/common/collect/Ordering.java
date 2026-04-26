package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Ordering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Ordering implements java.util.Comparator {

    // ========== ПОЛЯ ==========
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.Ordering natural() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.NaturalOrdering.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering from(java.util.Comparator arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ComparatorOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering from(com.google.common.collect.Ordering arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering explicit(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ExplicitOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering explicit(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Lists.asList, com.google.common.collect.Ordering.explicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering allEqual() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.AllEqualOrdering.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering usingToString() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.UsingToStringOrdering.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering arbitrary() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Ordering$ArbitraryOrderingHolder.ARBITRARY_ORDERING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected Ordering() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.Ordering reverse() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ReverseOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering nullsFirst() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.NullsFirstOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering nullsLast() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.NullsLastOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering onResultOf(com.google.common.base.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ByFunctionOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Ordering onKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.keyFunction, com.google.common.collect.Ordering.onResultOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering compound(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.CompoundOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Ordering compound(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.CompoundOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering lexicographical() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LexicographicalOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int compare(java.lang.Object arg0, java.lang.Object arg1);

    public java.lang.Object min(java.util.Iterator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Iterator.next, java.util.Iterator.hasNext, com.google.common.collect.Ordering.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object min(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Ordering.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object min(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Ordering.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object min(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.Ordering.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object max(java.util.Iterator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Iterator.next, java.util.Iterator.hasNext, com.google.common.collect.Ordering.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object max(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Ordering.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object max(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Ordering.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object max(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.Ordering.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List leastOf(java.lang.Iterable arg0, int arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 2
        // Вызовы методов: java.util.Collection.size, java.util.Collection.toArray, java.util.Arrays.sort, java.util.Arrays.copyOf, java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List leastOf(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "k"
        // Числовые константы: 1073741823
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.CollectPreconditions.checkNonnegative, java.util.Iterator.hasNext, com.google.common.collect.ImmutableList.of, com.google.common.collect.Lists.newArrayList и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List greatestOf(java.lang.Iterable arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.reverse, com.google.common.collect.Ordering.leastOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List greatestOf(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.reverse, com.google.common.collect.Ordering.leastOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List sortedCopy(java.lang.Iterable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Iterables.toArray, java.util.Arrays.sort, java.util.Arrays.asList, com.google.common.collect.Lists.newArrayList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableList immutableSortedCopy(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.sortedCopyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOrdered(java.lang.Iterable arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Ordering.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStrictlyOrdered(java.lang.Iterable arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Ordering.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int binarySearch(java.util.List arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Collections.binarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
