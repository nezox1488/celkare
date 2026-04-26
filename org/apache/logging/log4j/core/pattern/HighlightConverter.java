package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/HighlightConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class HighlightConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter implements org.apache.logging.log4j.core.pattern.AnsiConverter {

    // ========== ПОЛЯ ==========
    private static final java.util.Map DEFAULT_STYLES;
    private static final java.util.Map LOGBACK_STYLES;
    private static final java.lang.String STYLE_KEY = "STYLE";
    private static final java.lang.String STYLE_KEY_DEFAULT = "DEFAULT";
    private static final java.lang.String STYLE_KEY_LOGBACK = "LOGBACK";
    private static final java.util.Map STYLES;
    private final java.util.Map levelStyles;
    private final java.util.List patternFormatters;
    private final boolean noAnsi;
    private final java.lang.String defaultStyle;

    // ========== МЕТОДЫ ==========

    private static java.util.Map createLevelStyleMap(java.lang.String[] arg0) {
        // Байткод инструкций: 125
        // Строковые константы: "disableAnsi=(true|false)", "", "noConsoleNoAnsi=(true|false)" и еще 7
        // Вызовы методов: java.lang.String.replaceAll, org.apache.logging.log4j.core.pattern.AnsiEscape.createMap, java.util.HashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.HighlightConverter.DEFAULT_STYLES, java.util.Locale.ENGLISH, org.apache.logging.log4j.core.pattern.HighlightConverter.STYLES, org.apache.logging.log4j.core.pattern.HighlightConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.HighlightConverter newInstance(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "Incorrect number of options on...", "No pattern supplied on style", "disableAnsi=true" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.PatternLayout.createPatternParser и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.HighlightConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HighlightConverter(java.util.List arg0, java.util.Map arg1, boolean arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "style", "style"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, org.apache.logging.log4j.core.pattern.AnsiEscape.getDefaultStyle
        // Доступ к полям: org.apache.logging.log4j.core.pattern.HighlightConverter.patternFormatters, org.apache.logging.log4j.core.pattern.HighlightConverter.levelStyles, org.apache.logging.log4j.core.pattern.HighlightConverter.defaultStyle, org.apache.logging.log4j.core.pattern.HighlightConverter.noAnsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.StringBuilder.length, org.apache.logging.log4j.core.LogEvent.getLevel, java.util.Map.get, java.lang.StringBuilder.append, java.util.List.size и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.HighlightConverter.noAnsi, org.apache.logging.log4j.core.pattern.HighlightConverter.levelStyles, org.apache.logging.log4j.core.pattern.HighlightConverter.patternFormatters, org.apache.logging.log4j.core.pattern.HighlightConverter.defaultStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlesThrowable() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.pattern.PatternFormatter.handlesThrowable
        // Доступ к полям: org.apache.logging.log4j.core.pattern.HighlightConverter.patternFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
