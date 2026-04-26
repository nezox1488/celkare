package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/EncodingPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class EncodingPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final java.util.List formatters;

    // ========== МЕТОДЫ ==========

    private EncodingPatternConverter(java.util.List arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "encode", "encode"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.EncodingPatternConverter.formatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.EncodingPatternConverter newInstance(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "Incorrect number of options on...", "No pattern supplied on escape"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createPatternParser
        // Доступ к полям: org.apache.logging.log4j.core.pattern.EncodingPatternConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 145
        // Строковые константы: "amp;", "lt;", "gt;" и еще 3
        // Вызовы методов: java.lang.StringBuilder.length, java.util.List.size, java.util.List.get, org.apache.logging.log4j.core.pattern.PatternFormatter.format, java.lang.StringBuilder.charAt и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.EncodingPatternConverter.formatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
