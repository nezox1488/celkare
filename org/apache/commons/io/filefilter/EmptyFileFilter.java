package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/EmptyFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EmptyFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3631422087512832211;
    public static final org.apache.commons.io.filefilter.IOFileFilter EMPTY;
    public static final org.apache.commons.io.filefilter.IOFileFilter NOT_EMPTY;

    // ========== МЕТОДЫ ==========

    protected EmptyFileFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.io.File.isDirectory, java.io.File.listFiles, java.io.File.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
