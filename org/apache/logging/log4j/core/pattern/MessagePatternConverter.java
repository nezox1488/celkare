package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/MessagePatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MessagePatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String NOLOOKUPS = "nolookups";
    private final java.lang.String[] formats;
    private final org.apache.logging.log4j.core.config.Configuration config;
    private final org.apache.logging.log4j.core.pattern.TextRenderer textRenderer;
    private final boolean noLookups;

    // ========== МЕТОДЫ ==========

    private MessagePatternConverter(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Message", "message"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, org.apache.logging.log4j.core.pattern.MessagePatternConverter.loadNoLookups, org.apache.logging.log4j.core.util.ArrayUtils.remove, org.apache.logging.log4j.core.pattern.MessagePatternConverter.loadMessageRenderer
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MessagePatternConverter.formats, org.apache.logging.log4j.core.pattern.MessagePatternConverter.config, org.apache.logging.log4j.core.pattern.MessagePatternConverter.noLookups, org.apache.logging.log4j.core.pattern.MessagePatternConverter.textRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int loadNoLookups(java.lang.String[] arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "nolookups"
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private org.apache.logging.log4j.core.pattern.TextRenderer loadMessageRenderer(java.lang.String[] arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "ANSI", "HTML", "You requested ANSI message ren..."
        // Вызовы методов: java.lang.String.toUpperCase, java.lang.String.hashCode, java.lang.String.equals, org.apache.logging.log4j.core.util.Loader.isJansiAvailable, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.<init> и другие...
        // Доступ к полям: java.util.Locale.ROOT, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.DefaultMessageStyleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.MessagePatternConverter newInstance(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.pattern.MessagePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 141
        // Строковые константы: "${", "null"
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, java.lang.StringBuilder.<init>, java.lang.StringBuilder.length, org.apache.logging.log4j.util.StringBuilderFormattable.formatTo, java.lang.StringBuilder.charAt и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.MessagePatternConverter.textRenderer, org.apache.logging.log4j.core.pattern.MessagePatternConverter.config, org.apache.logging.log4j.core.pattern.MessagePatternConverter.noLookups, org.apache.logging.log4j.core.pattern.MessagePatternConverter.formats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
