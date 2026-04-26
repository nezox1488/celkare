package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMultiset$SerializedForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ImmutableMultiset$SerializedForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.lang.Object[] elements;
    final int[] counts;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    ImmutableMultiset$SerializedForm(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Multiset.entrySet, java.util.Set.size, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.google.common.collect.ImmutableMultiset$SerializedForm.elements, com.google.common.collect.ImmutableMultiset$SerializedForm.counts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.LinkedHashMultiset.create, com.google.common.collect.LinkedHashMultiset.add, com.google.common.collect.ImmutableMultiset.copyOf
        // Доступ к полям: com.google.common.collect.ImmutableMultiset$SerializedForm.elements, com.google.common.collect.ImmutableMultiset$SerializedForm.counts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
