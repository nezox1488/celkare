package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/WildcardFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WildcardFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -5037645902506953517;
    private final java.lang.String[] wildcards;

    // ========== МЕТОДЫ ==========

    public WildcardFilter(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "The wildcard must not be null"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFilter.wildcards
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WildcardFilter(java.lang.String[] arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "The wildcard array must not be..."
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFilter.wildcards
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WildcardFilter(java.util.List arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "The wildcard list must not be ..."
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.util.List.size, java.util.List.toArray
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFilter.wildcards
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.io.File.<init>, java.io.File.isDirectory, org.apache.commons.io.FilenameUtils.wildcardMatch
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFilter.wildcards
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.File.isDirectory, java.io.File.getName, org.apache.commons.io.FilenameUtils.wildcardMatch
        // Доступ к полям: org.apache.commons.io.filefilter.WildcardFilter.wildcards
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
