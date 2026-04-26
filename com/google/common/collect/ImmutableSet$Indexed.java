package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSet$Indexed.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ImmutableSet$Indexed extends com.google.common.collect.ImmutableSet {

    // ========== МЕТОДЫ ==========

    ImmutableSet$Indexed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object get(int arg0);

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSet$Indexed.asList, com.google.common.collect.ImmutableList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSet$Indexed.size, com.google.common.collect.CollectSpliterators.indexed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSet$Indexed.size, com.google.common.collect.ImmutableSet$Indexed.get, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.ImmutableList createAsList() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSet$Indexed$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSet$Indexed.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
