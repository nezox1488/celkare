package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/MaxLengthConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MaxLengthConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final java.util.List formatters;
    private final int maxLength;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.pattern.MaxLengthConverter newInstance(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Incorrect number of options on...", "No pattern supplied on maxLeng...", "No length supplied on maxLengt..."
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createPatternParser, org.apache.logging.log4j.core.pattern.PatternParser.parse, org.apache.logging.log4j.core.appender.AbstractAppender.parseInt и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MaxLengthConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MaxLengthConverter(java.util.List arg0, int arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "MaxLength", "maxLength", "new MaxLengthConverter with {}"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.trace
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MaxLengthConverter.maxLength, org.apache.logging.log4j.core.pattern.MaxLengthConverter.formatters, org.apache.logging.log4j.core.pattern.MaxLengthConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "..."
        // Вызовы методов: java.lang.StringBuilder.length, java.util.List.size, java.util.List.get, org.apache.logging.log4j.core.pattern.PatternFormatter.format, java.lang.StringBuilder.setLength и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MaxLengthConverter.formatters, org.apache.logging.log4j.core.pattern.MaxLengthConverter.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
