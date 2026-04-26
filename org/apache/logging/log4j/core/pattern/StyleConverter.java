package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/StyleConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StyleConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter implements org.apache.logging.log4j.core.pattern.AnsiConverter {

    // ========== ПОЛЯ ==========
    private final java.util.List patternFormatters;
    private final boolean noAnsi;
    private final java.lang.String style;
    private final java.lang.String defaultStyle;

    // ========== МЕТОДЫ ==========

    private StyleConverter(java.util.List arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "style", "style"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, org.apache.logging.log4j.core.pattern.AnsiEscape.getDefaultStyle
        // Доступ к полям: org.apache.logging.log4j.core.pattern.StyleConverter.patternFormatters, org.apache.logging.log4j.core.pattern.StyleConverter.style, org.apache.logging.log4j.core.pattern.StyleConverter.defaultStyle, org.apache.logging.log4j.core.pattern.StyleConverter.noAnsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.StyleConverter newInstance(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 84
        // Строковые константы: "Incorrect number of options on...", "No pattern supplied on style", "No style attributes provided" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createPatternParser и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.StyleConverter.LOGGER, org.apache.logging.log4j.core.util.Patterns.COMMA_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.util.List.size, java.util.List.get, org.apache.logging.log4j.core.pattern.PatternFormatter.format и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.StyleConverter.noAnsi, org.apache.logging.log4j.core.pattern.StyleConverter.style, org.apache.logging.log4j.core.pattern.StyleConverter.patternFormatters, org.apache.logging.log4j.core.pattern.StyleConverter.defaultStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlesThrowable() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.pattern.PatternFormatter.handlesThrowable
        // Доступ к полям: org.apache.logging.log4j.core.pattern.StyleConverter.patternFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: "[style=", ", defaultStyle=", ", patternFormatters=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.StyleConverter.style, org.apache.logging.log4j.core.pattern.StyleConverter.defaultStyle, org.apache.logging.log4j.core.pattern.StyleConverter.patternFormatters, org.apache.logging.log4j.core.pattern.StyleConverter.noAnsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
