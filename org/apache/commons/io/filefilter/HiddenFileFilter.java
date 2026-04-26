package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/HiddenFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HiddenFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 8930842316112759062;
    public static final org.apache.commons.io.filefilter.IOFileFilter HIDDEN;
    public static final org.apache.commons.io.filefilter.IOFileFilter VISIBLE;

    // ========== МЕТОДЫ ==========

    protected HiddenFileFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.File.isHidden
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
