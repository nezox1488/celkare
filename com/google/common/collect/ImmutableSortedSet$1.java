package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSortedSet$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ImmutableSortedSet$1 extends java.util.Spliterators$AbstractSpliterator {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.UnmodifiableIterator iterator;
    final com.google.common.collect.ImmutableSortedSet this$0;

    // ========== МЕТОДЫ ==========

    ImmutableSortedSet$1(com.google.common.collect.ImmutableSortedSet arg0, long arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Spliterators$AbstractSpliterator.<init>, com.google.common.collect.ImmutableSortedSet.iterator
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet$1.this$0, com.google.common.collect.ImmutableSortedSet$1.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.hasNext, com.google.common.collect.UnmodifiableIterator.next, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet$1.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet$1.this$0, com.google.common.collect.ImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
