package org.apache.commons.io.comparator;

// Декомпилировано с демаппингом из: org/apache/commons/io/comparator/DirectoryFileComparator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DirectoryFileComparator extends org.apache.commons.io.comparator.AbstractFileComparator implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 296132640160964395;
    public static final java.util.Comparator DIRECTORY_COMPARATOR;
    public static final java.util.Comparator DIRECTORY_REVERSE;

    // ========== МЕТОДЫ ==========

    public DirectoryFileComparator() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.comparator.DirectoryFileComparator.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getType(java.io.File arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.File.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.toString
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
        // Вызовы методов: org.apache.commons.io.comparator.DirectoryFileComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
