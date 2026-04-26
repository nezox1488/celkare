package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CompoundOrdering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CompoundOrdering extends com.google.common.collect.Ordering implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.ImmutableList comparators;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    CompoundOrdering(java.util.Comparator arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Ordering.<init>, com.google.common.collect.ImmutableList.of
        // Доступ к полям: com.google.common.collect.CompoundOrdering.comparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CompoundOrdering(java.lang.Iterable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Ordering.<init>, com.google.common.collect.ImmutableList.copyOf
        // Доступ к полям: com.google.common.collect.CompoundOrdering.comparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.get, java.util.Comparator.compare
        // Доступ к полям: com.google.common.collect.CompoundOrdering.comparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.ImmutableList.equals
        // Доступ к полям: com.google.common.collect.CompoundOrdering.comparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.hashCode
        // Доступ к полям: com.google.common.collect.CompoundOrdering.comparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Ordering.compound(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.CompoundOrdering.comparators
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
