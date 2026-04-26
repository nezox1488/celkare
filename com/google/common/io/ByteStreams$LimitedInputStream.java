package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteStreams$LimitedInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ByteStreams$LimitedInputStream extends java.io.FilterInputStream {

    // ========== ПОЛЯ ==========
    private long left;
    private long mark;

    // ========== МЕТОДЫ ==========

    ByteStreams$LimitedInputStream(java.io.InputStream arg0, long arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "limit must be non-negative"
        // Числовые константы: -1
        // Вызовы методов: java.io.FilterInputStream.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.io.ByteStreams$LimitedInputStream.mark, com.google.common.io.ByteStreams$LimitedInputStream.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.InputStream.available, java.lang.Math.min
        // Доступ к полям: com.google.common.io.ByteStreams$LimitedInputStream.in, com.google.common.io.ByteStreams$LimitedInputStream.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.InputStream.mark
        // Доступ к полям: com.google.common.io.ByteStreams$LimitedInputStream.in, com.google.common.io.ByteStreams$LimitedInputStream.left, com.google.common.io.ByteStreams$LimitedInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: com.google.common.io.ByteStreams$LimitedInputStream.left, com.google.common.io.ByteStreams$LimitedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Math.min, java.io.InputStream.read
        // Доступ к полям: com.google.common.io.ByteStreams$LimitedInputStream.left, com.google.common.io.ByteStreams$LimitedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Mark not supported", "Mark not set"
        // Числовые константы: -1
        // Вызовы методов: java.io.InputStream.markSupported, java.io.IOException.<init>, java.io.InputStream.reset
        // Доступ к полям: com.google.common.io.ByteStreams$LimitedInputStream.in, com.google.common.io.ByteStreams$LimitedInputStream.mark, com.google.common.io.ByteStreams$LimitedInputStream.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Math.min, java.io.InputStream.skip
        // Доступ к полям: com.google.common.io.ByteStreams$LimitedInputStream.left, com.google.common.io.ByteStreams$LimitedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
