package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Cut.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Cut implements java.lang.Comparable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.lang.Comparable endpoint;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Cut(java.lang.Comparable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.Cut.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean isLessThan(java.lang.Comparable arg0);

    abstract com.google.common.collect.BoundType typeAsLowerBound();

    abstract com.google.common.collect.BoundType typeAsUpperBound();

    abstract com.google.common.collect.Cut withLowerBoundType(com.google.common.collect.BoundType arg0, com.google.common.collect.DiscreteDomain arg1);

    abstract com.google.common.collect.Cut withUpperBoundType(com.google.common.collect.BoundType arg0, com.google.common.collect.DiscreteDomain arg1);

    abstract void describeAsLowerBound(java.lang.StringBuilder arg0);

    abstract void describeAsUpperBound(java.lang.StringBuilder arg0);

    abstract java.lang.Comparable leastValueAbove(com.google.common.collect.DiscreteDomain arg0);

    abstract java.lang.Comparable greatestValueBelow(com.google.common.collect.DiscreteDomain arg0);

    com.google.common.collect.Cut canonical(com.google.common.collect.DiscreteDomain arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.google.common.collect.Cut arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.Cut.belowAll, com.google.common.collect.Cut.aboveAll, com.google.common.collect.Range.compareOrThrow, com.google.common.primitives.Booleans.compare
        // Доступ к полям: com.google.common.collect.Cut.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.Comparable endpoint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Cut.endpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.Cut.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.google.common.collect.Cut belowAll() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.Cut$BelowAll.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Cut aboveAll() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.Cut$AboveAll.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Cut belowValue(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Cut$BelowValue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Cut aboveValue(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Cut$AboveValue.<init>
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
