package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/RootThrowablePatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RootThrowablePatternConverter extends org.apache.logging.log4j.core.pattern.ThrowablePatternConverter {

    // ========== МЕТОДЫ ==========

    private RootThrowablePatternConverter(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "RootThrowable", "throwable"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.RootThrowablePatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.RootThrowablePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 108
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getThrownProxy, org.apache.logging.log4j.core.LogEvent.getThrown, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.anyLines, org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.format, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.getIgnorePackages и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RootThrowablePatternConverter.options, org.apache.logging.log4j.util.Strings.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
