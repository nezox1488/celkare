package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/ClassNamePatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ClassNamePatternConverter extends org.apache.logging.log4j.core.pattern.NamePatternConverter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String NA = "?";

    // ========== МЕТОДЫ ==========

    private ClassNamePatternConverter(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Class Name", "class name"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.NamePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.ClassNamePatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.ClassNamePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "?"
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getSource, java.lang.StringBuilder.append, java.lang.StackTraceElement.getClassName, org.apache.logging.log4j.core.pattern.ClassNamePatternConverter.abbreviate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
