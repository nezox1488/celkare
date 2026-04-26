package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/RegexFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RegexFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 4269646126155225062;
    private final java.util.regex.Pattern pattern;

    // ========== МЕТОДЫ ==========

    public RegexFileFilter(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Pattern is missing"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.util.regex.Pattern.compile
        // Доступ к полям: org.apache.commons.io.filefilter.RegexFileFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RegexFileFilter(java.lang.String arg0, org.apache.commons.io.IOCase arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Pattern is missing"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, org.apache.commons.io.IOCase.isCaseSensitive, java.util.regex.Pattern.compile
        // Доступ к полям: org.apache.commons.io.filefilter.RegexFileFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RegexFileFilter(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Pattern is missing"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.util.regex.Pattern.compile
        // Доступ к полям: org.apache.commons.io.filefilter.RegexFileFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RegexFileFilter(java.util.regex.Pattern arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Pattern is missing"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.RegexFileFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: org.apache.commons.io.filefilter.RegexFileFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
