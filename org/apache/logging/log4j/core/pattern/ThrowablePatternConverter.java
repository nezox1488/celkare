package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/ThrowablePatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ThrowablePatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private java.lang.String rawOption;
    protected final org.apache.logging.log4j.core.impl.ThrowableFormatOptions options;

    // ========== МЕТОДЫ ==========

    protected ThrowablePatternConverter(java.lang.String arg0, java.lang.String arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.newInstance
        // Доступ к полям: org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.options, org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.rawOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.ThrowablePatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "Throwable", "throwable"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getThrown, org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.isSubShortOption, org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.formatSubShortOption, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.anyLines, org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.formatOption
        // Доступ к полям: org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isSubShortOption() {
        // Байткод инструкций: 37
        // Строковые константы: "short.message", "short.localizedMessage", "short.fileName" и еще 3
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.rawOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void formatSubShortOption(java.lang.Throwable arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 106
        // Строковые константы: "", "short.className", "short.methodName" и еще 4
        // Вызовы методов: java.lang.Throwable.getStackTrace, java.lang.String.equalsIgnoreCase, java.lang.StackTraceElement.getClassName, java.lang.StackTraceElement.getMethodName, java.lang.StackTraceElement.getLineNumber и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.rawOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatOption(java.lang.Throwable arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.StringWriter.<init>, java.io.PrintWriter.<init>, java.lang.Throwable.printStackTrace, java.lang.StringBuilder.length, java.lang.StringBuilder.charAt и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.ThrowablePatternConverter.options, org.apache.logging.log4j.util.Strings.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlesThrowable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
