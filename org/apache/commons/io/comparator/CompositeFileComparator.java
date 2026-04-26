package org.apache.commons.io.comparator;

// Декомпилировано с демаппингом из: org/apache/commons/io/comparator/CompositeFileComparator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompositeFileComparator extends org.apache.commons.io.comparator.AbstractFileComparator implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2224170307287243428;
    private static final java.util.Comparator[] NO_COMPARATORS;
    private final java.util.Comparator[] delegates;

    // ========== МЕТОДЫ ==========

    public CompositeFileComparator(java.util.Comparator[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.io.comparator.CompositeFileComparator.NO_COMPARATORS, org.apache.commons.io.comparator.CompositeFileComparator.delegates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompositeFileComparator(java.lang.Iterable arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>, java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.commons.io.comparator.CompositeFileComparator.NO_COMPARATORS, org.apache.commons.io.comparator.CompositeFileComparator.delegates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: org.apache.commons.io.comparator.CompositeFileComparator.delegates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.comparator.AbstractFileComparator.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.comparator.CompositeFileComparator.delegates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List sort(java.util.List arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.sort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File[] sort(java.io.File[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.sort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.comparator.CompositeFileComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
