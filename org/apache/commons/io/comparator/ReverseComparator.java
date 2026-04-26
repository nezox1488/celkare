package org.apache.commons.io.comparator;

// Декомпилировано с демаппингом из: org/apache/commons/io/comparator/ReverseComparator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ReverseComparator extends org.apache.commons.io.comparator.AbstractFileComparator implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4808255005272229056;
    private final java.util.Comparator delegate;

    // ========== МЕТОДЫ ==========

    public ReverseComparator(java.util.Comparator arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Delegate comparator is missing"
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.comparator.ReverseComparator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: org.apache.commons.io.comparator.ReverseComparator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.comparator.AbstractFileComparator.toString, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.comparator.ReverseComparator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.comparator.ReverseComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
