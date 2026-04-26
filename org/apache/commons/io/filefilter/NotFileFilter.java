package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/NotFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NotFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 6131563330944994230;
    private final org.apache.commons.io.filefilter.IOFileFilter filter;

    // ========== МЕТОДЫ ==========

    public NotFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "The filter must not be null"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.NotFileFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.filefilter.IOFileFilter.accept
        // Доступ к полям: org.apache.commons.io.filefilter.NotFileFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.filefilter.IOFileFilter.accept
        // Доступ к полям: org.apache.commons.io.filefilter.NotFileFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.filefilter.AbstractFileFilter.toString, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.filefilter.NotFileFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
