package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/NaturalOrdering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class NaturalOrdering extends com.google.common.collect.Ordering implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    static final com.google.common.collect.NaturalOrdering INSTANCE;
    private transient com.google.common.collect.Ordering nullsFirst;
    private transient com.google.common.collect.Ordering nullsLast;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public int compare(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.Comparable.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.Ordering nullsFirst() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Ordering.nullsFirst
        // Доступ к полям: com.google.common.collect.NaturalOrdering.nullsFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering nullsLast() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Ordering.nullsLast
        // Доступ к полям: com.google.common.collect.NaturalOrdering.nullsLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Ordering reverse() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ReverseNaturalOrdering.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.NaturalOrdering.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Ordering.natural()"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private NaturalOrdering() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Ordering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.NaturalOrdering.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
