package org.apache.commons.compress.utils;

// Декомпилировано с демаппингом из: org/apache/commons/compress/utils/CountingInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CountingInputStream extends java.io.FilterInputStream {

    // ========== ПОЛЯ ==========
    private long bytesRead;

    // ========== МЕТОДЫ ==========

    public CountingInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.FilterInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.InputStream.read, org.apache.commons.compress.utils.CountingInputStream.count
        // Доступ к полям: org.apache.commons.compress.utils.CountingInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.utils.CountingInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.InputStream.read, org.apache.commons.compress.utils.CountingInputStream.count
        // Доступ к полям: org.apache.commons.compress.utils.CountingInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void count(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: -1
        // Доступ к полям: org.apache.commons.compress.utils.CountingInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getBytesRead() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.utils.CountingInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
