package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/IOUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IOUtils {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final int EOF = -1;

    // ========== МЕТОДЫ ==========

    public IOUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int copy(java.io.Reader arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.logging.log4j.core.util.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long copyLarge(java.io.Reader arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.Reader arg0, java.io.Writer arg1, char[] arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.Reader.read, java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String toString(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.util.StringBuilderWriter.<init>, org.apache.logging.log4j.core.util.IOUtils.copy, org.apache.logging.log4j.core.util.StringBuilderWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
