package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LexicographicalOrdering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LexicographicalOrdering extends com.google.common.collect.Ordering implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.Comparator elementOrder;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    LexicographicalOrdering(java.util.Comparator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.<init>
        // Доступ к полям: com.google.common.collect.LexicographicalOrdering.elementOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Comparator.compare
        // Доступ к полям: com.google.common.collect.LexicographicalOrdering.elementOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Comparator.equals
        // Доступ к полям: com.google.common.collect.LexicographicalOrdering.elementOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 6
        // Числовые константы: 2075626741
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.collect.LexicographicalOrdering.elementOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: ".lexicographical()"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.LexicographicalOrdering.elementOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.LexicographicalOrdering.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
