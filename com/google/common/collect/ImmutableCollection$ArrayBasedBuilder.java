package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableCollection$ArrayBasedBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ImmutableCollection$ArrayBasedBuilder extends com.google.common.collect.ImmutableCollection$Builder {

    // ========== ПОЛЯ ==========
    java.lang.Object[] contents;
    int size;

    // ========== МЕТОДЫ ==========

    ImmutableCollection$ArrayBasedBuilder(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "initialCapacity"
        // Вызовы методов: com.google.common.collect.ImmutableCollection$Builder.<init>, com.google.common.collect.CollectPreconditions.checkNonnegative
        // Доступ к полям: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.contents, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.expandedCapacity, java.util.Arrays.copyOf
        // Доступ к полям: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.contents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.ImmutableCollection$ArrayBasedBuilder add(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.ensureCapacity
        // Доступ к полям: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.size, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.contents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection$Builder add(java.lang.Object[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.ObjectArrays.checkElementsNotNull, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.size, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.contents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection$Builder addAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Collection.size, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.ensureCapacity, com.google.common.collect.ImmutableCollection$Builder.addAll
        // Доступ к полям: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableCollection$ArrayBasedBuilder combine(com.google.common.collect.ImmutableCollection$ArrayBasedBuilder arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.size, com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.contents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection$Builder add(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableCollection$ArrayBasedBuilder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
