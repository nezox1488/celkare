package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/EqualsBaseReplacementConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class EqualsBaseReplacementConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final java.util.List formatters;
    private final java.util.List substitutionFormatters;
    private final java.lang.String substitution;
    private final java.lang.String testString;

    // ========== МЕТОДЫ ==========

    protected EqualsBaseReplacementConverter(java.lang.String arg0, java.lang.String arg1, java.util.List arg2, java.lang.String arg3, java.lang.String arg4, org.apache.logging.log4j.core.pattern.PatternParser arg5) {
        // Байткод инструкций: 27
        // Строковые константы: "%"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, java.lang.String.contains, org.apache.logging.log4j.core.pattern.PatternParser.parse
        // Доступ к полям: org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.testString, org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.substitution, org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.formatters, org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.substitutionFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.StringBuilder.length, java.util.List.size, java.util.List.get, org.apache.logging.log4j.core.pattern.PatternFormatter.format, org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.equals
        // Доступ к полям: org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.formatters, org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.testString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean equals(java.lang.String arg0, java.lang.StringBuilder arg1, int arg2, int arg3);

    void parseSubstitution(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.size, java.util.List.get, org.apache.logging.log4j.core.pattern.PatternFormatter.format, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.substitutionFormatters, org.apache.logging.log4j.core.pattern.EqualsBaseReplacementConverter.substitution
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
