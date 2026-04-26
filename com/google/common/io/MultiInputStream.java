package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/MultiInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MultiInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private java.util.Iterator field41;
    private java.io.InputStream field42;

    // ========== МЕТОДЫ ==========

    public MultiInputStream(java.util.Iterator arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.InputStream.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.io.MultiInputStream.advance
        // Доступ к полям: com.google.common.io.MultiInputStream.it
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: com.google.common.io.MultiInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.io.MultiInputStream.close, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.ByteSource.openStream
        // Доступ к полям: com.google.common.io.MultiInputStream.it, com.google.common.io.MultiInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.InputStream.available
        // Доступ к полям: com.google.common.io.MultiInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.InputStream.read, com.google.common.io.MultiInputStream.advance, com.google.common.io.MultiInputStream.read
        // Доступ к полям: com.google.common.io.MultiInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.InputStream.read, com.google.common.io.MultiInputStream.advance, com.google.common.io.MultiInputStream.read
        // Доступ к полям: com.google.common.io.MultiInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: java.io.InputStream.skip, com.google.common.io.MultiInputStream.read
        // Доступ к полям: com.google.common.io.MultiInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
