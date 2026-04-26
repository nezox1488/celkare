package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/LineLocationPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LineLocationPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.pattern.LineLocationPatternConverter INSTANCE;

    // ========== МЕТОДЫ ==========

    private LineLocationPatternConverter() {
        // Байткод инструкций: 5
        // Строковые константы: "Line", "line"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.LineLocationPatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.pattern.LineLocationPatternConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getSource, java.lang.StackTraceElement.getLineNumber, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
