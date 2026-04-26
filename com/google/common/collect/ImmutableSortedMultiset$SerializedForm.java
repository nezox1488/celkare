package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSortedMultiset$SerializedForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ImmutableSortedMultiset$SerializedForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.Comparator comparator;
    final java.lang.Object[] elements;
    final int[] counts;

    // ========== МЕТОДЫ ==========

    ImmutableSortedMultiset$SerializedForm(com.google.common.collect.SortedMultiset arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.SortedMultiset.comparator, com.google.common.collect.SortedMultiset.entrySet, java.util.Set.size, java.util.Set.iterator
        // Доступ к полям: com.google.common.collect.ImmutableSortedMultiset$SerializedForm.comparator, com.google.common.collect.ImmutableSortedMultiset$SerializedForm.elements, com.google.common.collect.ImmutableSortedMultiset$SerializedForm.counts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.ImmutableSortedMultiset$Builder.<init>, com.google.common.collect.ImmutableSortedMultiset$Builder.addCopies, com.google.common.collect.ImmutableSortedMultiset$Builder.build
        // Доступ к полям: com.google.common.collect.ImmutableSortedMultiset$SerializedForm.elements, com.google.common.collect.ImmutableSortedMultiset$SerializedForm.comparator, com.google.common.collect.ImmutableSortedMultiset$SerializedForm.counts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
