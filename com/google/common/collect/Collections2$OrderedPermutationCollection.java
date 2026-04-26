package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Collections2$OrderedPermutationCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Collections2$OrderedPermutationCollection extends java.util.AbstractCollection {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.ImmutableList inputList;
    final java.util.Comparator comparator;
    final int size;

    // ========== МЕТОДЫ ==========

    Collections2$OrderedPermutationCollection(java.lang.Iterable arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.AbstractCollection.<init>, com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.immutableSortedCopy, com.google.common.collect.Collections2$OrderedPermutationCollection.calculateSize
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationCollection.inputList, com.google.common.collect.Collections2$OrderedPermutationCollection.comparator, com.google.common.collect.Collections2$OrderedPermutationCollection.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int calculateSize(java.util.List arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 57
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.util.List.size, java.util.List.get, java.util.Comparator.compare, com.google.common.math.LongMath.binomial, com.google.common.collect.Collections2.access$000 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationCollection.size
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
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Collections2$OrderedPermutationIterator.<init>
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationCollection.inputList, com.google.common.collect.Collections2$OrderedPermutationCollection.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Collections2.access$100
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationCollection.inputList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "orderedPermutationCollection(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationCollection.inputList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
