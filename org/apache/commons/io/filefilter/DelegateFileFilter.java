package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/DelegateFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DelegateFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8723373124984771318;
    private final java.io.FilenameFilter filenameFilter;
    private final java.io.FileFilter fileFilter;

    // ========== МЕТОДЫ ==========

    public DelegateFileFilter(java.io.FilenameFilter arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "The FilenameFilter must not be..."
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.DelegateFileFilter.filenameFilter, org.apache.commons.io.filefilter.DelegateFileFilter.fileFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DelegateFileFilter(java.io.FileFilter arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "The FileFilter must not be nul..."
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.DelegateFileFilter.fileFilter, org.apache.commons.io.filefilter.DelegateFileFilter.filenameFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.FileFilter.accept, org.apache.commons.io.filefilter.AbstractFileFilter.accept
        // Доступ к полям: org.apache.commons.io.filefilter.DelegateFileFilter.fileFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.FilenameFilter.accept, org.apache.commons.io.filefilter.AbstractFileFilter.accept
        // Доступ к полям: org.apache.commons.io.filefilter.DelegateFileFilter.filenameFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "(", ")"
        // Вызовы методов: java.lang.Object.toString, java.lang.StringBuilder.<init>, org.apache.commons.io.filefilter.AbstractFileFilter.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.filefilter.DelegateFileFilter.fileFilter, org.apache.commons.io.filefilter.DelegateFileFilter.filenameFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
