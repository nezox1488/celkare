package org.apache.commons.io.comparator;

// Декомпилировано с демаппингом из: org/apache/commons/io/comparator/PathFileComparator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PathFileComparator extends org.apache.commons.io.comparator.AbstractFileComparator implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 6527501707585768673;
    public static final java.util.Comparator PATH_COMPARATOR;
    public static final java.util.Comparator PATH_REVERSE;
    public static final java.util.Comparator PATH_INSENSITIVE_COMPARATOR;
    public static final java.util.Comparator PATH_INSENSITIVE_REVERSE;
    public static final java.util.Comparator PATH_SYSTEM_COMPARATOR;
    public static final java.util.Comparator PATH_SYSTEM_REVERSE;
    private final org.apache.commons.io.IOCase caseSensitivity;

    // ========== МЕТОДЫ ==========

    public PathFileComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE, org.apache.commons.io.comparator.PathFileComparator.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PathFileComparator(org.apache.commons.io.IOCase arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE, org.apache.commons.io.comparator.PathFileComparator.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.File.getPath, org.apache.commons.io.IOCase.checkCompareTo
        // Доступ к полям: org.apache.commons.io.comparator.PathFileComparator.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "[caseSensitivity=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.comparator.AbstractFileComparator.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.comparator.PathFileComparator.caseSensitivity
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
        // Вызовы методов: org.apache.commons.io.comparator.PathFileComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
