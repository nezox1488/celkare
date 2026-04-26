package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/LowLevelLogUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class LowLevelLogUtil {

    // ========== ПОЛЯ ==========
    private static java.io.PrintWriter writer;

    // ========== МЕТОДЫ ==========

    public static void logException(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Throwable.printStackTrace
        // Доступ к полям: org.apache.logging.log4j.util.LowLevelLogUtil.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void logException(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.PrintWriter.println, org.apache.logging.log4j.util.LowLevelLogUtil.logException
        // Доступ к полям: org.apache.logging.log4j.util.LowLevelLogUtil.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, java.io.PrintWriter.<init>
        // Доступ к полям: org.apache.logging.log4j.util.LowLevelLogUtil.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setWriter(java.io.Writer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, java.io.PrintWriter.<init>
        // Доступ к полям: org.apache.logging.log4j.util.LowLevelLogUtil.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LowLevelLogUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
