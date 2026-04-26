package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/AgeFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class AgeFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2132740084016138541;
    private final long cutoff;
    private final boolean acceptOlder;

    // ========== МЕТОДЫ ==========

    public AgeFileFilter(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AgeFileFilter(long arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.AgeFileFilter.acceptOlder, org.apache.commons.io.filefilter.AgeFileFilter.cutoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AgeFileFilter(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AgeFileFilter(java.util.Date arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.getTime, org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AgeFileFilter(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AgeFileFilter(java.io.File arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.File.lastModified, org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.commons.io.FileUtils.isFileNewer
        // Доступ к полям: org.apache.commons.io.filefilter.AgeFileFilter.cutoff, org.apache.commons.io.filefilter.AgeFileFilter.acceptOlder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "<=", ">", "(" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.filefilter.AbstractFileFilter.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.filefilter.AgeFileFilter.acceptOlder, org.apache.commons.io.filefilter.AgeFileFilter.cutoff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
