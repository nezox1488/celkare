package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Cut$AboveValue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Cut$AboveValue extends com.google.common.collect.Cut {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Cut$AboveValue(java.lang.Comparable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Cut.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isLessThan(java.lang.Comparable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Range.compareOrThrow
        // Доступ к полям: com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.BoundType typeAsLowerBound() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.BoundType.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.BoundType typeAsUpperBound() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.BoundType.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Cut withLowerBoundType(com.google.common.collect.BoundType arg0, com.google.common.collect.DiscreteDomain arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.BoundType.ordinal, com.google.common.collect.DiscreteDomain.next, com.google.common.collect.Cut.belowAll, com.google.common.collect.Cut$AboveValue.belowValue, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.collect.Cut$1.$SwitchMap$com$google$common$collect$BoundType, com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Cut withUpperBoundType(com.google.common.collect.BoundType arg0, com.google.common.collect.DiscreteDomain arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.BoundType.ordinal, com.google.common.collect.DiscreteDomain.next, com.google.common.collect.Cut.aboveAll, com.google.common.collect.Cut$AboveValue.belowValue, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.collect.Cut$1.$SwitchMap$com$google$common$collect$BoundType, com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void describeAsLowerBound(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void describeAsUpperBound(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Comparable leastValueAbove(com.google.common.collect.DiscreteDomain arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.DiscreteDomain.next
        // Доступ к полям: com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Comparable greatestValueBelow(com.google.common.collect.DiscreteDomain arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Cut canonical(com.google.common.collect.DiscreteDomain arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Cut$AboveValue.leastValueAbove, com.google.common.collect.Cut$AboveValue.belowValue, com.google.common.collect.Cut.aboveAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "/", "\"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.Cut$AboveValue.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Cut.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
