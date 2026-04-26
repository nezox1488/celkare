package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/BrokenInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BrokenInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.io.IOException exception;

    // ========== МЕТОДЫ ==========

    public BrokenInputStream(java.io.IOException arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.io.input.BrokenInputStream.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BrokenInputStream() {
        // Байткод инструкций: 7
        // Строковые константы: "Broken input stream"
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.io.input.BrokenInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.BrokenInputStream.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.BrokenInputStream.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.BrokenInputStream.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.BrokenInputStream.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.BrokenInputStream.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
