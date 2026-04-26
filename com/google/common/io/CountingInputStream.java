package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CountingInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CountingInputStream extends java.io.FilterInputStream {

    // ========== ПОЛЯ ==========
    private long count;
    private long mark;

    // ========== МЕТОДЫ ==========

    public CountingInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -1
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.FilterInputStream.<init>
        // Доступ к полям: com.google.common.io.CountingInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: com.google.common.io.CountingInputStream.in, com.google.common.io.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: com.google.common.io.CountingInputStream.in, com.google.common.io.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.InputStream.skip
        // Доступ к полям: com.google.common.io.CountingInputStream.in, com.google.common.io.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.InputStream.mark
        // Доступ к полям: com.google.common.io.CountingInputStream.in, com.google.common.io.CountingInputStream.count, com.google.common.io.CountingInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Mark not supported", "Mark not set"
        // Числовые константы: -1
        // Вызовы методов: java.io.InputStream.markSupported, java.io.IOException.<init>, java.io.InputStream.reset
        // Доступ к полям: com.google.common.io.CountingInputStream.in, com.google.common.io.CountingInputStream.mark, com.google.common.io.CountingInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
