package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/FileSize.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FileSize {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final long KB = 1024;
    private static final long MB = 1048576;
    private static final long GB = 1073741824;
    private static final java.util.regex.Pattern VALUE_PATTERN;

    // ========== МЕТОДЫ ==========

    private FileSize() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long parse(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 98
        // Строковые константы: "K", "M", "G" и еще 3
        // Числовые константы: 1024, 1048576, 1073741824
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.Locale.getDefault, java.text.NumberFormat.getNumberInstance, java.util.regex.Matcher.group и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.FileSize.VALUE_PATTERN, org.apache.logging.log4j.core.appender.rolling.FileSize.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
