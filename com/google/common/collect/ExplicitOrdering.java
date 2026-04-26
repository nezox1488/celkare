package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ExplicitOrdering.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ExplicitOrdering extends com.google.common.collect.Ordering implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.ImmutableMap rankMap;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    ExplicitOrdering(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.indexMap, com.google.common.collect.ExplicitOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ExplicitOrdering(com.google.common.collect.ImmutableMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.<init>
        // Доступ к полям: com.google.common.collect.ExplicitOrdering.rankMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ExplicitOrdering.rank
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int rank(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, com.google.common.collect.Ordering$IncomparableValueException.<init>, java.lang.Integer.intValue
        // Доступ к полям: com.google.common.collect.ExplicitOrdering.rankMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableMap.equals
        // Доступ к полям: com.google.common.collect.ExplicitOrdering.rankMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.hashCode
        // Доступ к полям: com.google.common.collect.ExplicitOrdering.rankMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "Ordering.explicit(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.collect.ImmutableMap.keySet, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.ExplicitOrdering.rankMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
