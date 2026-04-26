package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/WildcardFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WildcardFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7426486598995782105;
    private final java.lang.String[] wildcards;
    private final org.apache.commons.io.IOCase caseSensitivity;

    // ========== МЕТОДЫ ==========

    public WildcardFileFilter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.WildcardFileFilter.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WildcardFileFilter(java.lang.String arg0, org.apache.commons.io.IOCase arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "The wildcard must not be null"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFileFilter.wildcards, org.apache.commons.io.IOCase.SENSITIVE, org.apache.commons.io.filefilter.WildcardFileFilter.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WildcardFileFilter(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.WildcardFileFilter.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WildcardFileFilter(java.lang.String[] arg0, org.apache.commons.io.IOCase arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "The wildcard array must not be..."
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFileFilter.wildcards, org.apache.commons.io.IOCase.SENSITIVE, org.apache.commons.io.filefilter.WildcardFileFilter.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WildcardFileFilter(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.WildcardFileFilter.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WildcardFileFilter(java.util.List arg0, org.apache.commons.io.IOCase arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "The wildcard list must not be ..."
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.util.List.size, java.util.List.toArray
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFileFilter.wildcards, org.apache.commons.io.IOCase.SENSITIVE, org.apache.commons.io.filefilter.WildcardFileFilter.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.commons.io.FilenameUtils.wildcardMatch
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFileFilter.wildcards, org.apache.commons.io.filefilter.WildcardFileFilter.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.io.File.getName, org.apache.commons.io.FilenameUtils.wildcardMatch
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFileFilter.wildcards, org.apache.commons.io.filefilter.WildcardFileFilter.caseSensitivity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "(", ",", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.io.filefilter.AbstractFileFilter.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFileFilter.wildcards
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
