package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/CloseShieldWriter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CloseShieldWriter extends java.io.Writer {

    // ========== ПОЛЯ ==========
    private final java.io.Writer delegate;

    // ========== МЕТОДЫ ==========

    public CloseShieldWriter(java.io.Writer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.Writer.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.CloseShieldWriter.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Writer.flush
        // Доступ к полям: org.apache.logging.log4j.core.util.CloseShieldWriter.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.logging.log4j.core.util.CloseShieldWriter.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
