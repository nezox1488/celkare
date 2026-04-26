package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/ThreadNamePatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ThreadNamePatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.pattern.ThreadNamePatternConverter INSTANCE;

    // ========== МЕТОДЫ ==========

    private ThreadNamePatternConverter() {
        // Байткод инструкций: 5
        // Строковые константы: "Thread", "thread"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.ThreadNamePatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.pattern.ThreadNamePatternConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getThreadName, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
