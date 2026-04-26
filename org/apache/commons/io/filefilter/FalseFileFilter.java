package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/FalseFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FalseFileFilter implements org.apache.commons.io.filefilter.IOFileFilter, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 6210271677940926200;
    public static final org.apache.commons.io.filefilter.IOFileFilter FALSE;
    public static final org.apache.commons.io.filefilter.IOFileFilter INSTANCE;

    // ========== МЕТОДЫ ==========

    protected FalseFileFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
