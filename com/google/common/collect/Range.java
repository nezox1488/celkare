package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Range.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Range implements com.google.common.base.Predicate, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.Function LOWER_BOUND_FN;
    private static final com.google.common.base.Function UPPER_BOUND_FN;
    static final com.google.common.collect.Ordering RANGE_LEX_ORDERING;
    private static final com.google.common.collect.Range ALL;
    final com.google.common.collect.Cut lowerBound;
    final com.google.common.collect.Cut upperBound;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    static com.google.common.base.Function lowerBoundFn() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Range.LOWER_BOUND_FN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function upperBoundFn() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Range.UPPER_BOUND_FN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Range create(com.google.common.collect.Cut arg0, com.google.common.collect.Cut arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Range.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range open(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Cut.aboveValue, com.google.common.collect.Cut.belowValue, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range closed(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Cut.belowValue, com.google.common.collect.Cut.aboveValue, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range closedOpen(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Cut.belowValue, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range openClosed(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Cut.aboveValue, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range range(java.lang.Comparable arg0, com.google.common.collect.BoundType arg1, java.lang.Comparable arg2, com.google.common.collect.BoundType arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Cut.aboveValue, com.google.common.collect.Cut.belowValue, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range lessThan(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Cut.belowAll, com.google.common.collect.Cut.belowValue, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range atMost(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Cut.belowAll, com.google.common.collect.Cut.aboveValue, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range upTo(java.lang.Comparable arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.BoundType.ordinal, com.google.common.collect.Range.lessThan, com.google.common.collect.Range.atMost, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.collect.Range$3.$SwitchMap$com$google$common$collect$BoundType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range greaterThan(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Cut.aboveValue, com.google.common.collect.Cut.aboveAll, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range atLeast(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Cut.belowValue, com.google.common.collect.Cut.aboveAll, com.google.common.collect.Range.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range downTo(java.lang.Comparable arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.BoundType.ordinal, com.google.common.collect.Range.greaterThan, com.google.common.collect.Range.atLeast, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.collect.Range$3.$SwitchMap$com$google$common$collect$BoundType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range all() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Range.ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range singleton(java.lang.Comparable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Range.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Range encloseAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ContiguousSet.range, java.lang.Iterable.iterator, java.util.Iterator.next, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Range(com.google.common.collect.Cut arg0, com.google.common.collect.Cut arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Invalid range: "
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Cut.compareTo, com.google.common.collect.Cut.aboveAll, com.google.common.collect.Cut.belowAll
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasLowerBound() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Cut.belowAll
        // Доступ к полям: com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Comparable lowerEndpoint() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Cut.endpoint
        // Доступ к полям: com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BoundType lowerBoundType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Cut.typeAsLowerBound
        // Доступ к полям: com.google.common.collect.Range.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasUpperBound() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Cut.aboveAll
        // Доступ к полям: com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Comparable upperEndpoint() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Cut.endpoint
        // Доступ к полям: com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BoundType upperBoundType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Cut.typeAsUpperBound
        // Доступ к полям: com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Cut.equals
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Comparable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Cut.isLessThan
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean apply(java.lang.Comparable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Range.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: com.google.common.collect.Iterables.isEmpty, com.google.common.collect.Range.cast, java.util.SortedSet.comparator, com.google.common.collect.Ordering.natural, java.lang.Object.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean encloses(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Cut.compareTo
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isConnected(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Cut.compareTo
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.Range intersection(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.collect.Cut.compareTo, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range span(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.collect.Cut.compareTo, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range canonical(com.google.common.collect.DiscreteDomain arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Cut.canonical, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.Cut.equals
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Range.toString
        // Доступ к полям: com.google.common.collect.Range.lowerBound, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toString(com.google.common.collect.Cut arg0, com.google.common.collect.Cut arg1) {
        // Байткод инструкций: 18
        // Строковые константы: ".."
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.collect.Cut.describeAsLowerBound, java.lang.StringBuilder.append, com.google.common.collect.Cut.describeAsUpperBound, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.SortedSet cast(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Range.equals, com.google.common.collect.Range.all
        // Доступ к полям: com.google.common.collect.Range.ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int compareOrThrow(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Comparable.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Range.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
