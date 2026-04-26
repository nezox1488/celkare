package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/AbstractStyleNameConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractStyleNameConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final java.util.List formatters;
    private final java.lang.String style;

    // ========== МЕТОДЫ ==========

    protected AbstractStyleNameConverter(java.lang.String arg0, java.util.List arg1, java.lang.String arg2) {
        // Байткод инструкций: 11
        // Строковые константы: "style"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter.formatters, org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter newInstance(java.lang.Class arg0, java.lang.String arg1, org.apache.logging.log4j.core.config.Configuration arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 93
        // Вызовы методов: org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter.toPatternFormatterList, java.lang.Class.getConstructor, org.apache.logging.log4j.core.pattern.AnsiEscape.createSequence, java.lang.reflect.Constructor.newInstance, java.lang.SecurityException.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List toPatternFormatterList(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "No pattern supplied on style f...", "No PatternParser created for c...", ", options="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createPatternParser
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.StringBuilder.length, java.util.List.size, java.util.List.get, org.apache.logging.log4j.core.pattern.PatternFormatter.format, java.lang.StringBuilder.insert
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter.formatters, org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
