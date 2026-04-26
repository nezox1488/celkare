package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/IterableComparator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IterableComparator implements java.util.Comparator {

    // ========== ПОЛЯ ==========
    private final java.util.Comparator comparator;
    private final int shorterFirst;
    private static final com.ibm.icu.impl.IterableComparator NOCOMPARATOR;

    // ========== МЕТОДЫ ==========

    public IterableComparator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.IterableComparator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IterableComparator(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.IterableComparator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IterableComparator(java.util.Comparator arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.IterableComparator.comparator, com.ibm.icu.impl.IterableComparator.shorterFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Comparator.compare, java.lang.Comparable.compareTo и другие...
        // Доступ к полям: com.ibm.icu.impl.IterableComparator.shorterFirst, com.ibm.icu.impl.IterableComparator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compareIterables(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.IterableComparator.compare
        // Доступ к полям: com.ibm.icu.impl.IterableComparator.NOCOMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.IterableComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
