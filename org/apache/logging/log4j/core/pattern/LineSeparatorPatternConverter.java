package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/LineSeparatorPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LineSeparatorPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.pattern.LineSeparatorPatternConverter INSTANCE;
    private final java.lang.String lineSep;

    // ========== МЕТОДЫ ==========

    private LineSeparatorPatternConverter() {
        // Байткод инструкций: 8
        // Строковые константы: "Line Sep", "lineSep"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // Доступ к полям: org.apache.logging.log4j.util.Strings.LINE_SEPARATOR, org.apache.logging.log4j.core.pattern.LineSeparatorPatternConverter.lineSep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.LineSeparatorPatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LineSeparatorPatternConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LineSeparatorPatternConverter.lineSep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
