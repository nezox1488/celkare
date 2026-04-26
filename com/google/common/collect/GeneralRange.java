package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/GeneralRange.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class GeneralRange implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.util.Comparator comparator;
    private final boolean hasLowerBound;
    private final java.lang.Object lowerEndpoint;
    private final com.google.common.collect.BoundType lowerBoundType;
    private final boolean hasUpperBound;
    private final java.lang.Object upperEndpoint;
    private final com.google.common.collect.BoundType upperBoundType;
    private transient com.google.common.collect.GeneralRange reverse;

    // ========== МЕТОДЫ ==========

    static com.google.common.collect.GeneralRange from(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.collect.Range.hasLowerBound, com.google.common.collect.Range.lowerEndpoint, com.google.common.collect.Range.lowerBoundType, com.google.common.collect.Range.hasUpperBound, com.google.common.collect.Range.upperEndpoint и другие...
        // Доступ к полям: com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.GeneralRange all(java.util.Comparator arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.GeneralRange.<init>
        // Доступ к полям: com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.GeneralRange downTo(java.util.Comparator arg0, java.lang.Object arg1, com.google.common.collect.BoundType arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.GeneralRange.<init>
        // Доступ к полям: com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.GeneralRange upTo(java.util.Comparator arg0, java.lang.Object arg1, com.google.common.collect.BoundType arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.GeneralRange.<init>
        // Доступ к полям: com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.GeneralRange range(java.util.Comparator arg0, java.lang.Object arg1, com.google.common.collect.BoundType arg2, java.lang.Object arg3, com.google.common.collect.BoundType arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.GeneralRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private GeneralRange(java.util.Comparator arg0, boolean arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3, boolean arg4, java.lang.Object arg5, com.google.common.collect.BoundType arg6) {
        // Байткод инструкций: 87
        // Строковые константы: "lowerEndpoint (%s) > upperEndp..."
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, java.util.Comparator.compare, com.google.common.base.Preconditions.checkArgument и другие...
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator, com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.GeneralRange.hasUpperBound, com.google.common.collect.GeneralRange.lowerEndpoint, com.google.common.collect.GeneralRange.lowerBoundType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean hasLowerBound() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.GeneralRange.hasLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean hasUpperBound() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.GeneralRange.hasUpperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isEmpty() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.GeneralRange.hasUpperBound, com.google.common.collect.GeneralRange.getUpperEndpoint, com.google.common.collect.GeneralRange.tooLow, com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.GeneralRange.getLowerEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean tooLow(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.GeneralRange.getLowerEndpoint, java.util.Comparator.compare, com.google.common.collect.GeneralRange.getLowerBoundType
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator, com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean tooHigh(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.collect.GeneralRange.hasUpperBound, com.google.common.collect.GeneralRange.getUpperEndpoint, java.util.Comparator.compare, com.google.common.collect.GeneralRange.getUpperBoundType
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator, com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.GeneralRange.tooLow, com.google.common.collect.GeneralRange.tooHigh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.GeneralRange intersect(com.google.common.collect.GeneralRange arg0) {
        // Байткод инструкций: 149
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Comparator.equals, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.GeneralRange.getLowerEndpoint, com.google.common.collect.GeneralRange.getLowerBoundType и другие...
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator, com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.BoundType.OPEN, com.google.common.collect.GeneralRange.hasUpperBound, com.google.common.collect.BoundType.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.Comparator.equals, com.google.common.collect.GeneralRange.getLowerBoundType, com.google.common.collect.BoundType.equals, com.google.common.collect.GeneralRange.getUpperBoundType, com.google.common.collect.GeneralRange.getLowerEndpoint и другие...
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator, com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.GeneralRange.hasUpperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.GeneralRange.getLowerEndpoint, com.google.common.collect.GeneralRange.getLowerBoundType, com.google.common.collect.GeneralRange.getUpperEndpoint, com.google.common.collect.GeneralRange.getUpperBoundType, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.GeneralRange reverse() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.reverse, com.google.common.collect.GeneralRange.getUpperEndpoint, com.google.common.collect.GeneralRange.getUpperBoundType, com.google.common.collect.GeneralRange.getLowerEndpoint
        // Доступ к полям: com.google.common.collect.GeneralRange.reverse, com.google.common.collect.GeneralRange.comparator, com.google.common.collect.GeneralRange.hasUpperBound, com.google.common.collect.GeneralRange.hasLowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: ":", "-?", "?"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.common.collect.GeneralRange.comparator, com.google.common.collect.GeneralRange.lowerBoundType, com.google.common.collect.BoundType.CLOSED, com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.GeneralRange.lowerEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getLowerEndpoint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.GeneralRange.lowerEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.BoundType getLowerBoundType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.GeneralRange.lowerBoundType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getUpperEndpoint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.GeneralRange.upperEndpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.BoundType getUpperBoundType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.GeneralRange.upperBoundType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
