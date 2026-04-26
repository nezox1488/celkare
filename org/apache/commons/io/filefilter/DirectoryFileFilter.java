package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/DirectoryFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DirectoryFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -5148237843784525732;
    public static final org.apache.commons.io.filefilter.IOFileFilter DIRECTORY;
    public static final org.apache.commons.io.filefilter.IOFileFilter INSTANCE;

    // ========== МЕТОДЫ ==========

    protected DirectoryFileFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.File.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
