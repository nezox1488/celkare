package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Collections2$OrderedPermutationIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Collections2$OrderedPermutationIterator extends com.google.common.collect.AbstractIterator {

    // ========== ПОЛЯ ==========
    java.util.List nextPermutation;
    final java.util.Comparator comparator;

    // ========== МЕТОДЫ ==========

    Collections2$OrderedPermutationIterator(java.util.List arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.AbstractIterator.<init>, com.google.common.collect.Lists.newArrayList
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationIterator.nextPermutation, com.google.common.collect.Collections2$OrderedPermutationIterator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.List computeNext() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Collections2$OrderedPermutationIterator.endOfData, com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.Collections2$OrderedPermutationIterator.calculateNextPermutation
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationIterator.nextPermutation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void calculateNextPermutation() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.Collections2$OrderedPermutationIterator.findNextJ, com.google.common.collect.Collections2$OrderedPermutationIterator.findNextL, java.util.Collections.swap, java.util.List.size, java.util.List.subList
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationIterator.nextPermutation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int findNextJ() {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.List.size, java.util.List.get, java.util.Comparator.compare
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationIterator.nextPermutation, com.google.common.collect.Collections2$OrderedPermutationIterator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findNextL(int arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "this statement should be unrea..."
        // Вызовы методов: java.util.List.get, java.util.List.size, java.util.Comparator.compare, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.collect.Collections2$OrderedPermutationIterator.nextPermutation, com.google.common.collect.Collections2$OrderedPermutationIterator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object computeNext() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Collections2$OrderedPermutationIterator.computeNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
