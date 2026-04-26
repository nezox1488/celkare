package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/MessageFormatter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class MessageFormatter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String DELIM_STR = "{}";
    private static final char ESCAPE_CHAR = 92;

    // ========== МЕТОДЫ ==========

    static io.netty.util.internal.logging.FormattingTuple format(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.internal.logging.MessageFormatter.arrayFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.FormattingTuple format(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.internal.logging.MessageFormatter.arrayFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.FormattingTuple arrayFormat(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 172
        // Строковые константы: "{}", "{}", "{}"
        // Вызовы методов: io.netty.util.internal.logging.FormattingTuple.<init>, java.lang.String.indexOf, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void deeplyAppendParameter(java.lang.StringBuilder arg0, java.lang.Object arg1, java.util.Set arg2) {
        // Байткод инструкций: 176
        // Строковые константы: "null"
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.isArray, java.lang.Class.isAssignableFrom, java.lang.Long.longValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeObjectAppend(java.lang.StringBuilder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "SLF4J: Failed toString() invoc...", "[FAILED toString()]"
        // Вызовы методов: java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void objectArrayAppend(java.lang.StringBuilder arg0, java.lang.Object[] arg1, java.util.Set arg2) {
        // Байткод инструкций: 56
        // Строковые константы: ", ", "..."
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.add, io.netty.util.internal.logging.MessageFormatter.deeplyAppendParameter, java.lang.StringBuilder.append, java.util.Set.remove и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void booleanArrayAppend(java.lang.StringBuilder arg0, boolean[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void byteArrayAppend(java.lang.StringBuilder arg0, byte[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void charArrayAppend(java.lang.StringBuilder arg0, char[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void shortArrayAppend(java.lang.StringBuilder arg0, short[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void intArrayAppend(java.lang.StringBuilder arg0, int[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void longArrayAppend(java.lang.StringBuilder arg0, long[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void floatArrayAppend(java.lang.StringBuilder arg0, float[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void doubleArrayAppend(java.lang.StringBuilder arg0, double[] arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MessageFormatter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
