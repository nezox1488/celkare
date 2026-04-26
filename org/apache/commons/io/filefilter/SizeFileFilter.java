package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/SizeFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SizeFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7388077430788600069;
    private final long size;
    private final boolean acceptLarger;

    // ========== МЕТОДЫ ==========

    public SizeFileFilter(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.SizeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SizeFileFilter(long arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "The size must be non-negative"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.SizeFileFilter.size, org.apache.commons.io.filefilter.SizeFileFilter.acceptLarger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.File.length
        // Доступ к полям: org.apache.commons.io.filefilter.SizeFileFilter.size, org.apache.commons.io.filefilter.SizeFileFilter.acceptLarger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: ">=", "<", "(" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.filefilter.AbstractFileFilter.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.filefilter.SizeFileFilter.acceptLarger, org.apache.commons.io.filefilter.SizeFileFilter.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
