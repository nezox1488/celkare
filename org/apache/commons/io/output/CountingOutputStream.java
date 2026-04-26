package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/CountingOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CountingOutputStream extends org.apache.commons.io.output.ProxyOutputStream {

    // ========== ПОЛЯ ==========
    private long count;

    // ========== МЕТОДЫ ==========

    public CountingOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.<init>
        // Доступ к полям: org.apache.commons.io.output.CountingOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void beforeWrite(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.io.output.CountingOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 25
        // Строковые константы: "The byte count ", " is too large to be converted ..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.io.output.CountingOutputStream.getByteCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int resetCount() {
        // Байткод инструкций: 25
        // Строковые константы: "The byte count ", " is too large to be converted ..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.io.output.CountingOutputStream.resetByteCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized long getByteCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.CountingOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized long resetByteCount() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.io.output.CountingOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
