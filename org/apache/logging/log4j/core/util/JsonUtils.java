package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/JsonUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JsonUtils {

    // ========== ПОЛЯ ==========
    private static final char[] HC;
    private static final int[] ESC_CODES;
    private static final java.lang.ThreadLocal _qbufLocal;

    // ========== МЕТОДЫ ==========

    public JsonUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static char[] getQBuf() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.util.JsonUtils._qbufLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void quoteAsString(java.lang.CharSequence arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: org.apache.logging.log4j.core.util.JsonUtils.getQBuf, java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.StringBuilder.append, org.apache.logging.log4j.core.util.JsonUtils._appendNumeric и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.JsonUtils.ESC_CODES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int _appendNumeric(int arg0, char[] arg1) {
        // Байткод инструкций: 22
        // Доступ к полям: org.apache.logging.log4j.core.util.JsonUtils.HC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int _appendNamed(int arg0, char[] arg1) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
