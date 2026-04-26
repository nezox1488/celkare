package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSortedSet$SerializedForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ImmutableSortedSet$SerializedForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.Comparator comparator;
    final java.lang.Object[] elements;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public ImmutableSortedSet$SerializedForm(java.util.Comparator arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet$SerializedForm.comparator, com.google.common.collect.ImmutableSortedSet$SerializedForm.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet$Builder.<init>, com.google.common.collect.ImmutableSortedSet$Builder.add, com.google.common.collect.ImmutableSortedSet$Builder.build
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet$SerializedForm.comparator, com.google.common.collect.ImmutableSortedSet$SerializedForm.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
