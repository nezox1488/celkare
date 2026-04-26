package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Sets$PowerSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Sets$PowerSet extends java.util.AbstractSet {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.ImmutableMap inputSet;

    // ========== МЕТОДЫ ==========

    Sets$PowerSet(java.util.Set arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Too many elements to create po..."
        // Вызовы методов: java.util.AbstractSet.<init>, com.google.common.collect.Maps.indexMap, com.google.common.collect.ImmutableMap.size, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.Sets$PowerSet.inputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableMap.size
        // Доступ к полям: com.google.common.collect.Sets$PowerSet.inputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Sets$PowerSet.size, com.google.common.collect.Sets$PowerSet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableMap.keySet, com.google.common.collect.ImmutableSet.containsAll
        // Доступ к полям: com.google.common.collect.Sets$PowerSet.inputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableMap.equals, java.util.AbstractSet.equals
        // Доступ к полям: com.google.common.collect.Sets$PowerSet.inputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableMap.keySet, com.google.common.collect.ImmutableSet.hashCode, com.google.common.collect.ImmutableMap.size
        // Доступ к полям: com.google.common.collect.Sets$PowerSet.inputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "powerSet(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.Sets$PowerSet.inputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
