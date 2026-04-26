package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/CountingInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CountingInputStream extends org.apache.commons.io.input.ProxyInputStream {

    // ========== ПОЛЯ ==========
    private long count;

    // ========== МЕТОДЫ ==========

    public CountingInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.skip
        // Доступ к полям: org.apache.commons.io.input.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected synchronized void afterRead(int arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.commons.io.input.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 25
        // Строковые константы: "The byte count ", " is too large to be converted ..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.io.input.CountingInputStream.getByteCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int resetCount() {
        // Байткод инструкций: 25
        // Строковые константы: "The byte count ", " is too large to be converted ..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.io.input.CountingInputStream.resetByteCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized long getByteCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized long resetByteCount() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.io.input.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
