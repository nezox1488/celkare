package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableEnumSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ImmutableEnumSet extends com.google.common.collect.ImmutableSet {

    // ========== ПОЛЯ ==========
    private final transient java.util.EnumSet delegate;
    private transient int hashCode;

    // ========== МЕТОДЫ ==========

    static com.google.common.collect.ImmutableSet asImmutable(java.util.EnumSet arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.EnumSet.size, com.google.common.collect.ImmutableSet.of, com.google.common.collect.Iterables.getOnlyElement, com.google.common.collect.ImmutableEnumSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ImmutableEnumSet(java.util.EnumSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSet.<init>
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumSet.iterator, com.google.common.collect.Iterators.unmodifiableIterator
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.spliterator
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumSet.forEach
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.size
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumSet.contains
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.EnumSet.containsAll
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.isEmpty
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.EnumSet.equals
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isHashCodeFast() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.EnumSet.hashCode
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.hashCode, com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.EnumSet.toString
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableEnumSet$EnumSerializedForm.<init>
        // Доступ к полям: com.google.common.collect.ImmutableEnumSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableEnumSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableEnumSet(java.util.EnumSet arg0, com.google.common.collect.ImmutableEnumSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableEnumSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
