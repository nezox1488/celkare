package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/OptionConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class OptionConverter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String DELIM_START = "${";
    private static final char DELIM_STOP = 125;
    private static final int DELIM_START_LEN = 2;
    private static final int DELIM_STOP_LEN = 1;
    private static final int ONE_K = 1024;

    // ========== МЕТОДЫ ==========

    private OptionConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String[] concatenateArrays(java.lang.String[] arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String convertSpecialChars(java.lang.String arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object instantiateByKey(java.util.Properties arg0, java.lang.String arg1, java.lang.Class arg2, java.lang.Object arg3) {
        // Байткод инструкций: 19
        // Строковые константы: "Could not find value for key {..."
        // Вызовы методов: org.apache.logging.log4j.core.util.OptionConverter.findAndSubst, org.apache.logging.log4j.Logger.error, java.lang.String.trim, org.apache.logging.log4j.core.util.OptionConverter.instantiateByClassName
        // Доступ к полям: org.apache.logging.log4j.core.util.OptionConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean toBoolean(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "true", "false"
        // Вызовы методов: java.lang.String.trim, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int toInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "[{}] is not in proper int form..."
        // Вызовы методов: java.lang.String.trim, java.lang.Integer.parseInt, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.util.OptionConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long toFileSize(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 78
        // Строковые константы: "KB", "MB", "GB" и еще 2
        // Числовые константы: 1024, 1048576, 1073741824
        // Вызовы методов: java.lang.String.trim, java.lang.String.toUpperCase, java.lang.String.indexOf, java.lang.String.substring, java.lang.Long.parseLong и другие...
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.logging.log4j.core.util.OptionConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String findAndSubst(java.lang.String arg0, java.util.Properties arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Bad option value [{}]."
        // Вызовы методов: java.util.Properties.getProperty, org.apache.logging.log4j.core.util.OptionConverter.substVars, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.util.OptionConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object instantiateByClassName(java.lang.String arg0, java.lang.Class arg1, java.lang.Object arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "A "{}" object is not assignabl...", "The class "{}" was loaded by [...", "Could not instantiate class [{..."
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.isAssignableFrom, java.lang.Class.getName, org.apache.logging.log4j.Logger.error, java.lang.Class.getClassLoader
        // Доступ к полям: org.apache.logging.log4j.core.util.OptionConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String substVars(java.lang.String arg0, java.util.Properties arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 101
        // Строковые константы: "${", " has no closing brace. Opening..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.indexOf, java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
