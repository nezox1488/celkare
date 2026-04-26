package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/ThrowableFormatOptions.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ThrowableFormatOptions {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_LINES = 2147483647;
    protected static final org.apache.logging.log4j.core.impl.ThrowableFormatOptions DEFAULT;
    private static final java.lang.String FULL = "full";
    private static final java.lang.String NONE = "none";
    private static final java.lang.String SHORT = "short";
    private final org.apache.logging.log4j.core.pattern.TextRenderer textRenderer;
    private final int lines;
    private final java.lang.String separator;
    private final java.util.List ignorePackages;
    public static final java.lang.String CLASS_NAME = "short.className";
    public static final java.lang.String METHOD_NAME = "short.methodName";
    public static final java.lang.String LINE_NUMBER = "short.lineNumber";
    public static final java.lang.String FILE_NAME = "short.fileName";
    public static final java.lang.String MESSAGE = "short.message";
    public static final java.lang.String LOCALIZED_MESSAGE = "short.localizedMessage";

    // ========== МЕТОДЫ ==========

    protected ThrowableFormatOptions(int arg0, java.lang.String arg1, java.util.List arg2, org.apache.logging.log4j.core.pattern.TextRenderer arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.pattern.PlainTextRenderer.getInstance
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.lines, org.apache.logging.log4j.util.Strings.LINE_SEPARATOR, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.separator, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.ignorePackages, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.textRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ThrowableFormatOptions(java.util.List arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ThrowableFormatOptions() {
        // Байткод инструкций: 7
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLines() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getSeparator() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.pattern.TextRenderer getTextRenderer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.textRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getIgnorePackages() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.ignorePackages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean allLines() {
        // Байткод инструкций: 10
        // Числовые константы: 2147483647
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean anyLines() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int minLines(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasPackages() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.ignorePackages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 85
        // Строковые константы: "full", "short", "none" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.allLines, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.anyLines, java.lang.String.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.lines, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.separator, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.ignorePackages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.impl.ThrowableFormatOptions newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 358
        // Строковые константы: "full", "short", "none" и еще 22
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isNotEmpty, java.lang.String.split, java.lang.String.trim, java.util.Scanner.<init>, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableFormatOptions.DEFAULT, org.apache.logging.log4j.core.util.Patterns.COMMA_SEPARATOR, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.lines, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.separator, org.apache.logging.log4j.core.impl.ThrowableFormatOptions.ignorePackages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
