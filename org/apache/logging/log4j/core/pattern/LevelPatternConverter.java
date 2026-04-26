package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/LevelPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LevelPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String OPTION_LENGTH = "length";
    private static final java.lang.String OPTION_LOWER = "lowerCase";
    private static final org.apache.logging.log4j.core.pattern.LevelPatternConverter INSTANCE;
    private final java.util.Map levelMap;

    // ========== МЕТОДЫ ==========

    private LevelPatternConverter(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Level", "level"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LevelPatternConverter.levelMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.LevelPatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 160
        // Строковые константы: "=", "Invalid option {}", "length" и еще 2
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.util.HashMap.<init>, java.lang.String.split, org.apache.logging.log4j.Logger.error, java.lang.String.trim, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LevelPatternConverter.INSTANCE, org.apache.logging.log4j.core.util.Patterns.COMMA_SEPARATOR, org.apache.logging.log4j.core.pattern.LevelPatternConverter.LOGGER, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String left(org.apache.logging.log4j.Level arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.Level.toString, java.lang.String.length, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.Level.toString, java.util.Map.get, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LevelPatternConverter.levelMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getStyleClass(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "level ", "level"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.Level.name, java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
