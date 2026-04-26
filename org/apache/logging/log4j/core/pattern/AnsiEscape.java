package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/AnsiEscape.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final enum AnsiEscape extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape CSI;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape SUFFIX;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape SEPARATOR;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape NORMAL;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BRIGHT;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape DIM;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape UNDERLINE;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BLINK;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape REVERSE;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape HIDDEN;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BLACK;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_BLACK;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape RED;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_RED;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape GREEN;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_GREEN;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape YELLOW;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_YELLOW;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BLUE;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_BLUE;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape MAGENTA;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_MAGENTA;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape CYAN;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_CYAN;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape WHITE;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_WHITE;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape DEFAULT;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape FG_DEFAULT;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_BLACK;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_RED;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_GREEN;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_YELLOW;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_BLUE;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_MAGENTA;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_CYAN;
    public static final org.apache.logging.log4j.core.pattern.AnsiEscape BG_WHITE;
    private static final java.lang.String DEFAULT_STYLE;
    private final java.lang.String code;
    private static final org.apache.logging.log4j.core.pattern.AnsiEscape[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.pattern.AnsiEscape[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.pattern.AnsiEscape;.clone
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AnsiEscape.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.AnsiEscape valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private AnsiEscape(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AnsiEscape.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getDefaultStyle() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AnsiEscape.DEFAULT_STYLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AnsiEscape.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map createMap(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.split, org.apache.logging.log4j.core.pattern.AnsiEscape.createMap
        // Доступ к полям: org.apache.logging.log4j.core.util.Patterns.COMMA_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map createMap(java.lang.String[] arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 81
        // Строковые константы: "=", "\s"
        // Вызовы методов: [Ljava.lang.String;.clone, java.util.Arrays.sort, java.util.HashMap.<init>, org.apache.logging.log4j.core.util.Patterns.toWhitespaceSeparator, java.lang.String.split и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String createSequence(java.lang.String[] arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: org.apache.logging.log4j.core.pattern.AnsiEscape.getDefaultStyle, org.apache.logging.log4j.core.pattern.AnsiEscape.getCode, java.lang.StringBuilder.<init>, java.lang.String.trim, org.apache.logging.log4j.util.EnglishEnums.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.AnsiEscape.CSI, org.apache.logging.log4j.core.pattern.AnsiEscape.SEPARATOR, org.apache.logging.log4j.core.pattern.AnsiEscape.SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
