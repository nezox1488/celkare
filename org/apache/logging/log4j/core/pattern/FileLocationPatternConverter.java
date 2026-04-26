package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/FileLocationPatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FileLocationPatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.pattern.FileLocationPatternConverter INSTANCE;

    // ========== МЕТОДЫ ==========

    private FileLocationPatternConverter() {
        // Байткод инструкций: 5
        // Строковые константы: "File Location", "file"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.FileLocationPatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.pattern.FileLocationPatternConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getSource, java.lang.StackTraceElement.getFileName, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
