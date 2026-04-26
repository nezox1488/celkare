package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ByFunctionOrdering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ByFunctionOrdering extends com.google.common.collect.Ordering implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Function function;
    final com.google.common.collect.Ordering ordering;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    ByFunctionOrdering(com.google.common.base.Function arg0, com.google.common.collect.Ordering arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Ordering.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.ByFunctionOrdering.function, com.google.common.collect.ByFunctionOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Function.apply, com.google.common.collect.Ordering.compare
        // Доступ к полям: com.google.common.collect.ByFunctionOrdering.ordering, com.google.common.collect.ByFunctionOrdering.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.base.Function.equals, java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.ByFunctionOrdering.function, com.google.common.collect.ByFunctionOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.collect.ByFunctionOrdering.function, com.google.common.collect.ByFunctionOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: ".onResultOf(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.ByFunctionOrdering.ordering, com.google.common.collect.ByFunctionOrdering.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
