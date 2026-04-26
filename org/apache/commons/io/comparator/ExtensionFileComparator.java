package org.apache.commons.io.comparator;

// Декомпилировано с демаппингом из: org/apache/commons/io/comparator/ExtensionFileComparator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ExtensionFileComparator extends org.apache.commons.io.comparator.AbstractFileComparator implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1928235200184222815;
    public static final java.util.Comparator EXTENSION_COMPARATOR;
    public static final java.util.Comparator EXTENSION_REVERSE;
    public static final java.util.Comparator EXTENSION_INSENSITIVE_COMPARATOR;
    public static final java.util.Comparator EXTENSION_INSENSITIVE_REVERSE;
    public static final java.util.Comparator EXTENSION_SYSTEM_COMPARATOR;
    public static final java.util.Comparator EXTENSION_SYSTEM_REVERSE;
    private final org.apache.commons.io.IOCase caseSensitivity;

    // ========== МЕТОДЫ ==========

    public ExtensionFileComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE, org.apache.commons.io.comparator.ExtensionFileComparator.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ExtensionFileComparator(org.apache.commons.io.IOCase arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE, org.apache.commons.io.comparator.ExtensionFileComparator.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.File.getName, org.apache.commons.io.FilenameUtils.getExtension, org.apache.commons.io.IOCase.checkCompareTo
        // Доступ к полям: org.apache.commons.io.comparator.ExtensionFileComparator.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "[caseSensitivity=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.comparator.AbstractFileComparator.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.comparator.ExtensionFileComparator.caseSensitivity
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
        // Вызовы методов: org.apache.commons.io.comparator.ExtensionFileComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
