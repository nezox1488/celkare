package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ParameterFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class ParameterFormatter {

    // ========== ПОЛЯ ==========
    static final java.lang.String RECURSION_PREFIX = "[...";
    static final java.lang.String RECURSION_SUFFIX = "...]";
    static final java.lang.String ERROR_PREFIX = "[!!!";
    static final java.lang.String ERROR_SEPARATOR = "=>";
    static final java.lang.String ERROR_MSG_SEPARATOR = ":";
    static final java.lang.String ERROR_SUFFIX = "!!!]";
    private static final char DELIM_START = 123;
    private static final char DELIM_STOP = 125;
    private static final char ESCAPE_CHAR = 92;
    private static java.lang.ThreadLocal threadLocalSimpleDateFormat;

    // ========== МЕТОДЫ ==========

    private ParameterFormatter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int countArgumentPlaceholders(java.lang.String arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int countArgumentPlaceholders2(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int countArgumentPlaceholders3(char[] arg0, int arg1, int[] arg2) {
        // Байткод инструкций: 60
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.String format(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.ParameterFormatter.formatMessage, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void formatMessage2(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.Object[] arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.message.ParameterFormatter.recursiveDeepToString, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void formatMessage3(java.lang.StringBuilder arg0, char[] arg1, int arg2, java.lang.Object[] arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.message.ParameterFormatter.recursiveDeepToString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void formatMessage(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.Object[] arg2, int arg3) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.String.length, java.lang.String.charAt, org.apache.logging.log4j.message.ParameterFormatter.isDelimPair, org.apache.logging.log4j.message.ParameterFormatter.writeEscapedEscapeChars и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isDelimPair(char arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void handleRemainingCharIfAny(java.lang.String arg0, int arg1, java.lang.StringBuilder arg2, int arg3, int arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.charAt, org.apache.logging.log4j.message.ParameterFormatter.handleLastChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void handleLastChar(java.lang.StringBuilder arg0, int arg1, char arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.writeUnescapedEscapeChars, org.apache.logging.log4j.message.ParameterFormatter.handleLiteralChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void handleLiteralChar(java.lang.StringBuilder arg0, int arg1, char arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.writeUnescapedEscapeChars, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeDelimPair(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isOdd(int arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void writeEscapedEscapeChars(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.writeUnescapedEscapeChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeUnescapedEscapeChars(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeArgOrDelimPair(java.lang.Object[] arg0, int arg1, int arg2, java.lang.StringBuilder arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.recursiveDeepToString, org.apache.logging.log4j.message.ParameterFormatter.writeDelimPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String deepToString(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.HashSet.<init>, org.apache.logging.log4j.message.ParameterFormatter.recursiveDeepToString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void recursiveDeepToString(java.lang.Object arg0, java.lang.StringBuilder arg1, java.util.Set arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.appendSpecialTypes, org.apache.logging.log4j.message.ParameterFormatter.isMaybeRecursive, org.apache.logging.log4j.message.ParameterFormatter.appendPotentiallyRecursiveValue, org.apache.logging.log4j.message.ParameterFormatter.tryObjectToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean appendSpecialTypes(java.lang.Object arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 123
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.util.StringBuilderFormattable.formatTo, java.lang.Integer.intValue, java.lang.Long.longValue, java.lang.Double.doubleValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean appendDate(java.lang.Object arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.message.ParameterFormatter.getSimpleDateFormat, java.text.SimpleDateFormat.format, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.text.SimpleDateFormat getSimpleDateFormat() {
        // Байткод инструкций: 17
        // Строковые константы: "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
        // Вызовы методов: java.lang.ThreadLocal.get, java.text.SimpleDateFormat.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.message.ParameterFormatter.threadLocalSimpleDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isMaybeRecursive(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void appendPotentiallyRecursiveValue(java.lang.Object arg0, java.lang.StringBuilder arg1, java.util.Set arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isArray, org.apache.logging.log4j.message.ParameterFormatter.appendArray, org.apache.logging.log4j.message.ParameterFormatter.appendMap, org.apache.logging.log4j.message.ParameterFormatter.appendCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendArray(java.lang.Object arg0, java.lang.StringBuilder arg1, java.util.Set arg2, java.lang.Class arg3) {
        // Байткод инструкций: 176
        // Строковые константы: "[...", "...]", ", "
        // Вызовы методов: java.util.Arrays.toString, java.lang.StringBuilder.append, java.util.HashSet.<init>, org.apache.logging.log4j.message.ParameterFormatter.identityToString, java.util.Set.contains и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendMap(java.lang.Object arg0, java.lang.StringBuilder arg1, java.util.Set arg2) {
        // Байткод инструкций: 94
        // Строковые константы: "[...", "...]", ", "
        // Вызовы методов: java.util.HashSet.<init>, org.apache.logging.log4j.message.ParameterFormatter.identityToString, java.util.Set.contains, java.lang.StringBuilder.append, java.util.Set.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendCollection(java.lang.Object arg0, java.lang.StringBuilder arg1, java.util.Set arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "[...", "...]", ", "
        // Вызовы методов: java.util.HashSet.<init>, org.apache.logging.log4j.message.ParameterFormatter.identityToString, java.util.Set.contains, java.lang.StringBuilder.append, java.util.Set.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void tryObjectToString(java.lang.Object arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.toString, java.lang.StringBuilder.append, org.apache.logging.log4j.message.ParameterFormatter.handleErrorInObjectToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void handleErrorInObjectToString(java.lang.Object arg0, java.lang.StringBuilder arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 42
        // Строковые константы: "[!!!", "=>", ":" и еще 1
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.message.ParameterFormatter.identityToString, java.lang.Throwable.getMessage, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String identityToString(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.System.identityHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
