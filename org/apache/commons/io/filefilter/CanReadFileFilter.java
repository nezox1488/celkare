package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/CanReadFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CanReadFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3179904805251622989;
    public static final org.apache.commons.io.filefilter.IOFileFilter CAN_READ;
    public static final org.apache.commons.io.filefilter.IOFileFilter CANNOT_READ;
    public static final org.apache.commons.io.filefilter.IOFileFilter READ_ONLY;

    // ========== МЕТОДЫ ==========

    protected CanReadFileFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.File.canRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
