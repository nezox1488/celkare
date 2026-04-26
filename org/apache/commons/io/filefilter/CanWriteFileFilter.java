package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/CanWriteFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CanWriteFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 5132005214688990379;
    public static final org.apache.commons.io.filefilter.IOFileFilter CAN_WRITE;
    public static final org.apache.commons.io.filefilter.IOFileFilter CANNOT_WRITE;

    // ========== МЕТОДЫ ==========

    protected CanWriteFileFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.File.canWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
