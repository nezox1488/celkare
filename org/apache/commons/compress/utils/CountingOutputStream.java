package org.apache.commons.compress.utils;

// Декомпилировано с демаппингом из: org/apache/commons/compress/utils/CountingOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CountingOutputStream extends java.io.FilterOutputStream {

    // ========== ПОЛЯ ==========
    private long bytesWritten;

    // ========== МЕТОДЫ ==========

    public CountingOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.FilterOutputStream.<init>
        // Доступ к полям: org.apache.commons.compress.utils.CountingOutputStream.bytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.OutputStream.write, org.apache.commons.compress.utils.CountingOutputStream.count
        // Доступ к полям: org.apache.commons.compress.utils.CountingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.utils.CountingOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.OutputStream.write, org.apache.commons.compress.utils.CountingOutputStream.count
        // Доступ к полям: org.apache.commons.compress.utils.CountingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void count(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: -1
        // Доступ к полям: org.apache.commons.compress.utils.CountingOutputStream.bytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getBytesWritten() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.utils.CountingOutputStream.bytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
