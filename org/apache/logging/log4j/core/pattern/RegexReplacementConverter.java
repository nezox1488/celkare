package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/RegexReplacementConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RegexReplacementConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final java.util.regex.Pattern pattern;
    private final java.lang.String substitution;
    private final java.util.List formatters;

    // ========== МЕТОДЫ ==========

    private RegexReplacementConverter(java.util.List arg0, java.util.regex.Pattern arg1, java.lang.String arg2) {
        // Байткод инструкций: 14
        // Строковые константы: "replace", "replace"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RegexReplacementConverter.pattern, org.apache.logging.log4j.core.pattern.RegexReplacementConverter.substitution, org.apache.logging.log4j.core.pattern.RegexReplacementConverter.formatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.RegexReplacementConverter newInstance(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 71
        // Строковые константы: "Incorrect number of options on...", "No pattern supplied on replace", "No regular expression supplied..." и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error, java.util.regex.Pattern.compile и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RegexReplacementConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.pattern.PatternFormatter.format
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RegexReplacementConverter.formatters, org.apache.logging.log4j.core.pattern.RegexReplacementConverter.pattern, org.apache.logging.log4j.core.pattern.RegexReplacementConverter.substitution
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
