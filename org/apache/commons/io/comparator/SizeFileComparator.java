package org.apache.commons.io.comparator;

// Декомпилировано с демаппингом из: org/apache/commons/io/comparator/SizeFileComparator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SizeFileComparator extends org.apache.commons.io.comparator.AbstractFileComparator implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1201561106411416190;
    public static final java.util.Comparator SIZE_COMPARATOR;
    public static final java.util.Comparator SIZE_REVERSE;
    public static final java.util.Comparator SIZE_SUMDIR_COMPARATOR;
    public static final java.util.Comparator SIZE_SUMDIR_REVERSE;
    private final boolean sumDirectoryContents;

    // ========== МЕТОДЫ ==========

    public SizeFileComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>
        // Доступ к полям: org.apache.commons.io.comparator.SizeFileComparator.sumDirectoryContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SizeFileComparator(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.comparator.AbstractFileComparator.<init>
        // Доступ к полям: org.apache.commons.io.comparator.SizeFileComparator.sumDirectoryContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compare(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.io.File.isDirectory, java.io.File.exists, org.apache.commons.io.FileUtils.sizeOfDirectory, java.io.File.length и другие...
        // Доступ к полям: org.apache.commons.io.comparator.SizeFileComparator.sumDirectoryContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "[sumDirectoryContents=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.comparator.AbstractFileComparator.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.comparator.SizeFileComparator.sumDirectoryContents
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
        // Вызовы методов: org.apache.commons.io.comparator.SizeFileComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
