package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/SingletonImmutableSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SingletonImmutableSet extends com.google.common.collect.ImmutableSet {

    // ========== ПОЛЯ ==========
    final transient java.lang.Object element;
    private transient int cachedHashCode;

    // ========== МЕТОДЫ ==========

    SingletonImmutableSet(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSet.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SingletonImmutableSet(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableSet.<init>
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.element, com.google.common.collect.SingletonImmutableSet.cachedHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Iterators.singletonIterator
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableList createAsList() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.of
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int copyIntoArray(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int hashCode() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.cachedHashCode, com.google.common.collect.SingletonImmutableSet.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isHashCodeFast() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.cachedHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.SingletonImmutableSet.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.SingletonImmutableSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
