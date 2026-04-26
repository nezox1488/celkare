package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularImmutableSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class RegularImmutableSet extends com.google.common.collect.ImmutableSet$Indexed {

    // ========== ПОЛЯ ==========
    static final com.google.common.collect.RegularImmutableSet EMPTY;
    private final transient java.lang.Object[] elements;
    final transient java.lang.Object[] table;
    private final transient int mask;
    private final transient int hashCode;

    // ========== МЕТОДЫ ==========

    RegularImmutableSet(java.lang.Object[] arg0, int arg1, java.lang.Object[] arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableSet$Indexed.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.elements, com.google.common.collect.RegularImmutableSet.table, com.google.common.collect.RegularImmutableSet.mask, com.google.common.collect.RegularImmutableSet.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.table, com.google.common.collect.RegularImmutableSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.Object get(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Spliterators.spliterator
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int copyIntoArray(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.ImmutableList createAsList() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.collect.RegularImmutableAsList.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.table, com.google.common.collect.RegularImmutableSet.elements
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

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableSet.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isHashCodeFast() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
