package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/PatternParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class PatternParser {

    // ========== ПОЛЯ ==========
    static final java.lang.String DISABLE_ANSI = "disableAnsi";
    static final java.lang.String NO_CONSOLE_NO_ANSI = "noConsoleNoAnsi";
    private static final char ESCAPE_CHAR = 37;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final int BUF_SIZE = 32;
    private static final int DECIMAL = 10;
    private final org.apache.logging.log4j.core.config.Configuration config;
    private final java.util.Map converterRules;

    // ========== МЕТОДЫ ==========

    public PatternParser(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PatternParser(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, java.lang.Class arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PatternParser(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, java.lang.Class arg2, java.lang.Class arg3) {
        // Байткод инструкций: 120
        // Строковые константы: "Converter key '{}' is already ...", "Error processing plugin "
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginManager.<init>, org.apache.logging.log4j.core.config.Configuration.getPluginPackages, org.apache.logging.log4j.core.config.plugins.util.PluginManager.collectPlugins, org.apache.logging.log4j.core.config.plugins.util.PluginManager.getPlugins и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternParser.config, org.apache.logging.log4j.core.pattern.PatternParser.LOGGER, org.apache.logging.log4j.core.pattern.PatternParser.converterRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List parse(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List parse(java.lang.String arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List parse(java.lang.String arg0, boolean arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 111
        // Строковые константы: ""
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.logging.log4j.core.pattern.PatternParser.parse, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternParser.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int extractConverter(char arg0, java.lang.String arg1, int arg2, java.lang.StringBuilder arg3, java.lang.StringBuilder arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.Character.isUnicodeIdentifierStart, java.lang.StringBuilder.append, java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int extractOptions(java.lang.String arg0, int arg1, java.util.List arg2) {
        // Байткод инструкций: 77
        // Строковые константы: "{"
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.indexOf, java.lang.String.substring, java.util.List.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void parse(java.lang.String arg0, java.util.List arg1, java.util.List arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(java.lang.String arg0, java.util.List arg1, java.util.List arg2, boolean arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 365
        // Строковые константы: "pattern", "Error occurred in position ", ".\n Was expecting digit, instea..." и еще 1
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.StringBuilder.<init>, java.lang.String.length, org.apache.logging.log4j.core.pattern.FormattingInfo.getDefault, java.lang.String.charAt и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternParser$ParserState.LITERAL_STATE, org.apache.logging.log4j.core.pattern.PatternParser$1.$SwitchMap$org$apache$logging$log4j$core$pattern$PatternParser$ParserState, org.apache.logging.log4j.core.pattern.PatternParser.config, org.apache.logging.log4j.core.pattern.PatternParser$ParserState.CONVERTER_STATE, org.apache.logging.log4j.core.pattern.PatternParser$ParserState.DOT_STATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.core.pattern.PatternConverter createConverter(java.lang.String arg0, java.lang.StringBuilder arg1, java.util.Map arg2, java.util.List arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 310
        // Строковые константы: "Null rules for [", "Unrecognized format specifier ...", "disableAnsi=" и еще 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error, java.lang.String.length и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternParser.LOGGER, org.apache.logging.log4j.core.pattern.PatternParser.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int finalizeConverter(char arg0, java.lang.String arg1, int arg2, java.lang.StringBuilder arg3, org.apache.logging.log4j.core.pattern.FormattingInfo arg4, java.util.Map arg5, java.util.List arg6, java.util.List arg7, boolean arg8, boolean arg9, boolean arg10) {
        // Байткод инструкций: 122
        // Строковые константы: "Empty conversion specifier sta...", "Unrecognized conversion specif...", "] starting at position " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.pattern.PatternParser.extractConverter, java.lang.StringBuilder.toString, java.util.ArrayList.<init>, org.apache.logging.log4j.core.pattern.PatternParser.extractOptions и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.PatternParser.LOGGER, org.apache.logging.log4j.core.pattern.PatternParser.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
