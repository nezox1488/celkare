package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/NullsFirstOrdering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class NullsFirstOrdering extends com.google.common.collect.Ordering implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Ordering ordering;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    NullsFirstOrdering(com.google.common.collect.Ordering arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.<init>
        // Доступ к полям: com.google.common.collect.NullsFirstOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Ordering.compare
        // Доступ к полям: com.google.common.collect.NullsFirstOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.Ordering reverse() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Ordering.reverse, com.google.common.collect.Ordering.nullsLast
        // Доступ к полям: com.google.common.collect.NullsFirstOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering nullsFirst() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering nullsLast() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.nullsLast
        // Доступ к полям: com.google.common.collect.NullsFirstOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.NullsFirstOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 6
        // Числовые константы: 957692532
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.collect.NullsFirstOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: ".nullsFirst()"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.NullsFirstOrdering.ordering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
